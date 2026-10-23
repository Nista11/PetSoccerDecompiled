public class YesNoDialog extends Window {
   Button btnYes = null;
   Button btnNo = null;
   int nSeparator = 10;
   String sQuestionText = null;
   Sprite sprText = null;
   String sBkgTex = "";
   Rect rBkgTex = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
   UIElement uiBtnData = null;

   void OnButton(Button btnSender) {
      this.ClearModal();
      this.ClearCaptureMouse();
      if (btnSender != null) {
         if (super.wndParent != null) {
            super.wndParent.CallOnButton(btnSender);
         }
      }
   }

   public void SetSize(Vector vNewSize) {
      super.SetSize(vNewSize);
      Vector vPos = new Vector((GameObject.GetScreenWidth() - vNewSize.fX) / 2.0F, (GameObject.GetScreenHeight() - vNewSize.fY) / 2.0F, 0.0F);
      this.SetPos(vPos);
      this.PositionButtons();
   }

   void Destroy() {
      super.module.RemoveSprite(this.btnYes);
      super.module.RemoveSprite(this.btnNo);
      super.module.RemoveSprite(this.sprText);
   }

   void PositionButtons() {
      if (this.btnYes != null && this.btnNo != null && this.sprText != null) {
         Vector vSize = this.GetSize();
         Vector vYesPos = new Vector((vSize.fX - this.btnYes.GetSize().fX - this.btnNo.GetSize().fX - this.nSeparator) / 2.0F, vSize.fY / 3.0F * 2.0F, 0.0F);
         this.btnYes.SetRelativePos(vYesPos);
         Vector vNoPos = new Vector(vYesPos.fX + this.btnYes.GetSize().fX + this.nSeparator, vYesPos.fY, 0.0F);
         this.btnNo.SetRelativePos(vNoPos);
         Vector vTextPos = new Vector(0.0F, vSize.fY / 4.0F, 0.0F);
         Vector vTextSize = new Vector(vSize.fX, vSize.fY / 3.0F, 0.0F);
         this.sprText.SetSize(vTextSize);
         this.sprText.SetRelativePos(vTextPos);
      }
   }

   void Init(Module module, String sBkgTex, Rect rBkgTex, UIElement uiBtnData, String sQuestion) {
      this.sBkgTex = sBkgTex;
      if (rBkgTex != null) {
         this.rBkgTex = rBkgTex;
      }

      this.uiBtnData = uiBtnData;
      this.sQuestionText = sQuestion;
      this.SetModule(module);
      this.ProcessMouse(true);
      this.MoveTop();
      Cursor cursor = module.GetCursor();
      if (cursor != null) {
         this.MoveTop();
         cursor.MoveTop();
      }

      this.sprText = (Sprite)this.CreateObject("Sprite");
      this.AddChild(this.sprText);
      this.sprText.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_MIDDLE | ESpriteText.MULTILINE);
      this.sprText.SetFont("MSSansSerif20");
      this.sprText.DisplayText(this.sQuestionText);
      this.sprText.Show();
      if (rBkgTex != null) {
         int nTex = this.AddTexture(sBkgTex);
         if (nTex != 0) {
            this.SetTexture(nTex, this.rBkgTex);
         }
      } else {
         this.SetBackground(sBkgTex);
      }

      this.Show();
      this.btnYes = (Button)this.CreateObject("Button");
      this.AddChild(this.btnYes);
      this.AddChildWnd(this.btnYes, this);
      this.btnYes
         .Init(
            new UIElement(
               3, 0, new Vector(), uiBtnData.vSize, uiBtnData.sUncheckedTex, uiBtnData.sCheckedTex, uiBtnData.sDisabledTex, uiBtnData.sHighlightedTex, 1, ""
            ),
            module
         );
      this.btnYes.DisplayText(Text.Get("&BtnYes&"));
      this.btnNo = (Button)this.CreateObject("Button");
      this.AddChild(this.btnNo);
      this.AddChildWnd(this.btnNo, this);
      this.btnNo
         .Init(
            new UIElement(
               4, 0, new Vector(), uiBtnData.vSize, uiBtnData.sUncheckedTex, uiBtnData.sCheckedTex, uiBtnData.sDisabledTex, uiBtnData.sHighlightedTex, 1, ""
            ),
            module
         );
      this.btnNo.DisplayText(Text.Get("&BtnNo&"));
      this.PositionButtons();
      this.SetModal();
      this.CaptureMouse();
   }
}
