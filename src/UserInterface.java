public class UserInterface extends UIControlObject {
   String m_sFileName;
   static final int _RES_640x480 = 0;
   static final int _RES_800x600 = 1;
   static final int _RES_1024x768 = 2;
   static final float[] _RES_X = new float[]{640.0F, 800.0F, 1024.0F};
   static final float[] _RES_Y = new float[]{480.0F, 600.0F, 768.0F};
   boolean m_bFromEditor = false;
   UIEdAppInterface m_cEdInterface = null;
   boolean m_bProcessedMouse = true;
   boolean m_bProcessedKb = true;

   void OnChangeResolution() {
      this.Reload();
      if (super.m_currCursor != null) {
         super.m_currCursor.OnChangeResolution();
      }
   }

   boolean CanFocus(UIWindow wnd) {
      return wnd != this ? super.CanFocus(wnd) : false;
   }

   boolean LoadEmpty(Module mod) {
      mod.AddSprite(this);
      super.m_sClassName = "UserInterface";
      this.AddToInterface();
      this.OnInit();
      return true;
   }

   boolean Load(Module mod) {
      return this.Load(mod, null, true);
   }

   boolean Load(Module mod, String sName) {
      return this.Load(mod, sName, true);
   }

   boolean Load(Module mod, String sName, boolean bShow) {
      if (sName != null) {
         this.SetFileName(sName);
      }

      ParseKeyword root = GameObject.ParseFile(this.m_sFileName);
      mod.AddSprite(this);
      super.m_sClassName = "UserInterface";
      if (root == null) {
         GameObject.LogLine("Glowny Key z parsera == null !!!");
         Tools.CrashLogError("UserInterface:: No file " + sName + "!");
         return false;
      }

      for (ParseKeyword key = root; key != null; key = key.GetNext()) {
         if (key.Equals("Interface")) {
            super.m_sId = key.GetSParam(0);

            for (ParseKeyword keyPar = key.GetChild(); keyPar != null; keyPar = keyPar.GetNext()) {
               if (keyPar.Equals("EditTexture") && this.m_bFromEditor) {
                  this.CreateEditBorder(keyPar.GetSParam(0));
               }

               if (keyPar.Equals("EditBorderWidth")) {
                  super.m_fEditBorderWidth = keyPar.GetFParam(0);
               }

               if (keyPar.Equals("EditBorderSens")) {
                  super.m_fEditBorderSens = keyPar.GetFParam(0);
               }

               if (keyPar.Equals("EditCursor")) {
                  super.m_sCursorOutsideEditTex = keyPar.GetSParam(0);
               }

               if (keyPar.Equals("EditCursorSize")) {
                  super.m_sCursorSizeTex = keyPar.GetSParam(0);
               }

               if (keyPar.Equals("EditCursorMove")) {
                  super.m_sCursorMoveTex = keyPar.GetSParam(0);
               }

               if (keyPar.Equals("Cursor")) {
                  super.m_sCursorTex = keyPar.GetSParam(0);
               }
            }

            super.Load(key);
         }
      }

      this.SetVisible(bShow);
      if (this.m_bFromEditor) {
         this.SetMembersEditState();
      }

      this.AddToInterface();
      this.OnInit();
      this.Reload();
      return true;
   }

   void UpdateParentPos() {
   }

   void ShowElem(String sId) {
      UIWindow wnd = this.GetElem(sId);
      if (wnd != null) {
         wnd.Show();
      }
   }

   void SetFileName(String sFileName) {
      this.m_sFileName = sFileName;
   }

   void Remove() {
      if (super.m_currCursor != null) {
         super.m_currCursor.Destroy();
         super.m_currCursor.delete();
         super.m_currCursor = null;
      }

      this.ReleaseTextures();
      super.Remove();
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      super.OnUICommand(cSender, nCommand);
   }

   void OnUINotify(UIWindow cSender, int nEvent) {
      super.OnUINotify(cSender, nEvent);
   }

   void Copy(UIWindow cWndDest, UIWindow cWndSrc) {
      UserInterface cDest = (UserInterface)cWndDest;
      UserInterface cSrc = (UserInterface)cWndSrc;
      super.Copy(cDest, cSrc);
   }

   String GetFileName() {
      return this.m_sFileName;
   }

   void ShowCursor(boolean bShow) {
      if (super.m_currCursor != null && super.m_bCursorVisible) {
         if (bShow) {
            super.m_currCursor.Show();
         } else {
            super.m_currCursor.Hide();
         }
      }
   }

   public void Hide() {
      super.Hide();
      if (super.m_currCursor != null) {
         super.m_currCursor.Hide();
      }
   }

   void ChangeCursor() {
   }

   void AddToInterface() {
      super.m_cSupervisor = this;
      super.m_currCursor = this.CreateCursor();
      if (Game._bDbg) {
         GameObject.CrashLog("Creating cursor for " + this);
      }

      super.m_currCursor.Init(this.GetModule());
      if (super.m_sCursorTex != null) {
         this.SetCursor(super.m_sCursorTex);
      }

      super.m_currCursor.Show();
      super.AddToInterface(super.m_vMembers);
   }

   public void Show() {
      super.Show();
      if (super.m_currCursor != null && super.m_bCursorVisible) {
         super.m_currCursor.Show();
      }
   }

   void OnCreate() {
      super.OnCreate();
      super.m_nFocusSelectorUp = -1;
      super.m_nFocusSelectorDown = 15;
      super.m_cSupervisor = this;
      super.m_bFocus = true;
      super.m_sCursorMoveTex = "c_move.png";
      super.m_sCursorOutsideEditTex = "c_arrow.png";
      super.m_sCursorSizeTex = "c_resize.png";
      super.m_sEditTexName = "er_t_red.png";
   }

   void EditorLoad() {
      this.m_bFromEditor = true;
      GameObject.BlockGameRendering();
      this.Load(this.GetModule());
      this.SetActive(false);
      this.Reload();
      this.Hide();
      this.m_cEdInterface.LoadFinished();
      GameObject.UnblockGameRendering();
   }

   void ChangeState() {
   }

   void HideElem(String sId) {
      UIWindow wnd = this.GetElem(sId);
      if (wnd != null) {
         wnd.Hide();
      }
   }

   void ShowElems() {
      int cnt = super.m_vMembers.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)super.m_vMembers.elementAt(i);
      }
   }

   UICursor CreateCursor() {
      return (UICursor)this.CreateObject("UICursor");
   }

   void SetEditorInterface(UIEdAppInterface cI) {
      this.m_cEdInterface = cI;
   }
}
