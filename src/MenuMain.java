public class MenuMain extends SoccerUserInterface {
   static final int DLG_QUIT = 0;
   static final int DLG_CONTINUE_CH = 1;
   static final String MENU_CLOSE = "ID_QUIT";
   static final String MENU_MATCH = "ID_MATCH";
   static final String MENU_LOADLEVEL_DEMO = "ID_LOADLEVEL_DEMO";
   static final String MENU_CHAMPIONSHIPS = "ID_CHAMPIONSHIPS";
   static final String MENU_EXTRA = "ID_EXTRA";
   static final String MENU_OPTIONS = "ID_OPTIONS";
   static final String MENU_MULTIPLAYER = "ID_MULTIPLAYER";
   static final int MENU_CLOSE_ID = 0;
   static final int MENU_CHAMPIONSHIPS_ID = 1;
   static final int MENU_MATCH_ID = 2;
   static final int MENU_LOADLEVEL_DEMO_ID = 3;
   static final int MENU_EXTRA_ID = 4;
   static final int MENU_OPTIONS_ID = 5;
   static final int MENU_MULTIPLAYER_ID = 6;
   float m_fIdleTimeToDemo = 120.0F;
   UIMenu m_cMenu = null;

   void OnMultiplayer() {
      CoreLogic.m_bMultiplayer = true;
      MenuBackground.SetPlayerType(-1);
      ((SoccerMainMenuModule)this.GetModule()).GetUI(16).Reset();
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(16);
   }

   void OnNoFromDlg(int nID) {
      super.OnNoFromDlg(nID);
      switch (nID) {
         case 1:
            this.OnStartNewChampionship();
         case 0:
      }
   }

   String SB() {
      return this.Start(1, 1);
   }

   void OnKeyPressed(int nKey, char cAscii) {
      this.DisableCallMethod("StartDemo");
      this.CallMethodIn("StartDemo", this.m_fIdleTimeToDemo);
   }

   MenuMain() {
      super.m_sFiles = new String[]{"data\\menu\\scr\\main640.scr", "data\\menu\\scr\\main.scr", "data\\menu\\scr\\main1024.scr"};
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      super.OnUICommand(cSender, nCommand);
      if (nCommand == 1) {
         GameObject.LogLine("-i-- Double Click -----" + cSender.m_sId);
      }

      if (nCommand == 0) {
         int nID = this.TranslateIdToInt(cSender.m_sId);
         if (this.GetModule() != null) {
            switch (nID) {
               case 0:
                  this.OnClose();
                  break;
               case 1:
                  this.OnChampionships();
                  break;
               case 2:
                  this.OnMatch();
                  break;
               case 3:
               default:
                  ((SoccerMenuModule)this.GetModule()).HandleUIClick(nID);
                  break;
               case 4:
                  this.OnExtra();
                  break;
               case 5:
                  this.OnOptions();
                  break;
               case 6:
                  this.OnMultiplayer();
            }
         }

         GameObject.LogLine("-i--  Click -----" + cSender.m_sId);
      }

      if (nCommand == 5) {
         GameObject.LogLine("-i--  Sel -----" + cSender.m_sId + " z menu " + ((UIMenuButton)cSender).GetMenu().m_sId);
      }

      if (nCommand == 6) {
         GameObject.LogLine("-i--  Sel_dbClick -----" + cSender.m_sId + " z menu " + ((UIMenuButton)cSender).GetMenu().m_sId);
      }
   }

   int TranslateIdToInt(String sId) {
      int nID = -1;
      if (sId.equals("ID_QUIT")) {
         nID = 0;
      }

      if (sId.equals("ID_MATCH")) {
         nID = 2;
      }

      if (sId.equals("ID_LOADLEVEL_DEMO")) {
         nID = 3;
      }

      if (sId.equals("ID_OPTIONS")) {
         nID = 5;
      }

      if (sId.equals("ID_CHAMPIONSHIPS")) {
         nID = 1;
      }

      if (sId.equals("ID_MULTIPLAYER")) {
         nID = 6;
      }

      if (sId.equals("ID_EXTRA")) {
         nID = 4;
      }

      return nID;
   }

   void OnUINotify(UIWindow cSender, int nEvent) {
      if (cSender instanceof UIMenuButtonFlying) {
         GameObject.LogLine("OnUINotify " + cSender + " event " + nEvent);
      }

      int nFocus = this.m_cMenu.FindFocus();
      if (nFocus != -1) {
         UIWindow cFocused = this.GetMember(nFocus);
         if (cFocused instanceof UIMenuButtonFlying) {
            GameObject.LogLine("Focused button " + cFocused);
         }
      }

      if (cSender instanceof UIMenuButtonFlying) {
         int nID = this.TranslateIdToInt(cSender.m_sId);
         if (nID != -1) {
            if (nEvent == 0) {
               ((SoccerMainMenuModule)this.GetModule()).SetObjectFocus(nID);
            } else {
               ((SoccerMainMenuModule)this.GetModule()).SetObjectFocus(-1);
            }
         }
      }
   }

   void OnMatch() {
      CoreLogic.m_bMultiplayer = false;
      MenuBackground.SetPlayerType(0);
      ((SoccerMainMenuModule)this.GetModule()).GetUI(2).Reset();
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(2);
   }

   void OnYesFromDlg(int nID) {
      super.OnYesFromDlg(nID);
      switch (nID) {
         case 0:
            SoccerGame.SaveAttrib();
            GameObject.ExitGame();
            break;
         case 1:
            this.OnContinueChampionship();
      }
   }

   void OnStartNewChampionship() {
      CoreLogic.m_bMultiplayer = false;
      CoreLogic.m_bChampionships = true;
      MenuBackground.SetPlayerType(0);
      ((SoccerMainMenuModule)this.GetModule()).GetUI(11).Reset();
      ((SoccerMainMenuModule)this.GetModule()).GetUI(2).Reset();
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(14);
   }

   void OnClose() {
      this.YesNoDialog(0, Text.Get("&MenuMainDlgQuitTitle&"), Text.Get("&MenuMainDlgQuitQuestion&"), null, null);
   }

   public void OnInit() {
      super.OnInit();
      this.AddToSlideIn((UIButton)this.GetElem("ID_MATCH"), 0.0F);
      this.AddToSlideIn((UIButton)this.GetElem("ID_CHAMPIONSHIPS"), 0.075F);
      this.AddToSlideIn((UIButton)this.GetElem("ID_EXTRA"), 0.15F);
      this.AddToSlideIn((UIButton)this.GetElem("ID_MULTIPLAYER"), 0.22500001F);
      this.m_cMenu = (UIMenu)this.GetElem("ID_MENU");
   }

   void OnContinueChampionship() {
      ((SoccerMainMenuModule)this.GetModule()).GetUI(11).Reset();
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(11);
   }

   void OnExtra() {
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(15);
   }

   public void Hide() {
      this.DisableCallMethod("StartDemo");
      super.Hide();
   }

   void StartDemo() {
      PlayerSave player = CoreLogic.GetPlayer();
      int nLastAvailable = -1;
      int[] nAvailableTeams = new int[12];

      for (int i = 0; i < 12; i++) {
         if (player.IsTeamAvailable(i)) {
            nAvailableTeams[++nLastAvailable] = i;
         }
      }

      int nTeamId = SoccerGame.GetRandom(0, nLastAvailable);
      int nTeam = nAvailableTeams[nTeamId];
      int nOpponentId = SoccerGame.GetRandom(0, nLastAvailable);
      if (nOpponentId == nTeamId) {
         nOpponentId = (nTeamId + 1) % nLastAvailable;
      }

      int nOpponent = nAvailableTeams[nOpponentId];
      CoreLogic.m_bDemo = true;
      CoreLogic.m_nNextLevel = ETeams.GetHomeField(nTeam);
      CoreLogic.m_cTeamDataLeft = ETeams.GetTeamData(nTeam);
      CoreLogic.m_cTeamDataRight = ETeams.GetTeamData(nOpponent);
      SoccerGame.game.GetCommentator().HideNow();
      SoccerGame.game.RunModule();
   }

   void OnOptions() {
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(5);
   }

   public void Show() {
      this.DisableCallMethod("StartDemo");
      this.CallMethodIn("StartDemo", this.m_fIdleTimeToDemo);
      CoreLogic.m_bChampionships = false;
      CoreLogic.m_bDemo = false;
      CoreLogic.m_bMultiplayer = false;
      super.Show();
   }

   public void OnCreate() {
      super.OnCreate();
   }

   void OnChampionships() {
      Championships ch = this.GetChampionships();
      if (ch.IsChampionshipInProgress()) {
         this.YesNoDialog(1, Text.Get("&MenuMainContinueChTitle&"), Text.Get("&MenuMainContinueChQuestion&"), null, null);
      } else {
         this.OnStartNewChampionship();
      }
   }

   Championships GetChampionships() {
      return CoreLogic.GetPlayer().m_cChampionships;
   }

   void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
      super.OnMouseMove(fMouseX, fMouseY, iButtonsFlags);
      this.DisableCallMethod("StartDemo");
      this.CallMethodIn("StartDemo", this.m_fIdleTimeToDemo);
   }

   String Start(int nAnimal1, int nAnimal2) {
      CoreLogic.m_bDemo = true;
      CoreLogic.m_nNextLevel = ETeams.GetHomeField(nAnimal1);
      CoreLogic.m_cTeamDataLeft = ETeams.GetTeamData(nAnimal1);
      CoreLogic.m_cTeamDataRight = ETeams.GetTeamData(nAnimal2);
      SoccerGame.game.GetCommentator().HideNow();
      SoccerGame.game.RunModule();
      return "<Graja " + CoreLogic.m_cTeamDataLeft.m_sNameAbr + " z " + CoreLogic.m_cTeamDataRight.m_sNameAbr + ">";
   }
}
