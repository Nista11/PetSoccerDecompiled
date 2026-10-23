public class UIListBoxChooseColor extends UIListBox {
   java.util.Vector m_vVisibleItems = new java.util.Vector();
   boolean m_bFakeCommand = false;

   void SetSelection(int nIndex) {
      super.nFirstVisible = nIndex - 1;
      if (super.nFirstVisible < 0) {
         super.nFirstVisible = this.GetItemCount() - 1;
      }

      for (int i = 0; i < super.nItemCount; i++) {
         this.SetButtonCheck((UIButton)super.vItems.elementAt(i), false);
      }

      if (nIndex > -1 && nIndex < super.nItemCount) {
         this.SetButtonCheck((UIButton)super.vItems.elementAt(nIndex), true);
      }

      this.CallMethodIn("UpdateList", 0.0F);
      this.m_bFakeCommand = true;
      this.OnUICommand(this.GetItem(nIndex), 0);
      this.m_bFakeCommand = false;
   }

   void OnListButton(UIButton btnSender) {
      if (!this.m_bFakeCommand) {
         this.SetSelection(this.GetIndexOf(btnSender));
      }
   }

   void UpdateList() {
      if (super.nItemCount != 0) {
         this.m_vVisibleItems.removeAllElements();

         for (int i = 0; i < super.vItems.size(); i++) {
            UIWindow wndTmp = (UIWindow)super.vItems.elementAt(i);
            wndTmp.Hide();
            wndTmp.SetActive(false);
         }

         for (int var5 = super.nFirstVisible; var5 < super.nFirstVisible + 3; var5++) {
            int j = var5;
            if (j >= super.vItems.size()) {
               j %= super.vItems.size();
            }

            UIWindow var7 = (UIWindow)super.vItems.elementAt(j);
            this.m_vVisibleItems.addElement(var7);
         }

         Vector pos = new Vector();

         for (int var6 = 0; var6 < 3 && var6 != super.nItemCount; var6++) {
            UIWindow var8 = (UIWindow)this.m_vVisibleItems.elementAt(var6);
            var8.SetRelativePos(pos);
            var8.UpdateLogicSizeAndPos(var8.GetSize(), var8.GetPos());
            var8.OnSizeAndPos();
            pos.fY = pos.fY + var8.GetSize().fY;
            if (this.IsVisible()) {
               var8.Show();
               var8.SetActive(true);
            } else {
               var8.Hide();
               var8.SetActive(false);
            }
         }
      }
   }

   public void OnInit() {
      super.OnInit();
      super.m_btnThumb.Hide();
   }

   void OnScrollUp() {
      super.nFirstVisible += -1;
      if (super.nFirstVisible < 0) {
         super.nFirstVisible = this.GetItemCount() - 1;
      }

      this.UpdateList();
      if (super.nFirstVisible == this.GetItemCount() - 1) {
         this.SetSelection(0);
      } else {
         this.SetSelection(super.nFirstVisible + 1);
      }
   }

   UIMenuButton CreateButton() {
      return (UIMenuButton)this.CreateObject("UIButtonChooseColor");
   }

   void OnScrollDown() {
      super.nFirstVisible++;
      if (super.nFirstVisible >= this.GetItemCount()) {
         super.nFirstVisible = 0;
      }

      this.UpdateList();
      if (super.nFirstVisible == this.GetItemCount() - 1) {
         this.SetSelection(0);
      } else {
         this.SetSelection(super.nFirstVisible + 1);
      }
   }
}
