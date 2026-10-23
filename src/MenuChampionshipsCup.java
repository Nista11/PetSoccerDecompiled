public class MenuChampionshipsCup extends SoccerUserInterface {
   static final String MENU = "ID_EXIT";
   static final int ID_MENU = 5100;
   static final String[] m_sCups = new String[]{
      "data\\meshes\\Champions\\Puchar01.3DA",
      "data\\meshes\\Champions\\Puchar02.3DA",
      "data\\meshes\\Champions\\Puchar03.3DA",
      "data\\meshes\\Champions\\Puchar04.3DA",
      "data\\meshes\\Champions\\Puchar05.3DA",
      "data\\meshes\\Champions\\Puchar06.3DA",
      "data\\meshes\\Champions\\Puchar07.3DA"
   };
   MeshObject m_cCup = null;
   Vector m_vCupPos = new Vector(480.0F, 301.0F, 410.0F);
   UIStatic m_cInfo = null;
   UIControlObject[] m_tCupIcons = new UIControlObject[7];

   void OnMenu() {
      Championships ch = this.GetChampionships();
      ch.NextChampionship();
      SoccerGame.SaveAttrib();
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(0);
      ((SoccerMainMenuModule)this.GetModule()).PlayMusic();
   }

   void OnKeyPressed(int nKey, char cAscii) {
      if (SoccerGame.m_bDebug) {
         switch (nKey) {
            case 28:
               this.GetChampionships().m_nCurChampionships++;
               this.Show();
               break;
            case 31:
               SoccerGame.m_cSettings.Save();
               break;
            case 38:
               SoccerGame.m_cSettings.Load();
               CoreLogic.SetPlayer(SoccerGame.GetCoreLogic().GetPlayer(0));
               this.Show();
         }
      }
   }

   MenuChampionshipsCup() {
      super.m_sFiles = new String[]{
         "data\\menu\\scr\\ChampionshipsCup640.scr", "data\\menu\\scr\\ChampionshipsCup.scr", "data\\menu\\scr\\ChampionshipsCup1024.scr"
      };
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      super.OnUICommand(cSender, nCommand);
      if (nCommand == 1) {
         GameObject.LogLine("-i-- Double Click -----" + cSender.m_sId);
      }

      if (nCommand == 0) {
         int nID = -1;
         if (cSender.m_sId.equals("ID_EXIT")) {
            nID = 5100;
         }

         if (this.GetModule() != null) {
            switch (nID) {
               case 5100:
                  this.OnMenu();
                  break;
               default:
                  ((SoccerMenuModule)this.GetModule()).HandleUIClick(nID);
            }
         }
      }
   }

   void NewChampionships() {
   }

   void Reset() {
   }

   public void OnInit() {
      super.OnInit();
      this.AddToSlideIn((UIButton)this.GetElem("ID_EXIT"));
      this.m_cInfo = (UIStatic)this.GetElem("ID_INFO");

      for (int i = 0; i < 7; i++) {
         this.m_tCupIcons[i] = (UIControlObject)this.GetElem("ID_CUP_" + (i + 1));
      }

      this.ProcessKb(true);
   }

   public void Hide() {
      super.Hide();
      if (MenuChooseTeam.m_cModuleShowFB != null) {
         MenuChooseTeam.m_cModuleShowFB.Deactivate();
      }

      if (this.m_cCup != null) {
         this.m_cCup.StopAnim("");
         this.m_cCup.DeactivateOnModule();
      }
   }

   public void Show() {
      ((SoccerMainMenuModule)this.GetModule()).PlayMusic();
      Championships ch = this.GetChampionships();
      if (ch == null) {
         CoreLogic.SetPlayer(SoccerGame.GetCoreLogic().GetPlayer(0));
         ch = this.GetChampionships();
      }

      int nTeamBeaten = 2;
      int nCup = ch.m_nCurChampionships;
      if (ch.m_cFinal != null) {
         nTeamBeaten = ch.m_cFinal.GetLooser();
      }

      super.m_sTitle = Championships.GetCupName(nCup);
      if (this.m_cCup == null) {
         this.m_cCup = (MeshObject)this.CreateObject("MeshObject");
         this.GetModule().AddControlObject(this.m_cCup);
         this.m_cCup.DeactivateOnModule();
         this.m_cCup.ClearFlag(4);
         this.m_cCup.ClearFlag(2);
      }

      String sCupMesh = m_sCups[nCup];
      if (!this.m_cCup.MeshName.equalsIgnoreCase(sCupMesh)) {
         this.m_cCup.LoadMesh(sCupMesh);
         this.m_cCup.InitAnimSeq("all", 0, 99);
         this.m_cCup.SetAnimFreq("all", 20.0F);
         this.m_cCup.SetLighting(true);
      }

      this.m_cCup.SetPosition(this.m_vCupPos);
      this.m_cCup.ActivateOnModule();
      this.m_cCup.PlayAnim("all", -1);
      String sText = Text.Get("&MenuChampionshipsCupInfo1&") + ETeams.GetTeamData(nTeamBeaten).m_sName + Text.Get("&MenuChampionshipsCupInfo2&");
      if (ch != null && nCup < 6 && !CoreLogic.GetPlayer().IsExtraAvailable(nCup + 15)) {
         sText = sText + Text.Get("&MenuChampionshipsCupInfoExtra&");
      }

      for (int i = 0; i < 7; i++) {
         if (nCup >= i) {
            this.m_tCupIcons[i].SetTexture(this.m_tCupIcons[i].m_cFocusTexture);
         } else {
            this.m_tCupIcons[i].SetTexture(this.m_tCupIcons[i].m_cNormalTexture);
         }
      }

      this.m_cInfo.SetText(sText);
      MenuChooseTeam.m_cModuleShowFB.Activate();
      MenuChooseTeam.m_cModuleShowFB.SetFootballerCup(ch.m_nPlayerTeam, ch.m_nPlayerTeamClothes);
      super.Show();
   }

   public void OnCreate() {
      super.OnCreate();
   }

   Championships GetChampionships() {
      return CoreLogic.GetPlayer() != null ? CoreLogic.GetPlayer().m_cChampionships : null;
   }
}
