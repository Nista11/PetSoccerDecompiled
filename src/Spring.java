public class Spring {
   Vector m_X = null;
   Vector m_V = null;
   Vector m_A = null;
   Vector m_ForceFactor = null;
   Vector m_Attenuation = null;
   float m_fRetainedTime;
   static final float CONSTANT_TIME_GRAIN = 0.01F;

   Vector GetAttenuation() {
      return this.m_Attenuation;
   }

   Vector GetPosition() {
      return this.m_X;
   }

   Vector GetVelocity() {
      return this.m_V;
   }

   void AddVelocity(Vector Vel) {
      this.m_V.fX = this.m_V.fX + Vel.fX;
      this.m_V.fY = this.m_V.fY + Vel.fY;
   }

   void Calculate(float fTime) {
      this.m_fRetainedTime += fTime;
      if (this.m_fRetainedTime > 0.5F) {
         this.m_fRetainedTime = 0.5F;
      }

      while (this.m_fRetainedTime >= 0.01F) {
         this.InternalCalculate(0.01F);
         this.m_fRetainedTime -= 0.01F;
      }
   }

   Spring() {
      this.m_X = new Vector(0.0F, 0.0F, 0.0F);
      this.m_V = new Vector(0.0F, 0.0F, 0.0F);
      this.m_A = new Vector(0.0F, 0.0F, 0.0F);
      this.m_fRetainedTime = 0.0F;
      this.m_ForceFactor = new Vector(30.0F, 30.0F, 0.0F);
      this.m_Attenuation = new Vector(0.9F, 0.9F, 0.0F);
   }

   Vector GetForceFactor() {
      return this.m_ForceFactor;
   }

   void ApplySpringForce() {
      this.m_A.fX = -this.m_X.fX * this.m_ForceFactor.fX;
      this.m_A.fY = -this.m_X.fY * this.m_ForceFactor.fY;
   }

   void Reset() {
      this.m_V = new Vector();
      this.m_X = new Vector();
      this.m_A = new Vector();
      this.m_fRetainedTime = 0.0F;
   }

   void SetAttenuation(Vector Attenuation) {
      this.m_Attenuation = Attenuation;
   }

   void InternalCalculate(float fTime) {
      this.ApplySpringForce();
      this.m_V.fX = this.m_V.fX + this.m_A.fX * fTime;
      this.m_V.fY = this.m_V.fY + this.m_A.fY * fTime;
      this.m_X.fX = this.m_X.fX + this.m_V.fX * fTime;
      this.m_X.fY = this.m_X.fY + this.m_V.fY * fTime;
      this.m_V.fX = this.m_V.fX * this.m_Attenuation.fX;
      this.m_V.fY = this.m_V.fY * this.m_Attenuation.fY;
   }

   void SetVelocity(Vector Vel) {
      this.m_V = Vel;
   }

   void SetForceFactor(Vector ForceFactor) {
      this.m_ForceFactor = ForceFactor;
   }

   void SetPosition(Vector Pos) {
      this.m_X = Pos;
   }
}
