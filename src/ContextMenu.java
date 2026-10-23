public class ContextMenu extends Window {
   int nElemWidth = -1;

   void OnButton(Button btnSender) {
      super.wndParent.CallOnButton(btnSender);
   }

   public void SetWidth(int nNewWidth) {
      if (nNewWidth > 0) {
         this.nElemWidth = nNewWidth;
         int nItemCount = super.vChildWindows.size();
         if (nItemCount > 0) {
            Vector vElemSize = ((Button)super.vChildWindows.elementAt(0)).GetSize();
            vElemSize.fX = this.nElemWidth;

            for (int i = 0; i < super.vChildWindows.size(); i++) {
               ((Button)super.vChildWindows.elementAt(i)).SetSize(vElemSize);
            }
         }
      }
   }

   int AddItem(Button btnItem) {
      this.AddChild(btnItem);
      Vector vBtnSize = btnItem.GetSize();
      if (this.nElemWidth != -1) {
         vBtnSize.fX = this.nElemWidth;
         btnItem.SetSize(vBtnSize);
      }

      Vector curSize = this.GetSize();
      Vector pos = this.GetPos();
      if (curSize.fX == 0.0) {
         curSize.fX = vBtnSize.fX;
      }

      btnItem.SetRelativePos(new Vector(0.0F, curSize.fY, 0.0F));
      this.SetSize(new Vector(curSize.fX, curSize.fY + vBtnSize.fY + 1.0F, 0.0F));
      pos = btnItem.GetPos();
      btnItem.DisplayText(btnItem.sText);
      btnItem.SetTextPosFlags(ESpriteText.VERT_MIDDLE | ESpriteText.HORIZ_MIDDLE);
      this.AddChildWnd(btnItem, super.wndRoot);
      return 1;
   }
}
