public class MenuExtra extends SoccerUserInterface {
   static final String BACK = "ID_BACK";
   static final String OK = "ID_OK";
   static final String LISTBUTTON = "ID_BUTTON";
   static final int ID_BACK = 1100;
   static final int ID_OK = 1101;
   static final int ID_LISTBUTTON = 1102;
   String[] m_sExtraScreens = new String[]{
      "data/menu/xtras/E1HighwayWarior.png",
      "data/menu/xtras/E2CutDownTrees.png",
      "data/menu/xtras/E3ParkMaze.png",
      "data/menu/xtras/E4TheRedPlanet.png",
      "data/menu/xtras/E5RainingCats&Dogs.png",
      "data/menu/xtras/E6ThreeASide.png"
   };
   UIListBox m_cList = null;
   UIWindow m_cScreen = null;
   int m_nScreenTex = 0;

   void OnListButton() {
      int nIndex = this.m_cList.GetSelection();
      if (nIndex != -1) {
         Object cData = this.m_cList.GetItem(nIndex).GetData();
         int nLevel = ((Integer)cData).intValue();
         if (CoreLogic.GetPlayer() != null) {
            ((UIButton)this.GetElem("ID_OK")).SetDisabled(!CoreLogic.GetPlayer().IsExtraAvailable(nLevel));
         }

         int nTex = this.m_nScreenTex;
         this.m_nScreenTex = this.m_cScreen.AddTexture(this.m_sExtraScreens[nIndex], true, true);
         if (nTex != 0) {
            this.m_cScreen.ReleaseTexture(nTex);
         }

         this.m_cScreen.SetTexture(this.m_nScreenTex, new Rect(0.0F, 0.0F, 1.0F, 1.0F));
      } else if (this.m_nScreenTex != 0) {
         this.m_cScreen.ReleaseTexture(this.m_nScreenTex);
         this.m_nScreenTex = 0;
         this.m_cScreen.SetNoTexture();
      }
   }

   void OnOK() {
      int nIndex = this.m_cList.GetSelection();
      if (nIndex != -1) {
         Object cData = this.m_cList.GetItem(nIndex).GetData();
         int nLevel = ((Integer)cData).intValue();
         if (CoreLogic.GetPlayer().IsExtraAvailable(nLevel)) {
            SoccerGame.GetCoreLogic();
            CoreLogic.m_nNextLevel = 15 + nIndex;
            ((SoccerMainMenuModule)this.GetModule()).GetUI(2).Reset();
            ((SoccerMainMenuModule)this.GetModule()).ShowUI(2);
         }
      }
   }

   void OnBack() {
      ((SoccerMainMenuModule)this.GetModule()).ShowUI(0);
   }

   MenuExtra() {
      super.m_sFiles = new String[]{"data/menu/scr/Extra640.scr", "data/menu/scr/Extra.scr", "data/menu/scr/Extra1024.scr"};
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      super.OnUICommand(cSender, nCommand);
      if (nCommand == 1 && cSender.m_sId.equals("ID_BUTTON")) {
         this.OnOK();
      }

      if (nCommand == 0) {
         int nID = -1;
         if (cSender.m_sId.equals("ID_BACK")) {
            nID = 1100;
         }

         if (cSender.m_sId.equals("ID_OK")) {
            nID = 1101;
         }

         if (cSender.m_sId.equals("ID_BUTTON")) {
            nID = 1102;
         }

         if (this.GetModule() != null) {
            switch (nID) {
               case 1100:
                  this.OnBack();
                  break;
               case 1101:
                  this.OnOK();
                  break;
               case 1102:
                  this.OnListButton();
                  break;
               default:
                  ((SoccerMenuModule)this.GetModule()).HandleUIClick(nID);
            }
         }

         GameObject.LogLine("-i--  Click -----" + cSender.m_sId);
      }

      if (nCommand == 6 && cSender.m_sId.equals("ID_BUTTON")) {
         this.OnOK();
      }
   }

   void Info(String sText) {
      this.DisplayText(sText);
   }

   String GetScreenTexName(int nExtra) {
      return this.m_sExtraScreens[nExtra - 15];
   }

   void UpdateList() {
      for (int i = 0; i < this.m_cList.GetItemCount(); i++) {
         UIButton btn = this.m_cList.GetItem(i);
         int nLevel = ((Integer)btn.GetData()).intValue();
         if (CoreLogic.GetPlayer() != null) {
            if (CoreLogic.GetPlayer().IsExtraAvailable(nLevel)) {
               btn.SetText(Text.Get(CoreLogic.GetLevelName(nLevel)));
            } else {
               btn.SetText(Text.Get("&LevelExtraUnavail&"));
            }
         }
      }
   }

   void FillList() {
      for (int i = 15; i < 21; i++) {
         this.m_cList.AddItem(Text.Get("&LevelExtraUnavail&"), new Integer(i));
      }
   }

   void Reset() {
   }

   public void OnInit() {
      super.OnInit();
      this.Reset();
      this.AddToSlideIn((UIButton)this.GetElem("ID_BACK"));
      this.AddToSlideIn((UIButton)this.GetElem("ID_OK"));
      this.m_cList = (UIListBox)this.GetElem("ID_LISTBOX");
      this.m_cScreen = this.GetElem("ID_SCREEN");
      this.FillList();
   }

   public void Hide() {
      super.Hide();
   }

   public void Show() {
      this.m_cList.SetSelection(0);
      this.UpdateList();
      this.OnListButton();
      super.Show();
   }

   public void OnCreate() {
      super.OnCreate();
   }
}
