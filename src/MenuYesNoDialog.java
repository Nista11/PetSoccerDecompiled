public class MenuYesNoDialog extends SoccerUserInterface {
   int m_nID = -1;
   String m_sTitle = null;
   String m_sQuestion = null;
   String m_sBtnYesText = null;
   String m_sBtnNoText = null;
   SoccerUserInterface m_cWndOwner = null;
   UIButton m_cBtnYes = null;
   UIButton m_cBtnNo = null;
   UIStatic m_cQuestion = null;
   UIStatic m_cTitle = null;

   MenuYesNoDialog() {
      super.m_sFiles = new String[]{"data\\menu\\scr\\YesNoDlg640.scr", "data\\menu\\scr\\YesNoDlg.scr", "data\\menu\\scr\\YesNoDlg1024.scr"};
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      super.OnUICommand(cSender, nCommand);
      if (nCommand == 0) {
         int nID = -1;
         if (cSender.m_sId.equals("ID_YES")) {
            this.m_cWndOwner.OnYesFromDlg(this.m_nID);
         }

         if (cSender.m_sId.equals("ID_NO")) {
            this.m_cWndOwner.OnNoFromDlg(this.m_nID);
         }
      }
   }

   void SetOwner(SoccerUserInterface cNewOwner) {
      this.m_cWndOwner = cNewOwner;
   }

   void ApplyTexts() {
      this.m_cQuestion.SetText(this.m_sQuestion);
      this.m_cBtnYes.SetText(this.m_sBtnYesText);
      this.m_cBtnNo.SetText(this.m_sBtnNoText);
      this.m_cTitle.SetText(this.m_sTitle);
   }

   public void OnInit() {
      super.OnInit();
      this.m_cBtnYes = (UIButton)this.GetElem("ID_YES");
      this.m_cBtnNo = (UIButton)this.GetElem("ID_NO");
      this.m_cTitle = (UIStatic)this.GetElem("ID_FRAME");
      this.m_cQuestion = (UIStatic)this.GetElem("ID_QUESTION");
      this.AddToSlideIn(this.m_cBtnYes, 0.0F);
      this.AddToSlideIn(this.m_cBtnNo, 0.075F);
   }

   SoccerUserInterface GetOwner() {
      return this.m_cWndOwner;
   }

   void Init(int nID, String sTitle, String sQuestion, String sYesBtn, String sNoBtn) {
      this.m_nID = nID;
      this.m_sTitle = sTitle;
      this.m_sQuestion = sQuestion;
      if (sYesBtn != null) {
         this.m_sBtnYesText = sYesBtn;
      } else {
         this.m_sBtnYesText = Text.Get("&MenuYes&");
      }

      if (sNoBtn != null) {
         this.m_sBtnNoText = sNoBtn;
      } else {
         this.m_sBtnNoText = Text.Get("&MenuNo&");
      }

      this.ApplyTexts();
      this.SetAlpha(0.75F);
   }

   public void OnDestroy() {
      this.m_cWndOwner = null;
   }
}
