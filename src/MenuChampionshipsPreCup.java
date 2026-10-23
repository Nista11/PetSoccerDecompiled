public class MenuChampionshipsPreCup extends SoccerUserInterface {
   static final String BACK = "ID_BACK";
   static final String OK = "ID_OK";
   static final int ID_BACK = 1100;
   static final int ID_OK = 1101;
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
   Vector m_vCupPos = new Vector(480.0F, 298.0F, 416.0F);
   UIStatic m_cInfo = null;

   void OnOK() {
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(2);
   }

   void AnnounceCup() {
      Commentator comm = SoccerGame.GetCommModule().GetCommentator();
      Championships champ = CoreLogic.GetPlayer().m_cChampionships;
      int nCup = champ.m_nCurChampionships;
      int nFavourite = -1;
      if (champ.m_nPrevChampWinner != -1) {
         nFavourite = champ.m_nPrevChampWinner;
      } else {
         nFavourite = Championships.m_nFinalOpponents[nCup];
      }

      comm.AnnounceCup(champ.m_nCurChampionships, nFavourite);
   }

   void OnBack() {
      Commentator comm = SoccerGame.GetCommModule().GetCommentator();
      comm.StopTalking();
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(0);
   }

   void OnKeyPressed(int nKey, char cAscii) {
      if (SoccerGame.m_bDebug) {
      }
   }

   MenuChampionshipsPreCup() {
      super.m_sFiles = new String[]{
         "data\\menu\\scr\\ChampionshipsPreCup640.scr", "data\\menu\\scr\\ChampionshipsPreCup.scr", "data\\menu\\scr\\ChampionshipsPreCup1024.scr"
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

   void NewChampionships() {
   }

   void Reset() {
   }

   public void OnInit() {
      super.OnInit();
      this.AddToSlideIn((UIButton)this.GetElem("ID_BACK"));
      this.AddToSlideIn((UIButton)this.GetElem("ID_OK"));
      this.m_cInfo = (UIStatic)this.GetElem("ID_INFO");
      this.ProcessKb(true);
   }

   public void Hide() {
      super.Hide();
      if (this.m_cCup != null) {
         this.m_cCup.StopAnim("");
         this.m_cCup.DeactivateOnModule();
      }
   }

   public void Show() {
      Championships ch = this.GetChampionships();
      if (ch == null) {
         CoreLogic.SetPlayer(SoccerGame.GetCoreLogic().GetPlayer(0));
         ch = this.GetChampionships();
      }

      int nCup = ch.m_nCurChampionships;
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
      String sText = Text.Get("&MenuChampionshipsPreCupInfo1&")
         + Championships.GetCupName(nCup)
         + Text.Get("&MenuChampionshipsPreCupInfo2&")
         + Text.Get("&MenuChampionshipsPreCupInfo3&");
      this.m_cInfo.SetText(sText);
      super.Show();
      this.CallMethodIn("AnnounceCup", 0.0F);
   }

   public void OnCreate() {
      super.OnCreate();
   }

   Championships GetChampionships() {
      return CoreLogic.GetPlayer() != null ? CoreLogic.GetPlayer().m_cChampionships : null;
   }
}
