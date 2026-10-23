public class MenuBackground extends SoccerUserInterface {
   UIStatic m_cName = null;
   UIStatic m_cTitle = null;
   static int m_nPlayerType = 0;
   Vector vMargin = new Vector(10.0F, 3.0F, 0.0F);

   void ShowPlayerName(String sName) {
      this.m_cName.SetText(sName);
   }

   void ShowName() {
      this.m_cName.Show();
   }

   void Update() {
      switch (m_nPlayerType) {
         case 0:
            if (!CoreLogic.m_bMultiplayer) {
               if (CoreLogic.GetPlayer() != null) {
                  this.ShowPlayerName(Text.Get("&MenuBackgroundNamePrefix&") + CoreLogic.GetPlayer().m_Name);
               } else {
                  Tools.CrashLogWarning("No player data");
               }
            } else {
               this.ShowPlayerName(Text.Get("&MenuBackgroundPlayer1&"));
            }
            break;
         case 1:
            this.ShowPlayerName(Text.Get("&MenuBackgroundPlayer2&"));
            break;
         case 2:
            this.ShowPlayerName(Text.Get("&MenuBackgroundComputer&"));
            break;
         default:
            this.ShowPlayerName("");
      }
   }

   MenuBackground() {
      super.m_sFiles = new String[]{"data\\menu\\scr\\background640.scr", "data\\menu\\scr\\background.scr", "data\\menu\\scr\\background1024.scr"};
   }

   void HideName() {
      this.m_cName.Hide();
   }

   public void OnInit() {
      super.OnInit();
      this.m_cName = (UIStatic)this.GetElem("ID_NAME");
      this.m_cTitle = (UIStatic)this.GetElem("ID_TITLE");
   }

   public void Show() {
      super.Show();
   }

   void SetTitle(String sTitle) {
      if (sTitle.length() > 0) {
         this.m_cTitle.Show();
         this.m_cTitle.DisplayTextFitSizeWithMargin(sTitle, this.vMargin);
      } else {
         this.m_cTitle.Hide();
      }
   }

   static void SetPlayerType(int nType) {
      m_nPlayerType = nType;
   }
}
