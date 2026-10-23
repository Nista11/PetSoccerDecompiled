public class ComboBoxList extends ListBox {
   ComboBox Owner;

   void ShowScroll(boolean bShow) {
      super.ShowScroll(bShow);
      Vector v = this.GetSize();
      Vector arrowSize = super.btnUpArrow.GetSize();
      if (super.bScrollVisible) {
         super.vClientSize.fX = v.fX - arrowSize.fX;
         super.vClientSize.fY = v.fY;
      } else {
         super.vClientSize.fX = v.fX;
         super.vClientSize.fY = v.fY;
      }

      this.SetCapacity(super.nCapacity);
   }

   public void SetSize(Vector v) {
      super._SetSize(v);
      Vector arrowSize = super.btnUpArrow.GetSize();
      Vector pos = this.GetPos();
      Vector size = this.GetSize();
      super.btnUpArrow.SetRelativePos(new Vector(size.fX - arrowSize.fX, 0.0F, 0.0F));
      super.btnDnArrow.SetRelativePos(new Vector(size.fX - arrowSize.fX, size.fY - arrowSize.fY, 0.0F));
      if (super.btnScrollBar != null) {
         super.btnScrollBar.SetRelativePos(new Vector(size.fX - arrowSize.fX, arrowSize.fY, 0.0F));
      }

      if (super.bScrollVisible) {
         super.vClientSize.fX = v.fX - arrowSize.fX;
         super.vClientSize.fY = v.fY;
      } else {
         super.vClientSize.fX = v.fX;
         super.vClientSize.fY = v.fY;
      }

      this.SetCapacity(super.nCapacity);
   }

   void OnLBDownOut(float fMouseX, float fMouseY) {
      if (this.Owner != null) {
         this.Owner.ExitList();
      }
   }

   void OnRBDownOut(float fMouseX, float fMouseY) {
      if (this.Owner != null) {
         this.Owner.ExitList();
      }
   }

   void CreateScrollBar() {
      super.btnUpArrow = (Button)this.CreateObject("Button");
      this.AddChild(super.btnUpArrow);
      this.AddChildWnd(super.btnUpArrow, super.wndRoot);
      super.btnUpArrow
         .Init(
            new UIElement(
               1,
               0,
               new Vector(0.0F, 0.0F, 0.0F),
               new Vector(32.0F, 16.0F, 0.0F),
               "Data/Menu/ramka_roz_gora.png",
               "Data/Menu/ramka2_roz_gora.png",
               "Data/Menu/ramka_roz_gora.png",
               "Data/Menu/ramka2_roz_gora.png",
               64,
               ""
            ),
            super.module
         );
      super.btnDnArrow = (Button)this.CreateObject("Button");
      this.AddChild(super.btnDnArrow);
      this.AddChildWnd(super.btnDnArrow, super.wndRoot);
      super.btnDnArrow
         .Init(
            new UIElement(
               2,
               0,
               new Vector(0.0F, 0.0F, 0.0F),
               new Vector(32.0F, 16.0F, 0.0F),
               "Data/Menu/ramka_roz_dol.png",
               "Data/Menu/ramka2_roz_dol.png",
               "Data/Menu/ramka_roz_dol.png",
               "Data/Menu/ramka2_roz_dol.png",
               64,
               ""
            ),
            super.module
         );
      super.btnScrollBar = (Button)this.CreateObject("Button");
      super.btnScrollBar
         .Init(
            new UIElement(
               0,
               0,
               new Vector(0.0F, 0.0F, 0.0F),
               new Vector(32.0F, 16.0F, 0.0F),
               "Data/Menu/checkbox.png",
               "Data/Menu/checkbox.png",
               "Data/Menu/checkbox.png",
               "Data/Menu/checkbox.png",
               64,
               ""
            ),
            super.module
         );
      this.AddChild(super.btnScrollBar);
      this.AddChildWnd(super.btnScrollBar, super.wndRoot);
   }
}
