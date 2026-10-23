class UIStatic extends UIWindow {
   Sprite m_cFramedWindowTextSprite = null;
   String m_sText = null;
   Vector m_vCurTextColor = null;
   Vector m_vTextColor = null;
   float m_fTextAlpha = 1.0F;
   float m_fCurTextAlpha = 1.0F;
   String m_sFontId = null;
   int m_nTextPosFlags = ESpriteText.VERT_MIDDLE | ESpriteText.HORIZ_MIDDLE;
   UIFlyText m_cFlyText = null;

   public void OnEffectSizeStart() {
      super.DisplayText("");
   }

   void SetTextAlpha(float fA) {
      this.m_fCurTextAlpha = fA;
      this.DisplayText();
   }

   public void SetSize(Vector v) {
      super.SetSize(v);
      if (this.m_cFramedWindowTextSprite != null) {
         this.m_cFramedWindowTextSprite.SetSize(v);
      }
   }

   public void SetTextColorV(Vector color) {
      this.m_vCurTextColor.Set(color);
      this.DisplayText();
   }

   boolean Load(ParseKeyword key) {
      for (ParseKeyword paramKey = key.GetChild(); paramKey != null; paramKey = paramKey.GetNext()) {
         if (paramKey.Equals("Text")) {
            this.m_sText = paramKey.GetSParam(0);
            this.SetText(this.m_sText);
         }

         if (paramKey.Equals("TextAlpha")) {
            this.SetAlphaForText(paramKey.GetFParam(0));
         }

         if (paramKey.Equals("TextColor")) {
            float r = paramKey.GetFParam(0);
            float g = paramKey.GetFParam(1);
            float b = paramKey.GetFParam(2);
            this.m_vTextColor = new Vector(r, g, b);
            this.SetTextColor(this.m_vTextColor.fX, this.m_vTextColor.fY, this.m_vTextColor.fZ, this.m_fTextAlpha);
         }

         if (paramKey.Equals("Font")) {
            this.m_sFontId = paramKey.GetSParam(0);
            this.SetFont(this.m_sFontId);
         }

         if (paramKey.Equals("TextPosFlags")) {
            this.m_nTextPosFlags = paramKey.GetIParam(0);
            this.SetTextPosFlags(this.m_nTextPosFlags);
         }

         if (paramKey.Equals("TextAlpha")) {
            this.SetAlphaForText(paramKey.GetFParam(0));
         }
      }

      super.Load(key);
      if (super.m_FrameSprites != null) {
         this.CreateFramedWindowTextSprite();
      }

      return true;
   }

   public void SetPos(Vector v) {
      super.SetPos(v);
      if (this.m_cFramedWindowTextSprite != null) {
         this.m_cFramedWindowTextSprite.SetPos(v);
      }
   }

   public void SetTextPosFlags(int nFlags) {
      this.m_nTextPosFlags = nFlags;
      this.DisplayText();
   }

   void SetAlphaForText(float fA) {
      this.m_fTextAlpha = fA;
   }

   String GetText() {
      return this.m_sText;
   }

   void Copy(UIWindow cWndDest, UIWindow cWndSrc) {
      UIStatic cDest = (UIStatic)cWndDest;
      UIStatic cSrc = (UIStatic)cWndSrc;
      super.Copy(cDest, cSrc);
      if (cSrc.m_vTextColor != null) {
         cDest.m_vTextColor = new Vector(cSrc.m_vTextColor);
      } else {
         cDest.m_vTextColor = null;
      }

      cDest.m_sFontId = cSrc.m_sFontId;
      cDest.m_nTextPosFlags = cSrc.m_nTextPosFlags;
      cDest.m_sText = cSrc.m_sText;
      cDest.SetAlphaForText(cSrc.m_fTextAlpha);
      if (super.m_FrameSprites != null) {
         cDest.CreateFramedWindowTextSprite();
      }
   }

   public void OnInit() {
      super.OnInit();
      if (this.m_sFontId == null) {
         this.m_sFontId = Fonts.GetDefaultFont();
         this.SetFont(this.m_sFontId);
      }
   }

   void CreateFramedWindowTextSprite() {
      if (this.m_cFramedWindowTextSprite == null) {
         this.m_cFramedWindowTextSprite = (Sprite)this.CreateObject("Sprite");
         this.m_cFramedWindowTextSprite.SetSize(this.GetSize());
         this.m_cFramedWindowTextSprite.SetPos(this.GetPos());
         this.m_cFramedWindowTextSprite.SetTextColor(this.m_vCurTextColor.fX, this.m_vCurTextColor.fY, this.m_vCurTextColor.fZ, this.m_fCurTextAlpha);
         this.m_cFramedWindowTextSprite.SetFont(this.m_sFontId);
         this.AddChild(this.m_cFramedWindowTextSprite);
         this.m_cFramedWindowTextSprite.MoveTop();
         this.m_cFramedWindowTextSprite.Show();
      }
   }

   public void Hide() {
      if (this.m_cFramedWindowTextSprite != null) {
         this.m_cFramedWindowTextSprite.Hide();
      }

      super.Hide();
   }

   public void SetTextColor(float fR, float fG, float fB) {
      this.m_vCurTextColor.fX = fR;
      this.m_vCurTextColor.fY = fG;
      this.m_vCurTextColor.fZ = fB;
      this.DisplayText();
   }

   public void SetTextColor(float r, float g, float b, float a) {
      this.m_vCurTextColor.fX = r;
      this.m_vCurTextColor.fY = g;
      this.m_vCurTextColor.fZ = b;
      this.m_fCurTextAlpha = a;
      this.DisplayText();
   }

   public void MoveTop() {
      super.MoveTop();
      if (this.m_cFramedWindowTextSprite != null) {
         this.m_cFramedWindowTextSprite.MoveTop();
      }
   }

   public boolean SetFont(String sFontID) {
      this.m_sFontId = new String(sFontID);
      return this.DisplayText();
   }

   void SetText(String sText) {
      this.m_sText = sText;
      this.DisplayText();
   }

   void SetFlyText(String sText, int nFlyMode, Vector vBorderSize) {
      GameObject.LogLine(" SetFlyText ");
      if (this.m_cFlyText == null) {
         this.CreateFlyText();
      }

      this.m_cFlyText.m_nFlyTextMode = nFlyMode;
      this.m_cFlyText.SetTextColor(0.0F, 0.0F, 0.0F);
      this.m_cFlyText.SetText(sText);
      this.m_cFlyText.SetLogicSize(vBorderSize);
      this.m_cFlyText.Fly();
   }

   void SetFlyText() {
      if (this.m_cFlyText != null) {
         this.m_cFlyText.Fly();
      }
   }

   void StopFlyText() {
      if (this.m_cFlyText != null) {
         this.m_cFlyText.StopFly();
      }
   }

   public void Reload() {
      super.Reload();
      this.DisplayText();
   }

   void SetFlyTextParam(int nFlyTextMode, boolean bFlyWrap, float fFlyWrapTime, float fFlyTextTime) {
      if (this.m_cFlyText == null) {
         this.CreateFlyText();
      }

      this.m_cFlyText.m_nFlyTextMode = nFlyTextMode;
      this.m_cFlyText.m_bFlyWrap = bFlyWrap;
      this.m_cFlyText.m_fFlyWrapTime = fFlyWrapTime;
      this.m_cFlyText.m_fFlyTextTime = fFlyTextTime;
   }

   public Vector GetTextExtent(String sText) {
      return this.m_cFramedWindowTextSprite == null ? super.GetTextExtent(sText) : this.m_cFramedWindowTextSprite.GetTextExtent(sText);
   }

   public void SetTextPos(float fX, float fY) {
      if (this.m_cFramedWindowTextSprite == null) {
         super.SetTextPos(fX, fY);
      } else {
         this.m_cFramedWindowTextSprite.SetTextPos(fX, fY);
      }
   }

   public Vector GetTextPos() {
      return this.m_cFramedWindowTextSprite == null ? super.GetTextPos() : this.m_cFramedWindowTextSprite.GetTextPos();
   }

   float GetAlphaForText() {
      return this.m_fTextAlpha;
   }

   boolean DisplayText() {
      if (!super.m_bActive || !super.m_bInited) {
         return false;
      }

      if (this.m_sFontId == null) {
         return false;
      }

      boolean bRet = false;
      if (this.m_sText != null) {
         if (this.m_cFramedWindowTextSprite == null) {
            bRet = super.SetFont(this.m_sFontId);
            super.SetTextPosFlags(this.m_nTextPosFlags);
            super.SetTextColor(this.m_vCurTextColor.fX, this.m_vCurTextColor.fY, this.m_vCurTextColor.fZ, this.m_fCurTextAlpha);
         } else {
            bRet = this.m_cFramedWindowTextSprite.SetFont(this.m_sFontId);
            this.m_cFramedWindowTextSprite.SetTextPosFlags(this.m_nTextPosFlags);
            this.m_cFramedWindowTextSprite.SetTextColor(this.m_vCurTextColor.fX, this.m_vCurTextColor.fY, this.m_vCurTextColor.fZ, this.m_fCurTextAlpha);
         }

         String sText = new String(this.m_sText);
         if (sText.startsWith("&")) {
            sText = this.m_sText.substring(1, this.m_sText.length() - 1);
            sText = Text.Get(sText);
         }

         this.DisplayText(sText);
      }

      return bRet;
   }

   public void DisplayText(String sText) {
      if (this.m_cFramedWindowTextSprite == null) {
         super.DisplayText(sText);
      } else {
         this.m_cFramedWindowTextSprite.DisplayText(sText);
      }
   }

   public void SetRotation(float Angle) {
      super.SetRotation(Angle);
      if (this.m_cFramedWindowTextSprite != null) {
         this.m_cFramedWindowTextSprite.SetRotation(Angle);
      }
   }

   public void Show() {
      if (this.m_cFramedWindowTextSprite != null) {
         this.m_cFramedWindowTextSprite.Show();
      }

      super.Show();
   }

   void OnCreate() {
      this.m_vCurTextColor = new Vector(1.0F, 1.0F, 1.0F);
      this.m_vTextColor = new Vector(1.0F, 1.0F, 1.0F);
      super.OnCreate();
   }

   public void OnEffectSizeEnd() {
      this.DisplayText();
   }

   void CreateFlyText() {
      this.m_cFlyText = (UIFlyText)this.CreateObject("UIFlyText");
      this.AddChild(this.m_cFlyText);
      this.m_cFlyText.OnInit();
   }

   public void OnFrame() {
      if (super.m_bInited) {
         super.OnFrame();
      }
   }
}
