class Cursor extends Sprite {
   Sprite cursorTex = null;
   int iTexNum = 0;
   Sprite toolTip = null;
   String sToolTipTex = null;
   float fToolTipMargin = 2.0F;
   Vector vCursorSize = new Vector();
   Module module = null;

   void OnDestroy() {
      if (this.cursorTex != null) {
         if (this.module != null) {
            this.module.RemoveSprite(this.cursorTex);
         }

         this.cursorTex.ReleaseTexture(this.iTexNum);
         this.cursorTex.delete();
         this.cursorTex = null;
      }

      if (this.toolTip != null) {
         if (this.module != null) {
            this.module.RemoveSprite(this.toolTip);
         }

         this.toolTip.delete();
         this.toolTip = null;
      }

      if (this.module != null) {
         this.module.RemoveSprite(this);
      }
   }

   public void SetPos(Vector vPos) {
      this.SetCursorPos(vPos);
      if (this.cursorTex != null) {
         this.cursorTex.SetPos(vPos);
      }
   }

   void Destroy() {
      if (this.module != null) {
         if (this.toolTip != null) {
            this.module.RemoveSprite(this.toolTip);
            this.toolTip.delete();
            this.toolTip = null;
         }

         if (this.cursorTex != null) {
            this.module.RemoveSprite(this.cursorTex);
            this.cursorTex.delete();
            this.cursorTex = null;
         }
      }
   }

   void InitToolTip(Module mod, String sTexName, Rect rTexPos, String sFontID, float fR, float fG, float fB, float fA) {
      this.module = mod;
      if (this.toolTip == null) {
         this.toolTip = (Sprite)mod.CreateObject("Sprite");
         if (sTexName != null && sTexName.length() > 0) {
            this.iTexNum = this.cursorTex.AddTexture(sTexName, true, true);
            this.toolTip.SetTexture(this.iTexNum, rTexPos);
         }

         this.toolTip.SetSize(new Vector(0.0F, 0.0F, 0.0F));
         this.toolTip.SetPos(new Vector(0.0F, 0.0F, 0.0F));
         this.toolTip.ProcessMouse(false);
         this.cursorTex.AddChild(this.toolTip);
         this.toolTip.MoveTop();
      } else {
         this.iTexNum = this.cursorTex.AddTexture(sTexName, true, true);
         this.toolTip.SetTexture(this.iTexNum, rTexPos);
      }

      if (this.cursorTex != null) {
         this.vCursorSize = this.cursorTex.GetSize();
      }

      this.toolTip.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_MIDDLE);
      if (sFontID == null) {
         this.toolTip.SetFont("MSSansSerif12");
      } else {
         this.toolTip.SetFont(sFontID);
      }

      this.toolTip.SetTextColor(fR, fG, fB, fA);
   }

   void DisplayToolTip(String sText) {
      float fScreenWidth = 0.0F;
      float fScreenHeight = 0.0F;
      if (sText.length() > 0) {
         Vector vCursorPos = this.cursorTex.GetPos();
         Vector vToolTipPos = new Vector(vCursorPos.fX + this.vCursorSize.fX, vCursorPos.fY + this.vCursorSize.fY, 0.0F);
         fScreenWidth = GameObject.GetScreenWidth();
         fScreenHeight = GameObject.GetScreenHeight();
         Vector vTextSize = this.toolTip.GetTextExtent(sText);
         vTextSize.fX = vTextSize.fX + 2.0F * this.fToolTipMargin;
         vTextSize.fY = vTextSize.fY + 2.0F * this.fToolTipMargin;
         this.toolTip.SetSize(vTextSize);
         if (vToolTipPos.fY + vTextSize.fY > fScreenHeight) {
            vToolTipPos.fY = vToolTipPos.fY - this.vCursorSize.fY;
         }

         if (vToolTipPos.fX + vTextSize.fX > fScreenWidth) {
            vToolTipPos.fX = fScreenWidth - vTextSize.fX;
         }

         this.toolTip.SetPos(vToolTipPos);
         this.toolTip.DisplayText(sText);
         this.toolTip.Show();
      } else {
         this.toolTip.Hide();
      }
   }

   public void Hide() {
      this.cursorTex.Hide();
   }

   void SetCursorTex(Module mod, String textureName) {
      this.module = mod;
      this.cursorTex = (Sprite)mod.CreateObject("Sprite");
      this.iTexNum = this.cursorTex.AddTexture(textureName, true, true);
      this.cursorTex.SetTexture(this.iTexNum, new Rect(0.0F, 0.0F, 1.0F, 1.0F));
      this.cursorTex.SetSize(new Vector(30.0F, 30.0F, 0.0F));
      this.cursorTex.SetPos(new Vector(0.0F, 0.0F, 0.0F));
      this.cursorTex.ProcessMouse(false);
      this.cursorTex.Show();
      mod.AddSprite(this.cursorTex);
      this.cursorTex.MoveTop();
      this.vCursorSize = this.cursorTex.GetSize();
      this.ProcessMouse(true);
      this.SetPos(new Vector(0.0F, 0.0F, 0.0F));
      this.SetSize(new Vector(GameObject.GetScreenWidth(), GameObject.GetScreenHeight(), 0.0F));
      mod.AddSprite(this);
   }

   public void MoveTop() {
      super.MoveTop();
      if (this.toolTip != null) {
         this.toolTip.MoveTop();
      }

      if (this.cursorTex != null) {
         this.cursorTex.MoveTop();
      }
   }

   public void Show() {
      this.cursorTex.Show();
   }

   void SetToolTipTextColor(float fR, float fG, float fB) {
      if (this.toolTip != null) {
         this.toolTip.SetTextColor(fR, fG, fB, 1.0F);
      } else {
         GameObject.CrashLog("Cursor.SetToolTipTextColor : musisz najpierw utworzyc sprite tooltipa!!!");
      }
   }

   Vector GetPointerPos() {
      return this.cursorTex != null ? this.cursorTex.GetPos() : null;
   }

   void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
      this.cursorTex.SetPos(new Vector(fMouseX, fMouseY, 0.0F));
   }

   void OnChangeResolution() {
      this.SetSize(new Vector(GameObject.GetScreenWidth(), GameObject.GetScreenHeight(), 0.0F));
   }
}
