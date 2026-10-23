public class SoccerMenuModule extends Module {
   MenuCamera m_Camera = null;
   int m_View = -1;
   int m_IgnoreKeys = 0;
   int m_CurrentMenu = -1;

   void OnChangeResolution() {
      this.ActivateMenuCamera();
      ((SoccerFonts)Module.fonts).LoadFonts(SoccerGame.GetResolution());
   }

   public void OnFrame() {
      if (this.m_IgnoreKeys > 0) {
         this.m_IgnoreKeys += -1;
      }
   }

   void OnDeactivate() {
      this.UnregisterKeyRequest();
      this.DeactivateMenuCamera();
   }

   void OnActivate() {
      this.RegisterKeyRequest();
      this.ActivateMenuCamera();
   }

   void DeactivateMenuCamera() {
      if (this.m_View != -1) {
         this.DeactivateView(this.m_View);
         this.RemoveView(this.m_View);
         this.m_View = -1;
      }
   }

   void Destroy() {
   }

   void SetIgnoreKeys(int frames) {
      this.m_IgnoreKeys = frames;
   }

   boolean CanIgnoreKeys() {
      return this.m_IgnoreKeys > 0;
   }

   void ActivateMenuCamera() {
      GameObject.LogLine("Activate menu camera");
      this.DeactivateMenuCamera();
      this.m_View = this.AddView(this.m_Camera, 0.0F, 0.0F, 1.0F, 1.0F);
      this.ActivateView(this.m_View);
   }

   void OnInputKeyDebug(int nKeyCode, boolean bKeyState, char nKeyAscii) {
      if (!bKeyState) {
         switch (nKeyCode) {
            case 0:
         }
      }
   }

   void InitFonts() {
      if (Module.fonts == null) {
         Module.fonts = new SoccerFonts();
         Module.fonts.Init(this);
         ((SoccerFonts)Module.fonts).LoadFonts(SoccerGame.GetResolution());
         if (SoccerGame.m_bDebug) {
            GameObject.CrashLog("Fonts inited \n");
         }
      }
   }

   void HandleUIClick(int nBtnID) {
   }

   public void OnCreate() {
      this.TimerStart();
      super.OnCreate();
      this.m_Camera = (MenuCamera)this.CreateObject("MenuCamera");
      GameObject.CrashLog("OnCreate " + this + "\n");
   }

   void OnInputKey(int nKeyCode, boolean bKeyState, char nKeyAscii) {
      if (SoccerGame.m_bDebug) {
         this.OnInputKeyDebug(nKeyCode, bKeyState, nKeyAscii);
      }

      if (!bKeyState) {
         switch (nKeyCode) {
            case 0:
         }
      }
   }

   public void InitModule() {
      GameObject.LogLine("Init menu module");
   }

   void DeleteLevelModule() {
      if (SoccerGame.activeLevelModule != null) {
         GameObject.CrashLog("DeleteLevelModule\n");
         SoccerGame.activeLevelModule.delete();
         SoccerGame.activeLevelModule = null;
         Runtime rt = Runtime.getRuntime();
         rt.runFinalization();
      }
   }
}
