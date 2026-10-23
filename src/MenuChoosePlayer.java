public class MenuChoosePlayer extends SoccerUserInterface {
   static final String CHOOSE_PLAYER_OK = "ID_OK";
   static final String CHOOSE_PLAYER_DELETE = "ID_DELETE";
   static final String CHOOSE_PLAYER_LIST_BUTTON = "ID_BUTTON";
   static final int CHOOSE_PLAYER_OK_ID = 200;
   static final int CHOOSE_PLAYER_DELETE_ID = 201;
   static final int CHOOSE_PLAYER_LIST_BUTTON_ID = 202;
   UIListBox m_cList = null;
   UIEdit m_cEdit = null;
   UIButton m_cOk = null;

   void OnListButton() {
      int nIndex = this.m_cList.GetSelection();
      if (nIndex != -1) {
         this.m_cEdit.SetText(this.m_cList.GetItem(nIndex).m_sText);
         this.m_cEdit.SetCheck(false);
      } else {
         this.m_cEdit.SetText("");
         this.m_cEdit.SetCheck(false);
      }

      this.UpdateOKButton();
   }

   void OnOK() {
      int nIndex = this.m_cList.GetSelection();
      if (nIndex != -1) {
         SoccerGame.GetCoreLogic();
         CoreLogic.SetPlayer((PlayerSave)this.m_cList.GetItem(nIndex).m_cData);
         SoccerGame.m_cSettings.m_nLastPlayerIndex = nIndex;
         SoccerGame.m_cSettings.Save();
         ((SoccerMainMenuModule)this.GetModule()).ShowUI(0);
      }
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

   void UpdateOKButton() {
      GameObject.LogD("");
      if (this.m_cList.GetItemCount() > 0 && this.m_cList.GetSelection() != -1) {
         this.m_cOk.SetDisabled(false);
      } else {
         this.m_cOk.SetDisabled(true);
      }

      GameObject.LogD("Done\n");
   }

   void OnKeyPressed(int nKey, char c) {
      int nIndex = 0;
      switch (nKey) {
         case 28:
            if (!this.m_cEdit.GetCheck()) {
               this.OnOK();
            }
      }
   }

   MenuChoosePlayer() {
      super.m_sFiles = new String[]{"data\\menu\\scr\\ChoosePlayer640.scr", "data\\menu\\scr\\ChoosePlayer.scr", "data\\menu\\scr\\ChoosePlayer1024.scr"};
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      super.OnUICommand(cSender, nCommand);
      if (nCommand == 1 && cSender.m_sId.equals("ID_BUTTON")) {
         this.OnOK();
      }

      if (nCommand == 0) {
         int nID = -1;
         if (cSender.m_sId.equals("ID_OK")) {
            nID = 200;
         }

         if (cSender.m_sId.equals("ID_DELETE")) {
            nID = 201;
         }

         if (cSender.m_sId.equals("ID_BUTTON")) {
            nID = 202;
         }

         if (this.GetModule() != null) {
            switch (nID) {
               case 200:
                  this.OnOK();
                  break;
               case 201:
                  this.OnDelete();
                  break;
               case 202:
                  this.OnListButton();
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

      if (nCommand == 6 && cSender.m_sId.equals("ID_BUTTON")) {
         this.OnOK();
      }
   }

   public void OnInit() {
      super.OnInit();
      this.m_cList = (UIListBox)this.GetElem("ID_LISTBOX");
      this.m_cEdit = (UIEdit)this.GetElem("ID_EDIT");
      this.m_cEdit.m_sForbiddenChars = "\\/~!@#$%^&*_+|{}[]<>?,'\"`";
      this.m_cOk = (UIButton)this.GetElem("ID_OK");
      if (this.m_cList != null) {
         java.util.Vector vPlayers = GameSerializeSettings.Logic.m_Players;
         if (vPlayers != null) {
            PlayerSave player = null;

            for (int i = 0; i < vPlayers.size(); i++) {
               player = (PlayerSave)vPlayers.elementAt(i);
               if (player != null) {
                  this.m_cList.AddItem(player.m_Name, player);
               }
            }
         }
      }

      this.AddToSlideIn((UIButton)this.GetElem("ID_OK"));
      this.AddToSlideIn((UIButton)this.GetElem("ID_DELETE"), 0.075F);
   }

   void OnDelete() {
      int nIndex = this.m_cList.GetSelection();
      if (nIndex != -1) {
         UIButton btn = this.m_cList.GetItem(nIndex);
         PlayerSave cData = (PlayerSave)btn.m_cData;
         this.m_cList.RemoveItem(nIndex);
         SoccerGame.GetCoreLogic().RemovePlayer(cData);
      }

      this.m_cEdit.SetText("");
      this.UpdateOKButton();
   }

   void OnEditEnter() {
      if (this.m_cEdit.m_sEditText.length() > 0) {
         PlayerSave newPlayer = new PlayerSave();
         newPlayer.SetDefault();
         newPlayer.SetName(this.m_cEdit.m_sEditText);
         int nExisting = this.FindNameInList(newPlayer.m_Name);
         if (nExisting != -1) {
            this.m_cList.EnsureVisible(nExisting);
            this.m_cList.SetSelection(nExisting);
         } else {
            int nNew = this.m_cList.AddItem(newPlayer.m_Name, newPlayer);
            this.m_cList.EnsureVisible(nNew);
            this.m_cList.SetSelection(nNew);
            SoccerGame.GetCoreLogic().AddPlayer(newPlayer);
         }
      } else {
         this.m_cList.SetSelection(-1);
      }

      this.UpdateOKButton();
   }

   public void Show() {
      int nLastPlayerIndex = SoccerGame.m_cSettings.m_nLastPlayerIndex;
      if (nLastPlayerIndex < 0 || nLastPlayerIndex >= this.m_cList.GetItemCount()) {
         nLastPlayerIndex = 0;
      }

      if (this.m_cList.GetItemCount() > 0) {
         this.m_cList.SetSelection(nLastPlayerIndex);
         this.OnListButton();
      } else {
         this.m_cEdit.SetText(Text.Get("&CLDefaultPlayerName&"));
      }

      this.m_cEdit.SetCheck(true);
      super.Show();
      this.UpdateOKButton();
   }

   public void OnCreate() {
      super.OnCreate();
   }
}
