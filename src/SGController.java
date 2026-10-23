public class SGController {
   public static SGController inst = new SGController();
   static int _SG_NONE = 0;
   static int _SG_LOAD = 1;
   static int _SG_SAVE = 2;
   java.util.Vector aObjectsTab = null;
   static int nState = _SG_NONE;
   Module cLoadModule = null;
   FileChunk cMainFC = null;
   SGPreObject cPreLoadingObject = null;
   Module cSaveModule = null;

   SGObject GetObjectByID(int nID) {
      if (this.aObjectsTab != null) {
         for (int i = 0; i < this.aObjectsTab.size(); i++) {
            SGObject cSGObj = (SGObject)this.aObjectsTab.elementAt(i);
            if (cSGObj.nID == nID) {
               return cSGObj;
            }
         }
      }

      return null;
   }

   public boolean CheckLoadingObject(int nID, GameObject cObj) {
      GameObject.CrashLog("[SGController.CheckLoadingObject] Checking object ID=" + nID + " class <" + cObj.getClass().getName() + ">\n");
      SGObject cSGObj = this.GetObjectByID(nID);
      if (cSGObj != null) {
         if (cSGObj.cObj == null) {
            cSGObj.cObj = cObj;
            if (cSGObj.sClassName.compareTo(cObj.getClass().getName()) != 0) {
               GameObject.CrashLog(
                  "[SGController.CheckLoadingObject] Object in object tab but has diffrent class! Tab class <"
                     + cSGObj.sClassName
                     + "> object class <"
                     + cObj.getClass().getName()
                     + ">\n"
               );
            }

            GameObject.CrashLog("[SGController.CheckLoadingObject] Found object ID=" + nID + " class <" + cObj.getClass().getName() + ">\n");
            return true;
         }

         GameObject.CrashLog(
            "[SGController.CheckLoadingObject] Two objects with same ID=" + nID + " in a savegame! Class <" + cObj.getClass().getName() + ">\n"
         );
      }

      return false;
   }

   private SGController() {
      GameObject.cSG = this;
   }

   public void PreLoad(String sFileName, SGPreObject preLoadingObject) {
      nState = _SG_LOAD;
      GameObject.SetPreCreateMode(true);
      this.cMainFC = GameObject.OpenFile(sFileName);
      this.cPreLoadingObject = preLoadingObject;
      this.Load(this.cMainFC);
   }

   void CriticalError(String sErrorText) {
      GameObject.CrashLog("[SGController.CriticalError] " + sErrorText + "\n");
      Thread.currentThread();
      Thread.dumpStack();
      GameObject.SetPreCreateMode(false);
      nState = _SG_NONE;
   }

   void LoadObjectTab(FileChunk cFC) {
      GameObject.CrashLog("[SGController.LoadObjectTab]\n");
      int nSGObjects = cFC.LoadInt();
      this.aObjectsTab = new java.util.Vector(nSGObjects);
      GameObject.CrashLog("[SGController.LoadObjectTab] nSGObjects=" + nSGObjects + "\n");

      for (int i = 0; i < nSGObjects; i++) {
         int nID = -1;
         String sClassName = null;
         SGObject cSGObj = new SGObject(cFC.LoadInt(), cFC.LoadString());
         this.aObjectsTab.addElement(cSGObj);
         GameObject.CrashLog("[SGController.LoadObjectTab] nID=" + cSGObj.nID + " sClass=" + cSGObj.sClassName + "\n");
      }
   }

   boolean IsLoading() {
      return nState == _SG_LOAD;
   }

   boolean IsSaving() {
      return nState == _SG_SAVE;
   }

   private void Load(FileChunk cMain) {
      while (cMain.GetDataToRead() != 0) {
         FileChunk cFC = GameObject.LoadChunk(cMain);
         GameObject.CrashLog("[Load] Chunk <" + cFC.GetID() + "> data in chunk <" + cFC.GetDataToRead() + ">\n");
         switch (cFC.GetID()) {
            case 101:
               this.LoadObjectTab(cFC);
               break;
            case 102:
               this.cPreLoadingObject.PreLoad(cFC);
               break;
            case 103:
               cFC.delete();
               return;
            case 104:
               this.LoadObject(cFC);
               break;
            default:
               GameObject.CrashLog("[SGController.Load] Unrecognized chunk <" + cFC.GetID() + ">!\n");
         }

         cFC.delete();
      }
   }

   public void Load(Module cModule) {
      if (nState == _SG_NONE) {
         this.CriticalError("Load called without PreLoad!");
      } else {
         this.cLoadModule = cModule;
         this.Load(this.cMainFC);
         this.cMainFC.delete();
         GameObject.SetPreCreateMode(false);
         nState = _SG_NONE;
         this.cPreLoadingObject = null;
         this.cLoadModule = null;
      }
   }

   void LoadObject(FileChunk cFCObj) {
      GameObject.CrashLog("[SGController.LoadObject]\n");
      int nID = cFCObj.LoadInt();
      String sClassName = cFCObj.LoadString();
      GameObject.CrashLog("[SGController.LoadObject] nID=" + nID + " sClassName=<" + sClassName + ">\n");
      SGObject cSGObj = this.GetObjectByID(nID);
      if (cSGObj == null) {
         GameObject.CrashLog("[SGController.LoadObject] This will never happen!\n");
      } else {
         if (cSGObj.cObj == null) {
            cSGObj.cObj = this.cLoadModule.GetObjectByID(nID);
            if (cSGObj.cObj == null) {
               GameObject.CrashLog("[SGController.LoadObject] Not found object\n");
            }
         }

         cSGObj.cObj.bLoadingSG = true;
         cSGObj.cObj.NativeSGLoad(cFCObj);

         while (cFCObj.GetDataToRead() != 0) {
            GameObject.CrashLog("cFCObj.GetDataToRead()=" + cFCObj.GetDataToRead() + "\n");
            FileChunk cFC = GameObject.LoadChunk(cFCObj);
            cSGObj.cObj.SGLoadChunk(cFC.GetID(), cFC);
            cFC.delete();
         }

         cSGObj.cObj.bLoadingSG = false;
      }

      GameObject.CrashLog("[SGController.LoadObject] End\n");
   }

   void SaveObjectTable() {
      GameObject[] aObjs = GameObject.GetObjectsFromClassModule("GameObject", this.cSaveModule);
      int nSGObjects = 0;

      for (int i = 0; i < aObjs.length; i++) {
         if (aObjs[i].bSG) {
            nSGObjects++;
         }
      }

      FileChunk cFC = GameObject.NewChunk(101, this.cMainFC);
      cFC.SaveInt(nSGObjects);
      this.aObjectsTab = new java.util.Vector(nSGObjects);

      for (int i = 0; i < aObjs.length; i++) {
         if (aObjs[i].bSG) {
            SGObject cSGObj = new SGObject(aObjs[i]);
            this.aObjectsTab.addElement(cSGObj);
            cFC.SaveInt(cSGObj.nID);
            cFC.SaveString(cSGObj.sClassName);
         }
      }

      cFC.delete();
   }

   public void Save(String sFileName, Module cModule, SGPreObject cPreLoadingObject) {
      this.cSaveModule = cModule;
      this.cMainFC = GameObject.NewFile(sFileName);
      this.SaveObjectTable();
      FileChunk cFCPreSave = GameObject.NewChunk(102, this.cMainFC);
      cPreLoadingObject.PreSave(cFCPreSave);
      cFCPreSave.delete();
      GameObject.NewChunk(103, this.cMainFC).delete();

      for (int i = 0; i < this.aObjectsTab.size(); i++) {
         SGObject cSGObj = (SGObject)this.aObjectsTab.elementAt(i);
         FileChunk cFC = GameObject.NewChunk(104, this.cMainFC);
         cFC.SaveInt(cSGObj.nID);
         cFC.SaveString(cSGObj.cObj.getClass().getName());
         cSGObj.cObj.NativeSGSave(cFC);
         cFC.LockSave();
         cSGObj.cObj.SGSave(cFC);
         cFC.delete();
      }

      this.cMainFC.delete();
      this.cSaveModule = null;
   }
}
