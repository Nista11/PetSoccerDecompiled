public class UIListBox extends UIControlObject {
   UIButton m_btnUp = null;
   UIButton m_btnDown = null;
   UIButton m_btnThumb = null;
   UIButton m_btnMember = null;
   UIControlObject m_ctrlList = null;
   UIControlObject m_ctrlScroll = null;
   java.util.Vector vItems = new java.util.Vector();
   int nFirstVisible = 0;
   int m_nCapacity = 3;
   Vector vElemSize = new Vector();
   Vector vClientSize = new Vector();
   int nItemCount = 0;
   boolean bAutoShowScroll = false;
   Vector vItemsFirstPos = new Vector();
   boolean m_bNoScroll = false;
   boolean m_bResizeOnHideScroll = true;
   boolean m_bCapacityUpdated = false;
   boolean bScrollVisible = true;
   static final int ID_UP = 0;
   static final int ID_DOWN = 1;
   static final int ID_THUMB = 2;
   static final int ID_BUTTON = 3;
   Vector vPrevSize = null;

   void SetSelection(UIButton btnSel) {
      for (int i = 0; i < this.nItemCount; i++) {
         UIButton btn = (UIButton)this.vItems.elementAt(i);
         if (btn == btnSel) {
            if (!btn.GetCheck()) {
               this.SetButtonCheck(btn, true);
            }
         } else if (btn.GetCheck()) {
            this.SetButtonCheck(btn, false);
         }
      }
   }

   void ShowScroll(boolean bShow) {
      if (!this.m_bNoScroll) {
         if (bShow) {
            this.bScrollVisible = true;
            if (this.m_btnUp != null) {
               this.m_btnUp.SetActive(true);
               this.m_btnUp.Show();
            }

            if (this.m_btnDown != null) {
               this.m_btnDown.SetActive(true);
               this.m_btnDown.Show();
            }

            if (this.m_ctrlScroll != null) {
               this.m_ctrlScroll.Hide();
               this.m_ctrlScroll.SetActive(true);
            }

            if (this.m_btnThumb != null) {
               this.m_btnThumb.Hide();
               this.m_btnThumb.SetActive(true);
            }
         } else {
            this.bScrollVisible = false;
            if (this.m_btnUp != null) {
               this.m_btnUp.SetActive(false);
               this.m_btnUp.Hide();
            }

            if (this.m_btnDown != null) {
               this.m_btnDown.SetActive(false);
               this.m_btnDown.Hide();
            }

            if (this.m_ctrlScroll != null) {
               this.m_ctrlScroll.SetActive(false);
               this.m_ctrlScroll.Hide();
            }

            if (this.m_btnThumb != null) {
               this.m_btnThumb.SetActive(false);
               this.m_btnThumb.Hide();
            }
         }

         if (this.m_bResizeOnHideScroll) {
            this.ForceUpdateSize();
         }
      }
   }

   public void OnFrame() {
      if (super.m_bInited) {
         super.OnFrame();
         if (this.m_bCapacityUpdated) {
            this.OnSetCapacity();
         }

         this.m_bCapacityUpdated = false;
      }
   }

   void SetActive(boolean bActive) {
      super.SetActive(bActive);
      if (bActive) {
         this.m_btnMember.SetActive(false);
      }
   }

   void ForceUpdateSize() {
      this.vPrevSize = null;
      this.SetSize(this.GetSize());
   }

   void OnSetCapacity() {
      Vector vNewSize = this.GetSize();
      vNewSize.fY = this.m_nCapacity * this.m_btnMember.GetSize().fY;
      this.UpdateLogicSizeAndPos(vNewSize, this.GetPos());
   }

   public void SetSize(Vector vSize) {
      if (super.m_bInited) {
         if (this.vPrevSize == null || !this.vPrevSize.IsEqual(vSize)) {
            this.vPrevSize = new Vector(vSize);
            super.SetSize(vSize);
            Vector vScrollSize = null;
            if (!this.m_bNoScroll) {
               vScrollSize = this.m_ctrlScroll.GetSize();
               if (vScrollSize.Len() == 0.0F) {
                  this.m_ctrlScroll.OnSizeAndPos();
                  vScrollSize = this.m_ctrlScroll.GetSize();
               }
            } else {
               vScrollSize = new Vector();
            }

            vScrollSize.fY = vSize.fY;
            Vector vListSize = new Vector(vSize);
            if (this.m_bResizeOnHideScroll && !this.bScrollVisible) {
               vListSize.fX -= 0.0F;
            } else {
               vListSize.fX = vListSize.fX - vScrollSize.fX;
            }

            Vector vBtnSize = this.m_btnMember.GetSize();
            if (vBtnSize.Len() == 0.0F) {
               this.m_btnMember.OnSizeAndPos();
               vBtnSize = this.m_btnMember.GetSize();
            }

            vBtnSize.fX = vListSize.fX;
            this.m_ctrlList.SetSize(vListSize);
            this.m_ctrlList.SetRelativePos(new Vector());
            this.m_ctrlList.UpdateLogicSizeAndPos(vListSize, this.m_ctrlList.GetPos());
            if (!this.m_bNoScroll) {
               this.m_ctrlScroll.SetSize(vScrollSize);
               this.m_ctrlScroll.SetRelativePos(new Vector(vListSize.fX, 0.0F, 0.0F));
               this.m_ctrlScroll.UpdateLogicSizeAndPos(vScrollSize, this.m_ctrlScroll.GetPos());
            }

            this.m_btnMember.SetSize(vBtnSize);
            this.m_btnMember.SetRelativePos(new Vector());
            this.m_btnMember.UpdateLogicSizeAndPos(vBtnSize, this.m_btnMember.GetPos());
            if (!this.m_bNoScroll) {
               if (this.m_btnUp.GetSize().Len() == 0.0F) {
                  this.m_btnUp.OnSizeAndPos();
               }

               this.m_btnUp.SetRelativePos(new Vector());
               this.m_btnUp.UpdateLogicSizeAndPos(this.m_btnUp.GetSize(), this.m_btnUp.GetPos());
               this.m_btnUp.OnSizeAndPos();
               if (this.m_btnThumb.GetSize().Len() == 0.0F) {
                  this.m_btnThumb.OnSizeAndPos();
               }

               this.m_btnThumb.SetRelativePos(new Vector(0.0F, this.m_btnUp.GetSize().fY, 0.0F));
               this.m_btnThumb.UpdateLogicSizeAndPos(this.m_btnThumb.GetSize(), this.m_btnThumb.GetPos());
               if (this.m_btnDown.GetSize().Len() == 0.0F) {
                  this.m_btnDown.OnSizeAndPos();
               }

               this.m_btnDown.SetRelativePos(new Vector(0.0F, vScrollSize.fY - this.m_btnDown.GetSize().fY, 0.0F));
               this.m_btnDown.UpdateLogicSizeAndPos(this.m_btnDown.GetSize(), this.m_btnDown.GetPos());
            }

            this.UpdateList();
         }
      }
   }

   void ConfirmEdit() {
      super.ConfirmEdit();
      this.m_ctrlList.ConfirmEdit();
      this.m_btnMember.ConfirmEdit();
      if (!this.m_bNoScroll) {
         this.m_ctrlScroll.ConfirmEdit();
         this.m_btnUp.ConfirmEdit();
         this.m_btnThumb.ConfirmEdit();
         this.m_btnDown.ConfirmEdit();
      }
   }

   boolean Load(ParseKeyword key) {
      for (ParseKeyword paramKey = key.GetChild(); paramKey != null; paramKey = paramKey.GetNext()) {
         if (paramKey.Equals("ListBoxCapacity")) {
            this.m_nCapacity = paramKey.GetIParam(0);
         }
      }

      super.Load(key);
      this.m_btnUp = (UIButton)this.GetElem("ID_UP");
      this.m_btnDown = (UIButton)this.GetElem("ID_DOWN");
      this.m_btnThumb = (UIButton)this.GetElem("ID_THUMB");
      this.m_btnMember = (UIButton)this.GetElem("ID_BUTTON");
      this.m_btnMember.SetVisible(false);
      this.m_btnMember.SetActive(false);
      this.m_btnMember.m_bProcessNotify = false;
      this.m_ctrlList = (UIControlObject)this.GetElem("ID_LIST");
      this.m_ctrlScroll = (UIControlObject)this.GetElem("ID_SCROLL");
      this.m_bNoScroll = this.m_ctrlScroll == null;
      this.SetCapacity(this.m_nCapacity);
      return true;
   }

   void OnRBUp(float fMouseX, float fMouseY) {
   }

   void ChangeScrollBarPos() {
      if (!this.m_bNoScroll) {
         Vector vScrollSize = this.m_ctrlScroll.GetSize();
         Vector vUpSize = this.m_btnUp.GetSize();
         Vector vThumbSize = this.m_btnThumb.GetSize();
         Vector vDownSize = this.m_btnDown.GetSize();
         Vector vThumbPos = new Vector();
         float fThumbMinPos = vUpSize.fY;
         float fThumbMaxPos = vScrollSize.fY - vDownSize.fY - vThumbSize.fY;
         vThumbPos.fX = vScrollSize.fX / 2.0F - vThumbSize.fX / 2.0F;
         if (this.nItemCount - this.m_nCapacity > 0) {
            vThumbPos.fY = fThumbMinPos + this.nFirstVisible * (fThumbMaxPos - fThumbMinPos) / (this.nItemCount - this.m_nCapacity);
         } else {
            vThumbPos.fY = fThumbMinPos;
         }

         this.m_btnThumb.SetRelativePos(vThumbPos);
         this.m_btnThumb.UpdateLogicSizeAndPos(this.m_btnThumb.GetSize(), this.m_btnThumb.GetPos());
         this.m_btnThumb.OnSizeAndPos();
      }
   }

   public void SetPos(Vector v) {
      this.vPrevSize = null;
      super.SetPos(v);
   }

   void UpdateList() {
      for (int i = 0; i < this.nFirstVisible; i++) {
         UIWindow wndTmp = (UIWindow)this.vItems.elementAt(i);
         wndTmp.Hide();
         wndTmp.SetActive(false);
      }

      for (int var5 = this.nFirstVisible + this.m_nCapacity; var5 < this.nItemCount; var5++) {
         UIWindow var7 = (UIWindow)this.vItems.elementAt(var5);
         var7.Hide();
         var7.SetActive(false);
      }

      if (this.bAutoShowScroll) {
         if (this.nItemCount <= this.m_nCapacity) {
            this.ShowScroll(false);
         } else {
            this.ShowScroll(true);
         }
      }

      this.ChangeScrollBarPos();
      Vector pos = new Vector(this.vItemsFirstPos);
      if (this.nItemCount != 0) {
         int var6 = this.nFirstVisible;

         for (int j = 0; var6 < this.nFirstVisible + this.m_nCapacity && var6 != this.nItemCount; j++) {
            UIWindow var8 = (UIWindow)this.vItems.elementAt(var6);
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

            var6++;
         }
      }
   }

   UIButton GetSelected() {
      boolean bCheck = false;

      for (int i = 0; i < this.nItemCount; i++) {
         bCheck = ((UIButton)this.vItems.elementAt(i)).m_bChecked;
         if (bCheck) {
            return (UIButton)this.vItems.elementAt(i);
         }
      }

      return null;
   }

   void OnScrollUp() {
      if (this.nFirstVisible > 0) {
         this.nFirstVisible += -1;
         this.UpdateList();
      }
   }

   void Clear() {
      while (this.nItemCount > 0) {
         this.RemoveItem(0);
      }
   }

   int InsertItem(UIButton btnItem, int nIndex) {
      if (btnItem != null && nIndex >= 0) {
         this.vItems.insertElementAt(btnItem, nIndex);
         this.AddChild(btnItem);
         btnItem.Show();
         this.nItemCount = this.vItems.size();
         this.UpdateList();
         return this.vItems.indexOf(btnItem);
      } else {
         return -1;
      }
   }

   void RemoveItem(int nIndex) {
      if (nIndex >= 0 && nIndex < this.nItemCount) {
         UIWindow wnd = (UIWindow)this.vItems.elementAt(nIndex);
         wnd.Hide();
         this.RemoveChild(wnd);
         wnd.Remove();
         this.vItems.removeElementAt(nIndex);
         this.nItemCount = this.vItems.size();
         int nLastFirstVisible = this.nItemCount - this.m_nCapacity;
         if ((nIndex == this.nFirstVisible || this.nFirstVisible > nLastFirstVisible) && this.nFirstVisible > 0) {
            this.nFirstVisible += -1;
         }

         this.UpdateList();
      }
   }

   void OnScrollDown() {
      int nLastFirstVisible = this.nItemCount - this.m_nCapacity;
      if (this.nFirstVisible < nLastFirstVisible) {
         this.nFirstVisible++;
         this.UpdateList();
      }
   }

   void EnsureVisible(int nPos) {
      if (nPos >= 0 && nPos < this.nItemCount) {
         int nLastFirstVisible = this.nItemCount - this.m_nCapacity;
         if (nPos < this.nFirstVisible) {
            this.nFirstVisible = nPos;
            this.UpdateList();
         }

         if (nPos >= this.nFirstVisible + this.m_nCapacity) {
            if (nPos > nLastFirstVisible) {
               this.nFirstVisible = nLastFirstVisible;
            } else {
               this.nFirstVisible = nPos;
            }

            this.UpdateList();
         }
      }
   }

   void OnThumb() {
   }

   int GetSelection() {
      boolean bCheck = false;

      for (int i = 0; i < this.nItemCount; i++) {
         bCheck = ((UIButton)this.vItems.elementAt(i)).m_bChecked;
         if (bCheck) {
            return i;
         }
      }

      return -1;
   }

   void OnListButton(UIButton button) {
      this.SetSelection(this.GetIndexOf(button));
   }

   int GetIndexOf(UIButton cButton) {
      return this.vItems.indexOf(cButton);
   }

   int GetItemCount() {
      return this.nItemCount;
   }

   public void Reload() {
      this.m_bCapacityUpdated = true;
      super.Reload();
      this.SetFocus(false);
   }

   int FindItem(UIButton btnToFind) {
      return this.vItems.indexOf(btnToFind);
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      if (nCommand == 1 && cSender.m_sId.equals("ID_BUTTON")) {
         this.SetSelection(this.GetIndexOf((UIButton)cSender));
      }

      if (nCommand == 0) {
         int nID = -1;
         if (cSender.m_sId.equals("ID_UP")) {
            nID = 0;
         }

         if (cSender.m_sId.equals("ID_DOWN")) {
            nID = 1;
         }

         if (cSender.m_sId.equals("ID_THUMB")) {
            nID = 2;
         }

         if (cSender.m_sId.equals("ID_BUTTON")) {
            nID = 3;
            this.OnListButton((UIButton)cSender);
         }

         switch (nID) {
            case 0:
               this.OnScrollUp();
               break;
            case 1:
               this.OnScrollDown();
               break;
            case 2:
               this.OnThumb();
            case 3:
         }
      }

      super.OnUICommand(cSender, nCommand);
   }

   void SetAutoShowScroll(boolean bAuto) {
      this.bAutoShowScroll = bAuto;
   }

   void SetCapacity(int nNewCapacity) {
      this.m_nCapacity = nNewCapacity;
      this.m_bCapacityUpdated = true;
   }

   void SetButtonCheck(UIButton cBtn, boolean bCheck) {
      boolean bActive = cBtn.m_bActive;
      cBtn.SetActive(true);
      cBtn.SetCheck(bCheck);
      cBtn.Reload();
      cBtn.SetActive(bActive);
   }

   int AddItem(UIButton btnItem) {
      if (btnItem == null) {
         return -1;
      }

      this.vItems.addElement(btnItem);
      this.m_ctrlList.AddElement(btnItem);
      this.Reload();
      this.nItemCount = this.vItems.size();
      this.UpdateList();
      return this.vItems.indexOf(btnItem);
   }

   int AddItem(String sText, Object data) {
      UIMenuButton btnNew = this.CreateButton();
      btnNew.m_sId = "ID_BUTTON";
      this.m_btnMember.Copy(btnNew, this.m_btnMember);
      btnNew.m_cSupervisor = this.m_btnMember.m_cSupervisor;
      btnNew.m_bProcessNotify = true;
      btnNew.SetActive(true);
      btnNew.SetText(sText);
      btnNew.m_cData = data;
      btnNew.m_bVisible = true;
      return this.AddItem(btnNew);
   }

   UIButton GetItem(int nIndex) {
      return nIndex >= 0 && nIndex < this.vItems.size() ? (UIButton)this.vItems.elementAt(nIndex) : null;
   }

   void OnRBDown(float fMouseX, float fMouseY) {
   }

   UIMenuButton CreateButton() {
      return (UIMenuButton)this.CreateObject("UIMenuButton");
   }

   public void SuperSetSize(Vector vSize) {
      super.SetSize(vSize);
   }

   void SetSelection(int nIndex) {
      for (int i = 0; i < this.nItemCount; i++) {
         this.SetButtonCheck((UIButton)this.vItems.elementAt(i), false);
      }

      if (nIndex > -1 && nIndex < this.nItemCount) {
         this.SetButtonCheck((UIButton)this.vItems.elementAt(nIndex), true);
      }
   }
}
