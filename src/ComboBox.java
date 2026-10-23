public class ComboBox extends Button {
   ComboBoxList List_Item;
   Button Button_Arrow;
   static final float P256 = 0.00390625F;
   static final int ID_LIST_DES = 20000;
   static final int ID_LIST_ITEM = 60000;
   static final int ID_BTN_ARROW = 20001;
   int iCount = 0;
   boolean bListIsActive = false;
   int iMaxVisibilityItem = 5;
   float fMaxSizeItem = 16.0F;
   int iIndexSelect = 1;

   boolean SetSelect(int iIndex) {
      if (iIndex > this.iCount) {
         GameObject.LogLine("nie ma takiego elementu w liscie");
      }

      this.iIndexSelect = iIndex;
      super.sText = ((Button)this.List_Item.vItems.elementAt(iIndex)).sText;
      this.SetTextPosFlags(ESpriteText.VERT_MIDDLE | ESpriteText.HORIZ_MIDDLE);
      this.DisplayText(super.sText);
      return true;
   }

   void OnButton(Button btnSender) {
      switch (btnSender.nID) {
         case 20001:
            this.List_Item.Show();
            this.List_Item.UpdateList();
            this.bListIsActive = true;
            this.SetState("ListActive");
      }
   }

   void ExitList() {
      this.List_Item.Hide();
      this.bListIsActive = false;
      this.List_Item.ClearCaptureMouse();
      this.SetState("Idle");
   }

   void CreateListCombo() {
      Vector temp1 = new Vector(this.GetSize());
      this.List_Item = (ComboBoxList)this.CreateObject("ComboBoxList");
      this.AddChildWnd(this.List_Item, super.wndRoot);
      this.AddChild(this.List_Item);
      this.List_Item
         .Init(
            new UIElement(
               20000,
               0,
               new Vector(0.0F, temp1.fY, 0.0F),
               new Vector(temp1.fX + this.Button_Arrow.GetSize().fX, this.fMaxSizeItem, 0.0F),
               "Data/Menu/ComboBox_Bac.png",
               "",
               "",
               "",
               4,
               ""
            ),
            super.module
         );
      this.List_Item.SetCapacity(this.iMaxVisibilityItem);
      this.List_Item.SetRelativePos(new Vector(0.0F, temp1.fY, 0.0F));
      this.List_Item.Show();
      this.List_Item.Owner = this;
      this.List_Item.Hide();
   }

   int GetSelect() {
      return this.iIndexSelect;
   }

   void CreateArrow() {
      this.Button_Arrow = (Button)this.CreateObject("Button");
      this.AddChildWnd(this.Button_Arrow, super.wndRoot);
      this.AddChild(this.Button_Arrow);
      this.Button_Arrow
         .Init(
            new UIElement(
               20001,
               0,
               new Vector(0.0F, 0.0F, 0.0F),
               new Vector(32.0F, 32.0F, 0.0F),
               "Data/Menu/guzik_dol.png",
               "Data/Menu/guzik2_dol.png",
               "Data/Menu/guzik_dol.png",
               "Data/Menu/guzik2_dol.png",
               1,
               ""
            ),
            super.module
         );
      this.Button_Arrow.Show();
      Vector temp1 = new Vector(this.GetSize());
      this.Button_Arrow.SetRelativePos(new Vector(temp1.fX, temp1.fY - this.Button_Arrow.GetSize().fY, 0.0F));
   }

   void Init(UIElement data, Module module) {
      super.Init(data, module);
      this.CreateArrow();
      this.CreateListCombo();
      this.List_Item.ShowScroll(false);
   }

   int AddString(String s) {
      Button Button_Item = (Button)this.CreateObject("Button");
      Button_Item.Init(
         new UIElement(
            60000 + this.iCount,
            0,
            new Vector(0.0F, 0.0F, 0.0F),
            new Vector(this.List_Item.GetSize().fX, this.fMaxSizeItem, 0.0F),
            "Data/Menu/ramka_rozwijana.png",
            "Data/Menu/ramka2_rozwijana.png",
            "",
            "",
            8,
            s
         ),
         super.module
      );
      int iIndex = this.List_Item.AddItem(Button_Item);
      this.iCount++;
      if (this.iCount < this.iMaxVisibilityItem) {
         Vector vSize = new Vector(this.List_Item.GetSize());
         this.List_Item.SetSize(new Vector(vSize.fX, vSize.fY + this.fMaxSizeItem, 0.0F));
         this.List_Item.SetCapacity(this.iCount);
         this.List_Item.UpdateList();
      } else {
         this.List_Item.ShowScroll(true);
      }

      Button_Item.SetTextPosFlags(ESpriteText.VERT_MIDDLE | ESpriteText.HORIZ_MIDDLE);
      Button_Item.DisplayText(s);
      Button_Item.sText = s;
      return iIndex;
   }

   public class ListActive extends Button.Idle {
      void OnButton(Button btnSender) {
         if (btnSender.nID >= 60000) {
            SetSelect(List_Item.GetSelection());
            CallOnButton(ComboBox.this);
            ExitList();
         } else if (wndParent != null) {
            wndParent.CallOnButton(btnSender);
            return;
         }
      }

      public ListActive() {
         super();
         
      }

      public void OnEnter() {
         List_Item.CaptureMouse();
      }
   }
}
