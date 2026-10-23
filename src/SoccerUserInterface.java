public class SoccerUserInterface extends UserInterface {
   static final int _RES_640x480 = 0;
   static final int _RES_800x600 = 1;
   static final int _RES_1024x768 = 2;
   static final float _SLIDE_IN_DELAY = 0.075F;
   java.util.Vector m_vWindowsSlidingIn = new java.util.Vector();
   MenuYesNoDialog m_cYesNoDlg = null;
   String[] m_sFiles = null;
   String m_sTitle = "";
   Vector m_vInitialCursorPos = null;
   boolean m_bFirstShow = true;

   void AddToSlideIn(UIWindow wnd) {
      this.RemoveFromSlideIn(wnd);
      this.AddToSlideIn(wnd, 0.0F);
   }

   void RemoveFromSlideIn(UIWindow wnd) {
      int nIndex = this.m_vWindowsSlidingIn.indexOf(wnd);
      if (nIndex != -1) {
         this.m_vWindowsSlidingIn.removeElementAt(nIndex);
      }
   }

   void ClearSlideIn() {
      this.m_vWindowsSlidingIn.removeAllElements();
   }

   void YesNoDialog(int nID, String sTitle, String sQuestion, String sYesBtn, String sNoBtn) {
      if (this.GetModule() instanceof SoccerMainMenuModule) {
         this.m_cYesNoDlg = ((SoccerMainMenuModule)this.GetModule()).GetYesNoDlg(this);
      }

      if (this.GetModule() instanceof SoccerInGameMenuModule) {
         this.m_cYesNoDlg = ((SoccerInGameMenuModule)this.GetModule()).GetYesNoDlg();
         this.m_cYesNoDlg.SetOwner(this);
      }

      if (this.m_cYesNoDlg != null) {
         this.m_cYesNoDlg.Init(nID, sTitle, sQuestion, sYesBtn, sNoBtn);
         this.m_cYesNoDlg.Show();
         this.ProcessMouse(false);
      }
   }

   void SoccerUserIterface() {
      this.m_sFiles = new String[0];
   }

   void OnNoFromDlg(int nID) {
      this.m_cYesNoDlg.Hide();
      if (this.GetModule() instanceof SoccerMainMenuModule) {
         ((SoccerMainMenuModule)this.GetModule()).ReleaseYesNoDlg(this);
      }

      this.ProcessMouse(true);
   }

   void OnChangeResolution() {
      super.OnChangeResolution();
   }

   boolean Load(Module module, int nResolution) {
      return this.Load(module, this.m_sFiles[nResolution], false);
   }

   void SetInitialCursorPos(Vector vInitPos) {
      this.m_vInitialCursorPos = vInitPos;
   }

   void Remove() {
      super.Remove();
      this.ClearSlideIn();
      this.m_cYesNoDlg = null;
   }

   void OnYesFromDlg(int nID) {
      this.m_cYesNoDlg.Hide();
      if (this.GetModule() instanceof SoccerMainMenuModule) {
         ((SoccerMainMenuModule)this.GetModule()).ReleaseYesNoDlg(this);
      }

      this.ProcessMouse(true);
   }

   public void OnInit() {
      super.OnInit();
      if (this.m_vInitialCursorPos != null) {
         if (super.m_currCursor != null) {
            super.m_currCursor.SetPos(this.m_vInitialCursorPos);
         }
      } else {
         this.CenterCursor();
      }
   }

   void Reset() {
   }

   Commentator GetCommentator() {
      return SoccerGame.game.GetCommentator();
   }

   public void SetCursorPos(Vector vPos) {
      super.SetCursorPos(vPos);
      if (super.m_currCursor != null) {
         super.m_currCursor.SetPos(vPos);
      }
   }

   public void MoveTop() {
      super.MoveTop();
      if (super.m_currCursor != null) {
         super.m_currCursor.MoveTop();
      }
   }

   public void Show() {
      this.m_bFirstShow = false;
      this.SetFocus(false);
      if (this.GetModule() instanceof SoccerMainMenuModule) {
         SoccerMainMenuModule mod = (SoccerMainMenuModule)this.GetModule();
         mod.SetTitle(this.m_sTitle);
      }

      super.Show();
      UIButton btn = null;

      for (int i = 0; i < this.m_vWindowsSlidingIn.size(); i++) {
         btn = (UIButton)this.m_vWindowsSlidingIn.elementAt(i);
         if (btn instanceof UIMenuButtonFlying) {
            ((UIMenuButtonFlying)btn).SlideIn();
         }

         if (btn instanceof UIButtonFlying) {
            ((UIButtonFlying)btn).SlideIn();
         }
      }
   }

   void CenterCursor() {
      if (super.m_currCursor != null) {
         super.m_currCursor.SetPos(new Vector(GameObject.GetScreenWidth() / 2, GameObject.GetScreenHeight() / 2, 0.0F));
      }
   }

   Vector GetCursorPos() {
      return super.m_currCursor != null ? super.m_currCursor.GetPos() : null;
   }

   void AddToSlideIn(UIWindow wnd, float fDelay) {
      if (wnd instanceof UIMenuButtonFlying) {
         ((UIMenuButtonFlying)wnd).m_fSlideInDelay = fDelay;
      }

      if (wnd instanceof UIButtonFlying) {
         ((UIButtonFlying)wnd).m_fSlideInDelay = fDelay;
      }

      this.m_vWindowsSlidingIn.addElement(wnd);
   }
}
