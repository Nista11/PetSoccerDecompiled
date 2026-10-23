public class ButtonScrollBar extends Button {
   Cursor m_Cursor = null;

   void SetCursor(Cursor cursor) {
      this.m_Cursor = cursor;
   }

   public class LMBDown extends Button.LMBDown {
      Vector m_vRelativePos;
      float m_fCursorX;
      float m_fYMin;
      float m_fYMax;

      public LMBDown() {
         super();
         
         this.m_vRelativePos = null;
      }

      void OnLBUp(float fMouseX, float fMouseY) {
         if (CanProcessMouseBtns()) {
            SetCheck(false);
            ButtonPushed(ButtonScrollBar.this);
            SetHighlight(true, false);
            ListBox listbox = (ListBox)wndParent;
            listbox.ChangeScrollBarPos();
            SetState("Idle");
         }
      }

      void OnMouseLeave(float fMouseX, float fMouseY) {
         float fNewMouseY;
         if (fMouseY > this.m_fYMax) {
            fNewMouseY = this.m_fYMax;
         } else if (fMouseY < this.m_fYMin) {
            fNewMouseY = this.m_fYMin;
         } else {
            fNewMouseY = fMouseY;
         }

         m_Cursor.SetPos(new Vector(this.m_fCursorX, fNewMouseY, 0.0F));
         this.UpdateListView((fNewMouseY - this.m_fYMin) / (this.m_fYMax - this.m_fYMin));
         SetPos(new Vector(this.m_fCursorX - this.m_vRelativePos.fX, fNewMouseY - this.m_vRelativePos.fY, 0.0F));
      }

      void UpdateListView(float fScrollbarPos) {
         ListBox listbox = (ListBox)wndParent;
         listbox.nFirstVisible = Math.round(fScrollbarPos * (listbox.nItemCount - listbox.nCapacity));
         listbox.UpdateList();
      }

      public void OnEnter() {
         this.m_vRelativePos = m_Cursor.GetPointerPos();
         this.m_vRelativePos.Sub(GetPos());
         this.m_fCursorX = m_Cursor.GetPointerPos().fX;
         float fParentYPos = wndParent.GetPos().fY;
         float fParentHeight = wndParent.GetSize().fY;
         this.m_fYMin = fParentYPos + ((ListBox)wndParent).btnUpArrow.GetSize().fY + this.m_vRelativePos.fY;
         this.m_fYMax = fParentYPos
            + fParentHeight
            - ((ListBox)wndParent).btnDnArrow.GetSize().fY
            - GetSize().fY
            + this.m_vRelativePos.fY;
      }

      void OnMouseEnter(float fMouseX, float fMouseY) {
         SetHighlight(true, true);
         SetState("Idle");
      }

      void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
         this.OnMouseLeave(fMouseX, fMouseY);
      }
   }
}
