public class ListBox extends Button {
   int nBkgTex = 0;
   java.util.Vector vItems = new java.util.Vector();
   int nFirstVisible = 0;
   int nCapacity = 0;
   Vector vElemSize = new Vector();
   Vector vClientSize = new Vector();
   Button btnUpArrow = null;
   Button btnDnArrow = null;
   Button btnScrollBar = null;
   int nItemCount = 0;
   boolean bAutoShowScroll = false;
   Vector vItemsFirstPos = new Vector();
   boolean bScrollVisible = false;

   void OnScrollDown() {
      int nLastFirstVisible = this.nItemCount - this.nCapacity;
      if (this.nFirstVisible < nLastFirstVisible) {
         this.nFirstVisible++;
         this.UpdateList();
      }
   }

   void EnsureVisible(int nPos) {
      if (nPos >= 0 && nPos < this.nItemCount) {
         int nLastFirstVisible = this.nItemCount - this.nCapacity;
         if (nPos < this.nFirstVisible) {
            this.nFirstVisible = nPos;
            this.UpdateList();
         }

         if (nPos >= this.nFirstVisible + this.nCapacity) {
            if (nPos > nLastFirstVisible) {
               this.nFirstVisible = nLastFirstVisible;
            } else {
               this.nFirstVisible = nPos;
            }

            this.UpdateList();
         }
      }
   }

   void ShowScroll(boolean bShow) {
      if (bShow) {
         this.bScrollVisible = true;
         if (this.btnUpArrow != null) {
            this.btnUpArrow.ProcessMouse(true);
            this.btnUpArrow.Show();
         }

         if (this.btnDnArrow != null) {
            this.btnDnArrow.ProcessMouse(true);
            this.btnDnArrow.Show();
         }

         if (this.btnScrollBar != null) {
            this.btnScrollBar.Show();
            this.btnScrollBar.ProcessMouse(true);
         }
      } else {
         this.bScrollVisible = false;
         if (this.btnUpArrow != null) {
            this.btnUpArrow.ProcessMouse(false);
            this.btnUpArrow.Hide();
         }

         if (this.btnDnArrow != null) {
            this.btnDnArrow.ProcessMouse(false);
            this.btnDnArrow.Hide();
         }

         if (this.btnScrollBar != null) {
            this.btnScrollBar.Hide();
            this.btnScrollBar.ProcessMouse(false);
         }
      }
   }

   int GetSelection() {
      boolean bCheck = false;

      for (int i = 0; i < this.nItemCount; i++) {
         bCheck = ((Button)this.vItems.elementAt(i)).GetCheck();
         if (bCheck) {
            return i;
         }
      }

      return -1;
   }

   void OnButton(Button btnSender) {
      if (btnSender.nBtnType == 8) {
         int nIndex = this.FindItem(btnSender);
         this.SetSelection(nIndex);
         if (super.wndParent != null) {
            super.wndParent.CallOnButton(btnSender);
            return;
         }
      }

      switch (btnSender.nID) {
         case 1:
            this.OnScrollUp();
            break;
         case 2:
            this.OnScrollDown();
      }
   }

   public void SetSize(Vector v) {
      super.SetSize(v);
      Vector arrowSize = this.btnUpArrow.GetSize();
      Vector pos = this.GetPos();
      Vector size = this.GetSize();
      this.btnUpArrow.SetRelativePos(new Vector(size.fX - arrowSize.fX, 0.0F, 0.0F));
      this.btnDnArrow.SetRelativePos(new Vector(size.fX - arrowSize.fX, size.fY - arrowSize.fY, 0.0F));
      if (this.btnScrollBar != null) {
         this.btnScrollBar.SetRelativePos(new Vector(size.fX - arrowSize.fX, arrowSize.fY, 0.0F));
      }

      this.vClientSize.fX = v.fX - arrowSize.fX;
      this.vClientSize.fY = v.fY;
      this.SetCapacity(this.nCapacity);
   }

   void _SetSize(Vector v) {
      super.SetSize(v);
   }

   int GetItemCount() {
      return this.nItemCount;
   }

   int FindItem(Button btnToFind) {
      return this.vItems.indexOf(btnToFind);
   }

   void OnRBUp(float fMouseX, float fMouseY) {
   }

   void ChangeScrollBarPos() {
      if (this.btnScrollBar != null) {
         if (this.nCapacity < this.nItemCount) {
            Vector size = this.GetSize();
            Vector arrowSize = this.btnUpArrow.GetSize();
            Vector vScrollSize = this.btnScrollBar.GetSize();
            this.btnScrollBar
               .SetRelativePos(
                  new Vector(
                     size.fX - arrowSize.fX,
                     arrowSize.fY + this.nFirstVisible * ((size.fY - (2.0F * arrowSize.fY + vScrollSize.fY)) / (this.nItemCount - this.nCapacity)),
                     0.0F
                  )
               );
            if (this.bScrollVisible) {
               this.btnScrollBar.Show();
            }
         } else {
            this.btnScrollBar.Hide();
         }
      }
   }

   void SetAutoShowScroll(boolean bAuto) {
      this.bAutoShowScroll = bAuto;
   }

