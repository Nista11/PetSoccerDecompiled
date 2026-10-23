public class ButtonLeftRight extends Button {
   static final int ID_BTN_LEFT = 80;
   static final int ID_BTN_RIGHT = 81;
   int iValue = 0;
   int iMaxValue = 100;
   int iMinValue = 0;
   Button Button_Left = null;
   Button Button_Right = null;
   Button Button_Value = null;

   void OnButton(Button btnSender) {
      switch (btnSender.nID) {
         case 80:
            this.OnLeft();
            this.CallOnButton(this.Button_Value);
            break;
         case 81:
            this.OnRight();
            this.CallOnButton(this.Button_Value);
            break;
         default:
            if (super.wndParent != null) {
               super.wndParent.CallOnButton(btnSender);
               return;
            }
      }
   }

   void Enable(boolean bEnable) {
      super.Enable(bEnable);
      if (this.Button_Left != null) {
         this.Button_Left.Enable(bEnable);
      }

      if (this.Button_Right != null) {
         this.Button_Right.Enable(bEnable);
      }

      if (this.Button_Value != null) {
         this.Button_Value.Enable(bEnable);
      }
   }

   void ShowValue() {
      this.Button_Value.SetTextPosFlags(ESpriteText.VERT_MIDDLE | ESpriteText.HORIZ_MIDDLE);
      this.Button_Value.DisplayText(String.valueOf(this.iValue));
   }

   void SetValue(int i) {
      this.iValue = i;
      this.ShowValue();
   }

   int GetValue() {
      return this.iValue;
   }

   void SetMaxValue(int nNewMaxValue) {
      this.iMaxValue = nNewMaxValue;
      if (this.iValue > this.iMaxValue) {
         this.SetValue(this.iMaxValue);
      }
   }

   void SetMinValue(int nNewMinValue) {
      this.iMinValue = nNewMinValue;
      if (this.iValue < this.iMinValue) {
         this.SetValue(this.iMinValue);
      }
   }

   void SetScrollButton() {
      this.Button_Left = (Button)this.CreateObject("Button");
      this.AddChild(this.Button_Left);
      this.AddChildWnd(this.Button_Left, super.wndRoot);
      this.Button_Left
         .Init(
            new UIElement(
               80,
               0,
               new Vector(0.0F, 0.0F, 0.0F),
               new Vector(32.0F, 32.0F, 0.0F),
               "Data/Menu/guzik_lewo.png",
               "Data/Menu/guzik2_lewo.png",
               "Data/Menu/guzik_lewo.png",
               "Data/Menu/guzik2_lewo.png",
               64,
               ""
            ),
            super.module
         );
      this.Button_Right = (Button)this.CreateObject("Button");
      this.AddChild(this.Button_Right);
      this.AddChildWnd(this.Button_Right, super.wndRoot);
      this.Button_Right
         .Init(
            new UIElement(
               81,
               0,
               new Vector(0.0F, 0.0F, 0.0F),
               new Vector(32.0F, 32.0F, 0.0F),
               "Data/Menu/guzik_prawo.png",
               "Data/Menu/guzik2_prawo.png",
               "Data/Menu/guzik_prawo.png",
               "Data/Menu/guzik2_prawo.png",
               64,
               ""
            ),
            super.module
         );
   }

   void OnRight() {
      if (this.iValue != this.iMaxValue) {
         this.iValue++;
         this.ShowValue();
      }
   }

   void Init(UIElement data, Module module) {
      super.Init(new UIElement(), module);
      this.ProcessMouse(true);
      this.ProcessKb(true);
      this.Button_Value = (Button)this.CreateObject("Button");
      this.AddChild(this.Button_Value);
      this.AddChildWnd(this.Button_Value, super.wndRoot);
      this.Button_Value.Init(data, module);
      this.Button_Value.Enable(false);
      this.SetRelativePos(data.vPos);
      this.SetScrollButton();
      Vector vBV_Size = new Vector(this.Button_Value.GetSize());
      Vector vBLR_Size = new Vector(this.Button_Left.GetSize());
      this.SetSize(new Vector(vBV_Size.fX + vBLR_Size.fX * 2.0F, vBLR_Size.fY, 0.0F));
      this.Button_Left.SetRelativePos(new Vector(0.0F, 0.0F, 0.0F));
      this.Button_Value.SetRelativePos(new Vector(vBLR_Size.fX, 0.0F, 0.0F));
      this.Button_Right.SetRelativePos(new Vector(vBLR_Size.fX + vBV_Size.fX, 0.0F, 0.0F));
      this.Button_Value.Enable(false);
      this.ShowValue();
   }

   void OnLeft() {
      if (this.iValue != this.iMinValue) {
         this.iValue += -1;
         this.ShowValue();
      }
   }
}
