class UIStaticBlinking extends UIStatic {
   float m_fBlinkTime = -1.0F;
   float m_fBlinkShow = 0.5F;
   float m_fBlinkHide = 0.25F;
   float m_fAlphaSpeed = 2.0F;
   private float m_fBlinkStartTime = -1.0F;
   boolean m_bFading = false;
   float m_fPrevTime = 0.0F;
   float m_fCurAlpha = 1.0F;
   static final int FADE_OUT = 0;
   static final int FADE_IN = 1;
   static final int FADE_NONE = 2;
   int m_nFading = 2;

   public void OnFrame() {
      float fTime = this.GetTime();
      if (this.m_fPrevTime == 0.0F) {
         this.m_fPrevTime = fTime;
      }

      float fTimeDelta = fTime - this.m_fPrevTime;
      switch (this.m_nFading) {
         case 0:
            this.m_fCurAlpha = this.m_fCurAlpha - fTimeDelta * this.m_fAlphaSpeed;
            if (this.m_fCurAlpha <= 0.0F) {
               this.m_fCurAlpha = 0.0F;
               this.m_nFading = 1;
            }

            this.SetAlpha();
            break;
         case 1:
            this.m_fCurAlpha = this.m_fCurAlpha + fTimeDelta * this.m_fAlphaSpeed;
            if (this.m_fCurAlpha >= 1.0F) {
               this.m_fCurAlpha = 1.0F;
               this.m_nFading = 0;
            }

            this.SetAlpha();
      }

      this.m_fPrevTime = fTime;
      super.OnFrame();
   }

   void EndFade() {
      this.m_nFading = 2;
      this.m_fCurAlpha = 1.0F;
      this.SetAlpha();
   }

   void BlinkText() {
      if (this.m_fBlinkStartTime == -1.0F) {
         this.m_fBlinkStartTime = this.GetTime();
      }

      if (this.GetTime() > this.m_fBlinkStartTime + this.m_fBlinkTime && this.m_fBlinkTime != -1.0F) {
         this.HideText();
         this.m_fBlinkStartTime = -1.0F;
      } else {
         this.ShowText();
         this.DisableCallMethod("HideText");
         this.CallMethodIn("HideText", this.m_fBlinkShow);
         this.DisableCallMethod("BlinkText");
         this.CallMethodIn("BlinkText", this.m_fBlinkShow + this.m_fBlinkHide);
      }
   }

   void Blink() {
      if (this.m_fBlinkStartTime == -1.0F) {
         this.m_fBlinkStartTime = this.GetTime();
      }

      if (this.GetTime() > this.m_fBlinkStartTime + this.m_fBlinkTime && this.m_fBlinkTime != -1.0F) {
         this.Hide();
         this.m_fBlinkStartTime = -1.0F;
      } else {
         this.Show();
         this.DisableCallMethod("Hide");
         this.CallMethodIn("Hide", this.m_fBlinkShow);
         this.DisableCallMethod("Blink");
         this.CallMethodIn("Blink", this.m_fBlinkShow + this.m_fBlinkHide);
      }
   }

   void EndBlinkText() {
      this.DisableCallMethod("HideText");
      this.DisableCallMethod("BlinkText");
      this.ShowText();
   }

   void HideText() {
      this.DisplayText("");
   }

   void EndBlink() {
      this.DisableCallMethod("Hide");
      this.DisableCallMethod("Blink");
      this.m_fBlinkStartTime = -1.0F;
      this.Show();
   }

   void Fade() {
      this.m_nFading = 0;
      this.m_fCurAlpha = 1.0F;
      this.SetAlpha();
   }

   void SetAlpha() {
      this.SetAlphaForAll(this.m_fCurAlpha);
      this.SetTextAlpha(this.m_fCurAlpha);
      this.SetTextColor(1.0F, 1.0F, 1.0F, this.m_fCurAlpha);
   }

   void ShowText() {
      this.DisplayText(super.m_sText);
   }
}
