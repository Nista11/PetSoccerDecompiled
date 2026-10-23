public class MenuMultiplayerLeague extends SoccerUserInterface {
   static final String BACK = "ID_BACK";
   static final String OK = "ID_OK";
   static final int ID_BACK = 1100;
   static final int ID_OK = 1101;
   MenuMultiplayerLeague.TeamInfo[] m_tTeamWindows = new MenuMultiplayerLeague.TeamInfo[6];
   UIStaticBlinking[] m_tMatchWindows = new UIStaticBlinking[15];
   MatchData[] m_tMatches = new MatchData[15];
   MatchData m_cCurMatch = null;
   java.util.Vector m_vTeams = null;
   java.util.Vector m_vTeamsSorted = new java.util.Vector();
   UIStatic m_cInfo = null;
   UIStatic m_cInfoTitle = null;
   UIWindow m_cTeamsFrame = null;
   int m_nCurMatch = 0;
   int m_nMatches = 0;

   void OnOK() {
      if (this.m_nCurMatch >= this.m_nMatches) {
         for (int i = 0; i < this.m_tMatches.length; i++) {
            this.m_tMatches[i].ResetResults();
            this.m_tMatches[i].SwitchSides();
            this.m_nCurMatch = 0;
            this.Show();
         }

         for (int i = 0; i < this.m_tTeamWindows.length; i++) {
            this.m_tTeamWindows[i].EndBlink();
         }
      } else {
         this.m_cCurMatch = this.m_tMatches[this.m_nCurMatch];
         if (this.m_cCurMatch != null) {
            this.PlayMatch(this.m_cCurMatch);
         }
      }
   }

   void OnBack() {
      ((SoccerMainMenuModule)this.GetModule()).GetUI(16).Reset();
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(16);
   }

   void OnKeyPressed(int nKey, char cAscii) {
      switch (nKey) {
         case 157:
            if (SoccerGame.m_bDebug) {
               GameObject.CrashLog(this.toStringData());
            }
      }
   }

   void SetPlayers(java.util.Vector vTeams) {
      this.m_vTeams = vTeams;

      for (int i = 0; i < vTeams.size(); i++) {
         this.m_vTeamsSorted.addElement(vTeams.elementAt(i));
      }

      new java.util.Vector();
      MenuMultiplayer.MpTeamRecord cTeam1 = null;
      MenuMultiplayer.MpTeamRecord cTeam2 = null;
      int nTeams = this.m_vTeamsSorted.size();

      for (int i = 1; i < nTeams; i++) {
         for (int j = 0; j < nTeams; j++) {
            int nTeam1 = j;
            int nTeam2 = j + i;
            if (nTeam2 < nTeams) {
               this.m_tMatches[this.m_nMatches] = new MatchData(nTeam1, nTeam2);
               this.m_tMatches[this.m_nMatches].RandomizeSides();
               this.m_nMatches++;
            }
         }
      }

      if (SoccerGame.m_bDebug) {
         GameObject.CrashLog(this.toStringData());
      }
   }

   MenuMultiplayerLeague() {
      super.m_sFiles = new String[]{
         "data\\menu\\scr\\MultiplayerLeague640.scr", "data\\menu\\scr\\MultiplayerLeague.scr", "data\\menu\\scr\\MultiplayerLeague1024.scr"
      };
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      super.OnUICommand(cSender, nCommand);
      if (nCommand == 1) {
         GameObject.LogLine("-i-- Double Click -----" + cSender.m_sId);
      }

      if (nCommand == 0) {
         int nID = -1;
         if (cSender.m_sId.equals("ID_BACK")) {
            nID = 1100;
         }

         if (cSender.m_sId.equals("ID_OK")) {
            nID = 1101;
         }

         if (this.GetModule() != null) {
            switch (nID) {
               case 1100:
                  this.OnBack();
                  break;
               case 1101:
                  this.OnOK();
                  break;
               default:
                  ((SoccerMenuModule)this.GetModule()).HandleUIClick(nID);
            }
         }
      }
   }

   void FillTeamTab() {
      this.m_tTeamWindows[0] = new MenuMultiplayerLeague.TeamInfo(
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_NAME_1"),
         (UIWindowBlinking)this.m_cTeamsFrame.GetElem("ID_LOGO_1"),
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_SCORE_1")
      );
      this.m_tTeamWindows[1] = new MenuMultiplayerLeague.TeamInfo(
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_NAME_2"),
         (UIWindowBlinking)this.m_cTeamsFrame.GetElem("ID_LOGO_2"),
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_SCORE_2")
      );
      this.m_tTeamWindows[2] = new MenuMultiplayerLeague.TeamInfo(
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_NAME_3"),
         (UIWindowBlinking)this.m_cTeamsFrame.GetElem("ID_LOGO_3"),
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_SCORE_3")
      );
      this.m_tTeamWindows[3] = new MenuMultiplayerLeague.TeamInfo(
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_NAME_4"),
         (UIWindowBlinking)this.m_cTeamsFrame.GetElem("ID_LOGO_4"),
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_SCORE_4")
      );
      this.m_tTeamWindows[4] = new MenuMultiplayerLeague.TeamInfo(
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_NAME_5"),
         (UIWindowBlinking)this.m_cTeamsFrame.GetElem("ID_LOGO_5"),
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_SCORE_5")
      );
      this.m_tTeamWindows[5] = new MenuMultiplayerLeague.TeamInfo(
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_NAME_6"),
         (UIWindowBlinking)this.m_cTeamsFrame.GetElem("ID_LOGO_6"),
         (UIStatic)this.m_cTeamsFrame.GetElem("ID_SCORE_6")
      );
   }

   void PlayMatch(MatchData cMatch) {
      if (cMatch == null) {
         Tools.CrashLogError("MenuMultiplayerLeague.PlayMatch cMatch == null");
      }

      Match.m_cMatchData = cMatch;
      if (SoccerGame.m_bDebug) {
         GameObject.CrashLog("Setting Match.m_cMatchData to " + cMatch + "\n");
      }

      TeamData cTeamHost = this.GetTeam(cMatch.m_nTeamHost).GetTeamData();
      CoreLogic.m_cTeamDataLeft = cTeamHost;
      CoreLogic.m_cTeamDataRight = this.GetTeam(cMatch.m_nTeamGuest).GetTeamData();
      int nLevel = ETeams.GetHomeField(cTeamHost.m_nAnimalType);
      CoreLogic.m_nNextLevel = nLevel;
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(9);
   }

   String toStringData() {
      String s = "Multiplayer players :\n";

      for (int i = 0; i < this.m_vTeamsSorted.size(); i++) {
         s = s + ((MenuMultiplayer.MpTeamRecord)this.m_vTeamsSorted.elementAt(i)).m_sPlayerName + "\n";
      }

      s = s + "\nand matches :\n";

      for (int i = 0; i < this.m_tMatches.length; i++) {
         MatchData match = this.m_tMatches[i];
         if (match != null) {
            String player1 = this.GetTeam(match.m_nTeamHost).m_sPlayerName;
            String player2 = this.GetTeam(match.m_nTeamGuest).m_sPlayerName;
            s = s + player1 + " vs " + player2 + "\n";
         }
      }

      return s;
   }

   void Reset() {
      this.m_cCurMatch = null;
      this.m_nCurMatch = 0;
      this.m_nMatches = 0;
      this.m_vTeams = null;
      this.m_vTeamsSorted.removeAllElements();

      for (int i = 0; i < this.m_tTeamWindows.length; i++) {
         this.m_tTeamWindows[i].EndBlink();
      }

      for (int i = 0; i < this.m_tMatches.length; i++) {
         this.m_tMatches[i] = null;
      }
   }

   public void OnInit() {
      super.OnInit();
      this.m_cInfo = (UIStatic)this.GetElem("ID_INFO");
      this.m_cInfoTitle = (UIStatic)this.GetElem("ID_INFO_FRAME");
      this.m_cTeamsFrame = this.GetElem("ID_TEAMS");
      this.AddToSlideIn((UIButton)this.GetElem("ID_BACK"));
      this.AddToSlideIn((UIButton)this.GetElem("ID_OK"));
      this.FillTeamTab();
      this.FillMatchWindowsTab();
      this.ProcessKb(true);
   }

   MenuMultiplayer.MpTeamRecord GetTeam(int nTeam) {
      return nTeam < this.m_vTeams.size() ? (MenuMultiplayer.MpTeamRecord)this.m_vTeams.elementAt(nTeam) : null;
   }

   void SortTeams() {
      MenuMultiplayer.MpTeamRecord team = null;
      MenuMultiplayer.MpTeamRecord teamMax = null;
      int nSize = this.m_vTeamsSorted.size();
      int nMax = -1;

      for (int i = 0; i < nSize; i++) {
         nMax = -1;

         for (int j = i; j < nSize; j++) {
            team = (MenuMultiplayer.MpTeamRecord)this.m_vTeamsSorted.elementAt(j);
            int nScore = team.m_nPoints;
            if (nScore > nMax) {
               teamMax = team;
               nMax = nScore;
            }
         }

         this.m_vTeamsSorted.removeElement(teamMax);
         this.m_vTeamsSorted.insertElementAt(teamMax, i);
      }
   }

   public void Hide() {
      super.Hide();
   }

   void SetTeamInfo(int nTeamPos, MenuMultiplayer.MpTeamRecord cTeam) {
      this.m_tTeamWindows[nTeamPos].SetInfo(cTeam);
   }

   void ShowMatches() {
      MenuMultiplayer.MpTeamRecord cTeam1 = null;
      MenuMultiplayer.MpTeamRecord cTeam2 = null;
      MatchData cMatch = null;

      for (int i = 0; i < 15; i++) {
         cMatch = this.m_tMatches[i];
         if (cMatch != null) {
            cTeam1 = this.GetTeam(cMatch.m_nTeamHost);
            cTeam2 = this.GetTeam(cMatch.m_nTeamGuest);
         }

         this.m_tMatchWindows[i].Show();
         if (i == this.m_nCurMatch) {
            this.m_tMatchWindows[i].BlinkText();
         } else {
            this.m_tMatchWindows[i].EndBlinkText();
         }

         if (i < this.m_nCurMatch) {
            this.m_tMatchWindows[i].SetText(cTeam1.m_sPlayerName + " " + cMatch.m_nGoalsHost + " : " + cMatch.m_nGoalsGuest + " " + cTeam2.m_sPlayerName);
         }

         if (i >= this.m_nCurMatch && i < this.m_nMatches) {
            this.m_tMatchWindows[i].SetText(cTeam1.m_sPlayerName + Text.Get("&NowPlayingAnd&") + cTeam2.m_sPlayerName);
         }

         if (i >= this.m_nMatches) {
            this.m_tMatchWindows[i].Hide();
         }
      }
   }

   public void Show() {
      super.m_sTitle = "";
      if (Match.m_cMatchData != null) {
         MatchData cMatchData = Match.m_cMatchData;
         if (cMatchData.m_nGoalsHost == cMatchData.m_nGoalsGuest) {
            this.GetTeam(cMatchData.m_nTeamHost).m_nPoints++;
            this.GetTeam(cMatchData.m_nTeamGuest).m_nPoints++;
         }

         if (cMatchData.m_nGoalsHost > cMatchData.m_nGoalsGuest) {
            this.GetTeam(cMatchData.m_nTeamHost).m_nPoints += 3;
         }

         if (cMatchData.m_nGoalsHost < cMatchData.m_nGoalsGuest) {
            this.GetTeam(cMatchData.m_nTeamGuest).m_nPoints += 3;
         }

         Match.m_cMatchData = null;
         this.m_nCurMatch++;
      }

      int nMatch = this.m_nCurMatch + 1;
      if (nMatch > this.m_nMatches) {
         nMatch--;
      }

      this.m_cInfoTitle.SetText(Text.Get("&MenuMultiplayerLeagueInfoTitle1&") + nMatch + Text.Get("&MenuMultiplayerLeagueInfoTitle2&") + this.m_nMatches);
      if (this.m_nCurMatch >= this.m_nMatches) {
         ((UIButton)this.GetElem("ID_OK")).SetText(Text.Get("&MenuMultiplayerLeagueRematch&"));
      } else {
         ((UIButton)this.GetElem("ID_OK")).SetText(Text.Get("&MenuOK&"));
      }

      this.SortTeams();
      this.ShowTeams();
      this.ShowMatches();
      super.Show();
   }

   public void OnCreate() {
      super.OnCreate();
   }

   void FillMatchWindowsTab() {
      this.m_tMatchWindows[0] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_1");
      this.m_tMatchWindows[1] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_2");
      this.m_tMatchWindows[2] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_3");
      this.m_tMatchWindows[3] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_4");
      this.m_tMatchWindows[4] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_5");
      this.m_tMatchWindows[5] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_6");
      this.m_tMatchWindows[6] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_7");
      this.m_tMatchWindows[7] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_8");
      this.m_tMatchWindows[8] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_9");
      this.m_tMatchWindows[9] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_10");
      this.m_tMatchWindows[10] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_11");
      this.m_tMatchWindows[11] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_12");
      this.m_tMatchWindows[12] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_13");
      this.m_tMatchWindows[13] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_14");
      this.m_tMatchWindows[14] = (UIStaticBlinking)this.m_cInfo.GetElem("ID_MATCH_15");
   }

   void ShowTeams() {
      MenuMultiplayer.MpTeamRecord team = null;
      int nTeamCount = this.m_vTeamsSorted.size();

      for (int i = 0; i < 6; i++) {
         if (i < nTeamCount) {
            team = (MenuMultiplayer.MpTeamRecord)this.m_vTeamsSorted.elementAt(i);
            this.SetTeamInfo(i, team);
         } else {
            this.SetTeamInfo(i, null);
         }
      }

      int nMaxPoints = ((MenuMultiplayer.MpTeamRecord)this.m_vTeamsSorted.elementAt(0)).m_nPoints;
      if (this.m_nCurMatch >= this.m_nMatches) {
         for (int i = 0; i < nTeamCount; i++) {
            if (((MenuMultiplayer.MpTeamRecord)this.m_vTeamsSorted.elementAt(i)).m_nPoints == nMaxPoints) {
               this.m_tTeamWindows[i].Blink();
            }
         }
      }
   }

   Championships GetChampionships() {
      return CoreLogic.GetPlayer().m_cChampionships;
   }

   public class TeamInfo {
      UIWindowBlinking m_cLogo;
      UIStatic m_cName;
      UIStatic m_cScore;

      TeamInfo(UIStatic cName, UIWindowBlinking cLogo, UIStatic cScore) {
         
         this.m_cLogo = null;
         this.m_cName = null;
         this.m_cScore = null;
         this.m_cLogo = cLogo;
         this.m_cName = cName;
         this.m_cScore = cScore;
      }

      void Blink() {
         this.m_cLogo.Blink();
      }

      void SetInfo(MenuMultiplayer.MpTeamRecord cTeam) {
         if (cTeam != null) {
            this.m_cScore.Show();
            this.m_cLogo.SetTexture(cTeam.GetTeamData().m_cLogo);
            this.m_cName.SetText(cTeam.GetTeamData().m_sNameAbr + " (" + cTeam.m_sPlayerName + ")");
            this.m_cScore.SetText(String.valueOf(cTeam.m_nPoints));
         } else {
            this.m_cScore.Hide();
         }
      }

      void EndBlink() {
         this.m_cLogo.EndBlink();
      }
   }
}