   void UpdateList() {
      for (int i = 0; i < this.nFirstVisible; i++) {
         Window wndTmp = (Window)this.vItems.elementAt(i);
         wndTmp.Hide();
         wndTmp.ProcessMouse(false);
      }

      for (int var5 = this.nFirstVisible + this.nCapacity; var5 < this.nItemCount; var5++) {
         Window var7 = (Window)this.vItems.elementAt(var5);
         var7.Hide();
         var7.ProcessMouse(false);
      }

      if (this.bAutoShowScroll) {
         if (this.nItemCount <= this.nCapacity) {
            this.ShowScroll(false);
         } else {
            this.ShowScroll(true);
         }
      }

      this.ChangeScrollBarPos();
      Vector pos = new Vector(this.vItemsFirstPos);
      if (this.nItemCount != 0) {
         int var6 = this.nFirstVisible;

         for (int j = 0; var6 < this.nFirstVisible + this.nCapacity && var6 != this.nItemCount; j++) {
            Window var8 = (Window)this.vItems.elementAt(var6);
            var8.SetRelativePos(pos);
            pos.fY = pos.fY + this.vElemSize.fY;
            if (this.IsVisible()) {
               var8.Show();
            } else {
               var8.Hide();
            }

            var8.ProcessMouse(true);
            var8.MoveTop();
            var6++;
         }
      }
   }

   void SetCapacity(int nNewCapacity) {
      this.nCapacity = nNewCapacity;
      this.vElemSize.fY = this.vClientSize.fY / nNewCapacity;
      this.vElemSize.fX = this.vClientSize.fX;

      for (int i = 0; i < this.nItemCount; i++) {
         ((Window)this.vItems.elementAt(i)).SetSize(this.vElemSize);
      }
   }

   int AddItem(Button btnItem) {
      if (btnItem == null) {
         return -1;
      }

      this.vItems.addElement(btnItem);
      this.AddChildWnd(btnItem, super.wndRoot);
      this.AddChild(btnItem);
      btnItem.SetSize(this.vElemSize);
      this.nItemCount = this.vItems.size();
      this.UpdateList();
      return this.vItems.indexOf(btnItem);
   }

   void OnScrollUp() {
      if (this.nFirstVisible > 0) {
         this.nFirstVisible += -1;
         this.UpdateList();
      }
   }

   Button GetItem(int nIndex) {
      return nIndex >= 0 && nIndex < this.vItems.size() ? (Button)this.vItems.elementAt(nIndex) : null;
   }

   void CreateScrollBar() {
      this.btnUpArrow = (Button)this.CreateObject("Button");
      this.btnUpArrow.Init(EUI.ScrollUpArrow, super.module);
      this.AddChild(this.btnUpArrow);
      this.AddChildWnd(this.btnUpArrow, super.wndRoot);
      this.btnDnArrow = (Button)this.CreateObject("Button");
      this.btnDnArrow.Init(EUI.ScrollDnArrow, super.module);
      this.AddChild(this.btnDnArrow);
      this.AddChildWnd(this.btnDnArrow, super.wndRoot);
      this.btnScrollBar = (Button)this.CreateObject("Button");
      this.btnScrollBar
         .Init(
            new UIElement(
               0,
               0,
               new Vector(0.0F, 0.0F, 0.0F),
               new Vector(32.0F, 32.0F, 0.0F),
               "Data/Menu/checkbox.png",
               "Data/Menu/checkbox.png",
               "Data/Menu/checkbox.png",
               "Data/Menu/checkbox.png",
               64,
               ""
            ),
            super.module
         );
      this.AddChild(this.btnScrollBar);
      this.AddChildWnd(this.btnScrollBar, super.wndRoot);
   }

   void Clear() {
      while (this.nItemCount > 0) {
         this.RemoveItem(0);
      }
   }

   void OnRBDown(float fMouseX, float fMouseY) {
   }

   void Init(UIElement data, Module module) {
      this.vItemsFirstPos = new Vector(0.0F, 3.0F, 0.0F);
      this.SetModule(module);
      super.nID = data.nID;
      super.nBtnType = data.nFlags & 0xFF;
      if ((data.nFlags & 0xFF00) != 0) {
         super.nBtnState = data.nFlags & 0xFF00;
      }

      if (data.sUncheckedTex.length() > 0) {
         super.nUncheckedTex = this.AddTexture(data.sUncheckedTex, true, true);
         this.SetTexture(super.nUncheckedTex, data.rUncheckedTex);
      }

      this.ProcessMouse(true);
      this.SetRelativePos(data.vPos);
      this.CreateScrollBar();
      this.SetSize(data.vSize);
      this.UpdateList();
      this.Show();
   }

   int InsertItem(Button btnItem, int nIndex) {
      if (btnItem != null && nIndex >= 0) {
         this.vItems.insertElementAt(btnItem, nIndex);
         this.AddChildWnd(btnItem, super.wndRoot);
         this.AddChild(btnItem);
         btnItem.SetSize(this.vElemSize);
         this.nItemCount = this.vItems.size();
         this.UpdateList();
         return this.vItems.indexOf(btnItem);
      } else {
         return -1;
      }
   }

   void RemoveItem(int nIndex) {
      if (nIndex >= 0 && nIndex < this.nItemCount) {
         Window wnd = (Window)this.vItems.elementAt(nIndex);
         wnd.Hide();
         this.RemoveChildWnd(wnd);
         wnd.Destroy();
         this.vItems.removeElementAt(nIndex);
         int nLastFirstVisible = this.nItemCount - this.nCapacity;
         if ((nIndex == this.nFirstVisible || this.nFirstVisible > nLastFirstVisible) && this.nFirstVisible > 0) {
            this.nFirstVisible += -1;
         }

         this.nItemCount = this.vItems.size();
         this.UpdateList();
      }
   }

   void SetSelection(int nIndex) {
      String sClassName = "";

      for (int i = 0; i < this.nItemCount; i++) {
         ((Button)this.vItems.elementAt(i)).SetCheck(false);
      }

      if (nIndex > -1 && nIndex < this.nItemCount) {
         ((Button)this.vItems.elementAt(nIndex)).SetCheck(true);
      }
   }
}
