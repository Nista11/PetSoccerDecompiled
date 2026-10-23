public class UIComboBox extends UIControlObject {
   UIListBox m_cList = null;
   UIButton m_cTrigger = null;
   UIStatic m_cText = null;
   boolean m_bExpanded = false;
   Vector vPrevSize = null;
   int m_nSelected = -1;
   static final int ID_TRIGGER = 17;
   static final int ID_LIST_BUTTON = 18;

   public void SetSize(Vector vSize) {
      if (super.m_bInited) {
         if (this.vPrevSize == null || !this.vPrevSize.IsEqual(vSize)) {
            this.vPrevSize = new Vector(vSize);
            super.SetSize(vSize);
            if (!this.m_bExpanded) {
               Vector vTriggerSize = this.m_cTrigger.GetSize();
               if (vTriggerSize.Len() == 0.0F) {
                  this.m_cTrigger.OnSizeAndPos();
                  vTriggerSize = this.m_cTrigger.GetSize();
               }

               Vector vTriggerPos = new Vector(vSize.fX - vTriggerSize.fX, (vSize.fY - vTriggerSize.fY) / 2.0F, 0.0F);
               this.m_cTrigger.SetRelativePos(vTriggerPos);
               this.m_cTrigger.UpdateLogicSizeAndPos(this.m_cTrigger.GetSize(), this.m_cTrigger.GetPos());
               this.m_cText.SetSize(vSize);
               this.m_cText.SetRelativePos(new Vector());
               this.m_cText.UpdateLogicSizeAndPos(vSize, this.m_cText.GetPos());
            }
         }
      }
   }

   void Collapse() {
      if (this.m_bExpanded) {
         this.m_nSelected = this.m_cList.GetSelection();
         this.m_bExpanded = false;
         this.m_cList.Hide();
         this.ClearCaptureMouse();
         this.SetSize(this.m_cText.GetSize());
         this.UpdateLogicSizeAndPos(this.GetSize(), this.GetPos());
         this.m_cList.SetActive(false);
         this.m_cTrigger.SetActive(true);
      }
   }

   void OnSelection(UIButton btnSelected) {
      this.CallMethodIn("Collapse", 0.0F);
      this.m_cText.m_cData = btnSelected;
      this.m_cText.SetText(btnSelected.m_sText);
   }

   int GetSelection() {
      return this.m_cList.GetIndexOf(this.GetSelected());
   }

   void OnLBDownOut(float fX, float fY) {
      if (this.m_bExpanded) {
         this.Collapse();
      }
   }

   void Expand() {
      if (!this.m_bExpanded) {
         this.m_cList.SetActive(true);
         this.m_bExpanded = true;
         Vector vSize = this.GetSize();
         if (vSize.Len() == 0.0F) {
            this.OnSizeAndPos();
            vSize = this.GetSize();
         }

         Vector vListSize = this.m_cList.GetSize();
         if (vListSize.Len() == 0.0F) {
            this.m_cList.OnSizeAndPos();
            vListSize = this.m_cList.GetSize();
         }

         Vector vListPos = new Vector(vSize.fX - vListSize.fX, 0.0F, 0.0F);
         this.m_cList.SetRelativePos(vListPos);
         this.m_cList.UpdateLogicSizeAndPos(vListSize, this.m_cList.GetPos());
         this.m_cList.OnSizeAndPos();
         vListPos = this.m_cList.GetPos();
         vListPos.Sub(this.GetPos());
         Vector vNewSize = new Vector(this.GetSize().fX, vListSize.fY, 0.0F);
         this.m_cList.Show();
         this.SetSize(vNewSize);
         this.m_cList.UpdateList();
         this.m_cTrigger.SetFocus(false);
         this.m_cTrigger.SetActive(false);
         this.CaptureMouse();
         this.m_cList.MoveTopWithChildren();
      }
   }

   int GetItemCount() {
      return this.m_cList.GetItemCount();
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      if (nCommand == 0) {
         int nID = -1;
         if (cSender.m_sId.equals("ID_COMBO_TRIGGER")) {
            nID = 17;
         }

         if (cSender.m_sId.equals("ID_BUTTON")) {
            nID = 18;
         }

         switch (nID) {
            case 17:
               this.OnTrigger();
               break;
            case 18:
               this.m_cList.SetSelection((UIButton)cSender);
               this.OnSelection((UIButton)cSender);
         }
      }

      super.OnUICommand(cSender, nCommand);
   }

   void SetSelected(UIButton btnSel) {
      if (btnSel != null) {
         this.m_cList.SetSelection(btnSel);
         this.m_cText.m_cData = btnSel;
         this.m_cText.SetText(btnSel.m_sText);
      }
   }

   public void OnInit() {
      super.OnInit();
      this.m_cList = (UIListBox)this.GetElem("ID_COMBO_LIST");
      this.m_cList.Reload();
      this.m_cList.ShowScroll(false);
      this.m_cList.SetCapacity(1);
      this.m_cList.Hide();
      this.m_cList.SetActive(false);
      this.m_cTrigger = (UIButton)this.GetElem("ID_COMBO_TRIGGER");
      this.m_cText = (UIStatic)this.GetElem("ID_COMBO_TEXT");
      this.ProcessKb(true);
   }

   UIButton GetSelected() {
      return (UIButton)this.m_cText.m_cData;
   }

   int AddItem(String sText, Object data) {
      if (this.m_cList.m_nCapacity <= this.m_cList.GetItemCount()) {
         this.m_cList.SetCapacity(this.m_cList.GetItemCount() + 1);
         this.m_cList.OnSetCapacity();
      }

      return this.m_cList.AddItem(sText, data);
   }

   void OnLBDown(float fX, float fY) {
      if (!this.m_cList.HitTest(new Vector(fX, fY, 0.0F))) {
         this.CallMethodIn("Collapse", 0.0F);
      }
   }

   void OnTrigger() {
      this.CallMethodIn("Expand", 0.0F);
   }

   int InsertItem(int nIndex, String sText, Object data) {
      return -1;
   }

   void SetSelection(int nIndex) {
      this.SetSelected(this.m_cList.GetItem(nIndex));
   }
}
