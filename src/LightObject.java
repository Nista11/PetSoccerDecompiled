public class LightObject extends ControlObject {
   public float m_fR = 1.0F;
   public float m_fG = 1.0F;
   public float m_fB = 1.0F;
   Vector vColorInc = null;
   float fDestColorTime = 1.0F;
   float fDestColorT = 1.0F;
   Vector vScaleInc = null;
   Vector vScaleCurr = null;
   float fDestScaleTime = 1.0F;
   float fDestScaleT = 1.0F;
   protected float fUpdateTime = 0.05F;

   void SetColor(Vector vDestColor, float fDestColorTime) {
      if (this.fDestColorT < 1.0F) {
         this.DisableCallMethod("SetColorExe");
      }

      this.fDestColorT = 0.0F;
      this.fDestColorTime = fDestColorTime;
      Vector vCurrColor = null;
      vCurrColor = new Vector(this.m_fR, this.m_fG, this.m_fB);
      this.vColorInc = new Vector(vDestColor);
      this.vColorInc.Sub(vCurrColor);
      this.vColorInc.Mul(this.fUpdateTime / fDestColorTime);
      this.CallMethodEvery("SetColorExe", this.fUpdateTime);
   }

   void SetScale(float fDestScale, float fDestScaleTime) {
      if (this.fDestScaleT < 1.0F) {
         this.DisableCallMethod("SetScaleExe");
      }

      this.fDestScaleT = 0.0F;
      this.fDestScaleTime = fDestScaleTime;
      this.vScaleCurr = this.GetScale();
      this.vScaleInc = new Vector(fDestScale, fDestScale, fDestScale);
      this.vScaleInc.Sub(this.vScaleCurr);
      this.vScaleInc.Mul(this.fUpdateTime / this.fDestColorTime);
      this.CallMethodEvery("SetScaleExe", this.fUpdateTime);
   }

   protected void SetColorExe() {
      this.fDestColorT = this.fDestColorT + this.fUpdateTime / this.fDestColorTime;
      if (this.fDestColorT > 1.0F) {
         this.fDestColorT = 1.0F;
      }

      this.m_fR = this.m_fR + this.vColorInc.fX;
      this.m_fG = this.m_fG + this.vColorInc.fY;
      this.m_fB = this.m_fB + this.vColorInc.fZ;
      if (this.fDestColorT == 1.0F) {
         this.DisableCallMethod("SetColorExe");
      }
   }

   protected void SetScaleExe() {
      this.fDestScaleT = this.fDestScaleT + this.fUpdateTime / this.fDestScaleTime;
      if (this.fDestScaleT > 1.0F) {
         this.fDestScaleT = 1.0F;
      }

      this.vScaleCurr.Add(this.vScaleInc);
      this.SetScale(this.vScaleCurr);
      if (this.fDestScaleT == 1.0F) {
         this.DisableCallMethod("SetScaleExe");
      }
   }
}
