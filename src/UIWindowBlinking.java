class UIWindowBlinking extends UIWindow {
   float m_fBlinkTime = -1.0F;
   float m_fBlinkShow = 0.5F;
   float m_fBlinkHide = 0.25F;
   private float m_fBlinkStartTime = -1.0F;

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

   void EndBlink() {
      this.DisableCallMethod("Hide");
      this.DisableCallMethod("Blink");
      this.Show();
   }
}
