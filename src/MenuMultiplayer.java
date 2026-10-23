public class MenuMultiplayer extends SoccerUserInterface {
   static final String OK = "ID_OK";
   static final String DELETE = "ID_DELETE";
   static final String BUTTON = "ID_BUTTON";
   static final String BACK = "ID_BACK";
   static final String TEAM_NEXT = "ID_NEXT";
   static final String TEAM_PREV = "ID_PREV";
   static final String COLOR_NEXT = "ID_DOWN";
   static final String COLOR_PREV = "ID_UP";
   static final int ID_BACK = 1100;
   static final int ID_OK = 1101;
   static final int ID_DELETE = 201;
   static final int ID_BUTTON = 202;
   static final int ID_TEAM_NEXT = 8001;
   static final int ID_TEAM_PREV = 8002;
   static final int ID_COLOR_NEXT = 8003;
   static final int ID_COLOR_PREV = 8004;
   TeamData[] m_tTeams = null;
   int m_nChosen = 0;
   SoccerMenuShowObjectModule m_cModuleShowFB = null;
   java.util.Vector m_vPlayers = new java.util.Vector();
   UIListBox m_cList = null;
   UIEdit m_cEdit = null;
   UIButton m_cButtonOk = null;
   UIStatic m_cTeamName = null;

   void UpdateOkButton() {
      if (this.m_cList.GetItemCount() < 2) {
         this.m_cButtonOk.SetDisabled(true);
      } else {
         this.m_cButtonOk.SetDisabled(false);
      }
   }

   void OnOK() {
      MenuMultiplayerLeague cMenu = (MenuMultiplayerLeague)((SoccerMainMenuModule)this.GetModule()).GetUI(17);
      cMenu.Reset();
      cMenu.SetPlayers(this.m_vPlayers);
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(17);
   }

   void OnListButton() {
      int nIndex = this.m_cList.GetSelection();
      if (nIndex != -1) {
         this.m_cEdit.SetText(this.m_cList.GetItem(nIndex).m_sText);
         this.m_cEdit.SetCheck(false);
      } else {
         this.m_cEdit.SetText("");
         this.m_cEdit.SetCheck(false);
      }

      this.ShowInfo();
   }

   int FindNameInList(String sName) {
      UIButton btn = null;

      for (int i = 0; i < this.m_cList.GetItemCount(); i++) {
         btn = this.m_cList.GetItem(i);
         if (sName.compareTo(btn.m_sText) == 0) {
            return i;
         }
      }

      return -1;
   }

   void OnBack() {
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(0);
   }

   void OnKeyPressed(int nKey, char c) {
      int nIndex = 0;
      switch (nKey) {
         case 28:
      }
   }

   int FindTeam(int nAnimal) {
      for (int i = 0; i < this.m_tTeams.length; i++) {
         if (this.m_tTeams[i].m_nAnimalType == nAnimal) {
            return i;
         }
      }

      return -1;
   }

   int TranslateIdToInt(String sId) {
      int nID = -1;
      if (sId.equals("ID_OK")) {
         nID = 1101;
      }

      if (sId.equals("ID_DELETE")) {
         nID = 201;
      }

      if (sId.equals("ID_BUTTON")) {
         nID = 202;
      }

      if (sId.equals("ID_BACK")) {
         nID = 1100;
      }

      if (sId.equals("ID_NEXT")) {
         nID = 8001;
      }

      if (sId.equals("ID_PREV")) {
         nID = 8002;
      }

      if (sId.equals("ID_DOWN")) {
         nID = 8003;
      }

      if (sId.equals("ID_UP")) {
         nID = 8004;
      }

      return nID;
   }

   MenuMultiplayer() {
      super.m_sFiles = new String[]{"data\\menu\\scr\\MultiPlayer640.scr", "data\\menu\\scr\\MultiPlayer.scr", "data\\menu\\scr\\MultiPlayer1024.scr"};
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      super.OnUICommand(cSender, nCommand);
      int nID = this.TranslateIdToInt(cSender.m_sId);
      if (nCommand == 0) {
         if (this.GetModule() != null) {
            switch (nID) {
               case 201:
                  this.OnDelete();
                  break;
               case 202:
                  this.OnListButton();
                  break;
               case 1100:
                  this.OnBack();
                  break;
               case 1101:
                  this.OnOK();
                  break;
               case 8001:
                  this.OnTeamNext();
                  break;
               case 8002:
                  this.OnTeamPrev();
                  break;
               case 8003:
                  this.OnColorNext();
                  break;
               case 8004:
                  this.OnColorPrev();
                  break;
               default:
                  ((SoccerMenuModule)this.GetModule()).HandleUIClick(nID);
            }
         }

         GameObject.LogLine("-i--  Click -----" + cSender.m_sId);
      }

      if (nCommand == 3) {
         this.OnEditEnter();
      }
   }

   public void OnInit() {
      super.OnInit();
      this.m_cList = (UIListBox)this.GetElem("ID_LISTBOX");
      this.m_cEdit = (UIEdit)this.GetElem("ID_EDIT");
      this.m_cEdit.m_sForbiddenChars = "\\/~!@#$%^&*_+|{}[]<>?,'\"`";
      this.m_cButtonOk = (UIButton)this.GetElem("ID_OK");
      this.m_cTeamName = (UIStatic)this.GetElem("ID_TEAM_NAME");
      this.AddToSlideIn((UIButton)this.GetElem("ID_OK"));
      this.AddToSlideIn((UIButton)this.GetElem("ID_BACK"), 0.075F);
   }

   void Reset() {
      for (int i = 0; i < this.m_vPlayers.size(); i++) {
         ((MenuMultiplayer.MpTeamRecord)this.m_vPlayers.elementAt(i)).m_nPoints = 0;
      }

      this.m_cModuleShowFB = MenuChooseTeam.m_cModuleShowFB;
      this.m_tTeams = ((MenuChooseTeam)((SoccerMainMenuModule)this.GetModule()).GetUI(2)).GetTeams();
      this.m_cModuleShowFB.ResetScene();
   }

   void OnDelete() {
      int nIndex = this.m_cList.GetSelection();
      if (nIndex != -1) {
         UIButton btn = this.m_cList.GetItem(nIndex);
         MenuMultiplayer.MpTeamRecord cData = (MenuMultiplayer.MpTeamRecord)btn.m_cData;
         this.m_vPlayers.removeElement(cData);
         this.m_cList.RemoveItem(nIndex);
      }

      this.m_cEdit.SetText("");
      this.UpdateOkButton();
      if (this.m_cList.GetItemCount() < 6) {
         this.m_cEdit.SetDisabled(false);
      }
   }

   MenuMultiplayer.MpTeamRecord GetPlayerTeam(int nTeam) {
      return (MenuMultiplayer.MpTeamRecord)this.m_vPlayers.elementAt(nTeam);
   }

   void OnTeamNext() {
      int nPlayer = this.m_cList.GetSelection();
      if (nPlayer != -1) {
         this.m_nChosen++;
         this.m_nChosen = this.m_nChosen % this.m_tTeams.length;
         if (this.m_tTeams[this.m_nChosen] != null && this.m_tTeams[this.m_nChosen].IsAvailable()) {
            MenuMultiplayer.MpTeamRecord cPlayer = this.GetPlayerTeam(nPlayer);
            cPlayer.SetTeamData(this.m_tTeams[this.m_nChosen]);
            this.ShowInfo();
         } else {
            this.OnTeamNext();
         }
      }
   }

   void OnColorNext() {
      int nPlayer = this.m_cList.GetSelection();
      if (nPlayer != -1) {
         MenuMultiplayer.MpTeamRecord cPlayer = this.GetPlayerTeam(nPlayer);
         int nNewClothes = cPlayer.GetTeamData().m_nAnimalClothes + 1;
         if (nNewClothes >= EAnimals.GetClothesCount(cPlayer.GetTeamData().m_nAnimalType)) {
            nNewClothes = 0;
         }

         cPlayer.GetTeamData().m_nAnimalClothes = nNewClothes;
         this.ShowInfo();
      }
   }

   void OnEditEnter() {
      if (this.m_cEdit.m_sEditText.length() > 0) {
         int nExisting = this.FindNameInList(this.m_cEdit.m_sEditText);
         if (nExisting != -1) {
            this.m_cList.EnsureVisible(nExisting);
            this.m_cList.SetSelection(nExisting);
         } else {
            int nCurPlayer = this.m_cList.GetSelection();
            int nCurAnimal = -1;
            if (nCurPlayer != -1) {
               nCurAnimal = ((MenuMultiplayer.MpTeamRecord)this.m_vPlayers.elementAt(nCurPlayer)).GetTeamData().m_nAnimalType;
            } else {
               nCurAnimal = Championships.m_nAvailableTeams[0];
            }

            MenuMultiplayer.MpTeamRecord newPlayer = new MenuMultiplayer.MpTeamRecord( ETeams.GetTeamData(nCurAnimal), this.m_cEdit.m_sEditText);
            int nNew = this.m_cList.AddItem(newPlayer.m_sPlayerName, newPlayer);
            this.m_cList.EnsureVisible(nNew);
            this.m_cList.SetSelection(nNew);
            this.m_vPlayers.addElement(newPlayer);
         }
      } else {
         this.m_cList.SetSelection(-1);
      }

      if (this.m_cList.GetItemCount() == 6) {
         this.m_cEdit.SetDisabled(true);
      }

      this.UpdateOkButton();
      this.ShowInfo();
   }

   void ShowInfo() {
      int nPlayer = this.m_cList.GetSelection();
      if (nPlayer == -1) {
         this.m_cTeamName.SetText("");
         if (this.m_cModuleShowFB.IsActive()) {
            this.m_cModuleShowFB.Deactivate();
         }
      } else {
         MenuMultiplayer.MpTeamRecord cTeam = this.GetPlayerTeam(nPlayer);
         int nPlayerTeam = this.GetPlayerTeam(nPlayer).GetTeamData().m_nAnimalType;
         this.m_cTeamName.SetText(ETeams.GetTeamData(nPlayerTeam).m_sName.toLowerCase());
         if (!this.m_cModuleShowFB.IsActive()) {
            this.m_cModuleShowFB.Activate();
         }

         this.m_nChosen = this.FindTeam(cTeam.GetTeamData().m_nAnimalType);
         if (this.m_cModuleShowFB != null) {
            this.m_cModuleShowFB.SetFootballer(cTeam.GetTeamData().m_nAnimalType, cTeam.GetTeamData().m_nAnimalClothes);
         }
      }
   }

   public void Show() {
      if (this.m_cList != null && this.m_cList.GetItemCount() == 0) {
         if (this.m_vPlayers.size() == 0) {
            MenuMultiplayer.MpTeamRecord cDefPlayer1 = new MenuMultiplayer.MpTeamRecord(
               ETeams.GetTeamData(Championships.m_nAvailableTeams[0]), CoreLogic.GetPlayer().m_Name
            );
            MenuMultiplayer.MpTeamRecord cDefPlayer2 = new MenuMultiplayer.MpTeamRecord(
               ETeams.GetTeamData(Championships.m_nAvailableTeams[1]), Text.Get("&MenuMultiplayerDefPlayer2&")
            );
            this.m_cList.AddItem(cDefPlayer1.m_sPlayerName, cDefPlayer1);
            this.m_cList.AddItem(cDefPlayer2.m_sPlayerName, cDefPlayer2);
            this.m_vPlayers.addElement(cDefPlayer1);
            this.m_vPlayers.addElement(cDefPlayer2);
         } else {
            for (int i = 0; i < this.m_vPlayers.size(); i++) {
               MenuMultiplayer.MpTeamRecord cPlayer = (MenuMultiplayer.MpTeamRecord)this.m_vPlayers.elementAt(i);
               this.m_cList.AddItem(cPlayer.m_sPlayerName, cPlayer);
            }
         }
      }

      this.m_cList.m_ctrlScroll.Hide();
      GameObject.CrashLog("MM.m_sTitle pre\n");
      super.m_sTitle = new String(Text.Get("&MenuTitleMultiplayer&"));
      GameObject.CrashLog("MM.m_sTitle " + super.m_sTitle + "\n");
      this.m_cList.SetSelection(0);
      this.m_cModuleShowFB = MenuChooseTeam.m_cModuleShowFB;
      this.m_tTeams = ((MenuChooseTeam)((SoccerMainMenuModule)this.GetModule()).GetUI(2)).GetTeams();
      this.ShowInfo();
      super.Show();
   }

   public void OnCreate() {
      super.OnCreate();
   }

   void OnTeamPrev() {
      int nPlayer = this.m_cList.GetSelection();
      if (nPlayer != -1) {
         this.m_nChosen += -1;
         if (this.m_nChosen < 0) {
            this.m_nChosen = this.m_tTeams.length - 1;
         }

         if (this.m_tTeams[this.m_nChosen] != null && this.m_tTeams[this.m_nChosen].IsAvailable()) {
            MenuMultiplayer.MpTeamRecord cPlayer = this.GetPlayerTeam(nPlayer);
            cPlayer.SetTeamData(this.m_tTeams[this.m_nChosen]);
            this.ShowInfo();
         } else {
            this.OnTeamPrev();
         }
      }
   }

   void OnColorPrev() {
      int nPlayer = this.m_cList.GetSelection();
      if (nPlayer != -1) {
         MenuMultiplayer.MpTeamRecord cPlayer = this.GetPlayerTeam(nPlayer);
         int nNewClothes = cPlayer.GetTeamData().m_nAnimalClothes - 1;
         if (nNewClothes < 0) {
            nNewClothes = EAnimals.GetClothesCount(cPlayer.GetTeamData().m_nAnimalType) - 1;
         }

         cPlayer.GetTeamData().m_nAnimalClothes = nNewClothes;
         this.ShowInfo();
      }
   }

   public class MpTeamRecord {
      int m_nPoints;
      String m_sPlayerName;
      TeamData m_cTeamData;

      MpTeamRecord(TeamData data, String sPlayer) {
         
         this.m_nPoints = 0;
         this.m_sPlayerName = null;
         this.m_cTeamData = null;
         this.m_cTeamData = new TeamData(data);
         this.m_sPlayerName = new String(sPlayer);
         this.m_cTeamData.m_sName = this.m_sPlayerName;
      }

      void SetTeamData(TeamData data) {
         this.m_cTeamData = new TeamData(data);
         this.m_cTeamData.m_sName = this.m_sPlayerName;
      }

      TeamData GetTeamData() {
         return this.m_cTeamData;
      }
   }
}
