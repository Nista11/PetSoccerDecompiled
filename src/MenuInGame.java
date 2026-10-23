public class MenuInGame extends SoccerUserInterface {
   MenuYesNoDialog m_cYesNo = null;
   boolean m_bMatchEnd = false;
   boolean m_bMatchHalfTime = false;
   UIStatic m_cResult = null;
   UIStatic m_cTeam1 = null;
   UIStatic m_cTeam2 = null;
   UIStatic m_cTeam1Info = null;
   UIStatic m_cTeam2Info = null;
   UIStatic m_cHalf = null;
   UIButton m_cExit = null;
   SoccerModule m_cGameModule = null;
   static final int ID_QUIT = 0;
   static final int ID_CONTINUE = 1;
   static final int ID_RE_MATCH = 2;
   static final int YESNO_QUIT = 0;
   static final int YESNO_RESTART = 1;

   MenuInGame() {
      super.m_sFiles = new String[]{"data/menu/scr/InGame640.scr", "data/menu/scr/InGame.scr", "data/menu/scr/InGame1024.scr"};
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      super.OnUICommand(cSender, nCommand);
      if (nCommand == 0) {
         int nID = -1;
         if (cSender.m_sId.equals("ID_QUIT")) {
            nID = 0;
         }

         if (cSender.m_sId.equals("ID_CONTINUE")) {
            nID = 1;
         }

         if (cSender.m_sId.equals("ID_RE_MATCH")) {
            nID = 2;
         }

         if (this.m_cGameModule != null) {
            switch (nID) {
               case 0:
                  this.OnQuit();
                  break;
               case 1:
               default:
                  this.m_cGameModule.HandleUIClick(nID);
                  break;
               case 2:
                  this.OnRestarMatch();
            }
         }
      }
   }

   void OnQuit() {
      if (!this.m_bMatchEnd) {
         this.YesNoDialog(0, Text.Get("&InGameYNQuitTitle&"), Text.Get("&InGameYNQuitQuestion&"), null, null);
      } else {
         this.Quit();
      }
   }

   void OnRestarMatch() {
      this.YesNoDialog(1, Text.Get("&InGameYNRestartTitle&"), Text.Get("&InGameYNRestartQuestion&"), null, null);
   }

   void OnYesFromDlg(int nID) {
      super.OnYesFromDlg(nID);
      switch (nID) {
         case 0:
            this.Quit();
            break;
         case 1:
            this.m_cGameModule.OnMenuRestartMatch();
      }
   }

   public void OnInit() {
      this.m_cGameModule = SoccerGame.activeLevelModule;
      super.OnInit();
      this.m_cResult = (UIStatic)this.GetElem("ID_RESULT");
      this.m_cTeam1 = (UIStatic)this.GetElem("ID_TEAM_1");
      this.m_cTeam2 = (UIStatic)this.GetElem("ID_TEAM_2");
      this.m_cTeam1Info = (UIStatic)this.GetElem("ID_INFO_VALUES_1");
      this.m_cTeam2Info = (UIStatic)this.GetElem("ID_INFO_VALUES_2");
      this.m_cHalf = (UIStatic)this.GetElem("ID_HALF");
      this.m_cExit = (UIButton)this.GetElem("ID_QUIT");
      this.AddToSlideIn(this.GetElem("ID_CONTINUE"), 0.0F);
      this.AddToSlideIn(this.GetElem("ID_RE_MATCH"), 0.075F);
      this.AddToSlideIn(this.GetElem("ID_QUIT"), 0.15F);
   }

   void Quit() {
      SoccerGame.GetCommModule().HideReplaySign();
      this.GetModule().Deactivate();
      this.m_cGameModule.TimerSetSpeedUp(1.0F);
      this.m_cGameModule.TimerStart();
      if (!CoreLogic.m_bChampionships && !CoreLogic.m_bMultiplayer) {
         Match.m_cMatchData = null;
      } else if (!this.m_bMatchEnd) {
         Match.m_cMatchData = null;
      }

      SoccerGame.game.ExitToMenu();
   }

   void ShowInfo() {
      AIMatch cMatch = SoccerModule.m_cMatch;
      SoccerModule mod = this.m_cGameModule;
      String sResult = new String(SoccerModule.m_cMatch.m_nScoreLeft + " : " + SoccerModule.m_cMatch.m_nScoreRight);
      this.m_cResult.SetText(sResult);
      if (CoreLogic.m_cTeamDataLeft != null) {
         this.m_cTeam1.SetText(CoreLogic.m_cTeamDataLeft.m_sName);
      } else {
         this.m_cTeam1.SetText("zespół downa");
      }

      if (CoreLogic.m_cTeamDataRight != null) {
         this.m_cTeam2.SetText(CoreLogic.m_cTeamDataRight.m_sName);
      } else {
         this.m_cTeam2.SetText("team deathmatch");
      }

      int nPlayer1Team = 0;
      int nPlayer2Team = 1;
      byte var9;
      byte var10;
      if (cMatch.m_nHalfNo != 0 && !SoccerModule.m_cMatch.m_bGoldGoal) {
         var9 = 1;
         var10 = 0;
      } else {
         var9 = 0;
         var10 = 1;
      }

      int nBallPossesion = (int)SoccerModule.m_cMatch.GetEntirePossesion(var9);
      int nSuperCount = SoccerModule.m_cMatch.GetSuperCount(var9);
      int nShootCount = SoccerModule.m_cMatch.GetShootCount(var9);
      this.m_cTeam1Info.SetText(nShootCount + "\n" + nBallPossesion + "% \n" + nSuperCount + " \n");
      if (!SoccerModule.m_cMatch.m_bBallPossesToCount) {
         nBallPossesion = 0;
      } else {
         nBallPossesion = 100 - nBallPossesion;
      }

      nSuperCount = SoccerModule.m_cMatch.GetSuperCount(var10);
      nShootCount = SoccerModule.m_cMatch.GetShootCount(var10);
      this.m_cTeam2Info.SetText(nShootCount + "\n" + nBallPossesion + "% \n" + nSuperCount + " \n");
      if (SoccerModule.m_cMatch.m_bGoldGoal) {
         this.m_cHalf.SetText(Text.Get("&InGameGoldenShot&"));
      } else if (this.m_bMatchHalfTime) {
         this.m_cHalf.SetText(Text.Get("&InGameAfterHalfOne&"));
      } else if (this.m_bMatchEnd) {
         this.m_cHalf.SetText(Text.Get("&InGameAfterMatchEnd&"));
      } else if (cMatch.m_nHalfNo == 0) {
         this.m_cHalf.SetText(Text.Get("&InGameHalfOne&"));
      } else {
         this.m_cHalf.SetText(Text.Get("&InGameHalfTwo&"));
      }
   }

   public void Show() {
      Commentator comm = SoccerGame.game.GetCommentator();
      comm.ClearCurrComment();
      comm.StopTalking();
      if (this.m_bMatchEnd) {
         this.m_cExit.SetText(Text.Get("&InGameOk&"));
      } else {
         this.m_cExit.SetText(Text.Get("&InGameQuit&"));
      }

      if (this.m_bMatchHalfTime) {
         comm.SayRandom(2);
      }

      ((UIButton)this.GetElem("ID_CONTINUE")).SetDisabled(this.m_bMatchEnd);
      this.ShowInfo();
      this.CenterCursor();
      if (!CoreLogic.m_bDemo) {
         super.Show();
      } else {
         if (!this.m_bMatchEnd && this.m_bMatchHalfTime) {
            this.m_cGameModule.HandleUIClick(1);
         }

         if (this.m_bMatchEnd) {
            this.Quit();
            ((MenuMain)SoccerGame.firstMenuModule.GetUI(0)).CallMethodIn("StartDemo", 20.0F);
         }

         if (!this.m_bMatchEnd && !this.m_bMatchHalfTime) {
            this.Quit();
         }
      }
   }

   public void OnCreate() {
      SoccerGame.IncInGame();
      super.OnCreate();
   }

   public void OnDestroy() {
      this.m_cGameModule = null;
      this.m_cResult = null;
      this.m_cTeam1 = null;
      this.m_cTeam2 = null;
      this.m_cTeam1Info = null;
      this.m_cTeam2Info = null;
      this.m_cHalf = null;
      this.m_cExit = null;
      super.m_cYesNoDlg = null;
   }
}
