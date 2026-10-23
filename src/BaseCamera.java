class BaseCamera extends SoccerFreeCamera {
   static SoccerModule m_Mod = null;
   Vector m_vCamBaseY = new Vector(0.0F, 1.0F, 0.0F);
   Vector m_vCamBaseZ = new Vector(0.0F, 0.0F, 1.0F);
   float m_fRotationV = 0.0F;
   float m_fRotationH = 0.0F;
   float m_fCamVAngle = 0.3F;
   float m_fCamHAngle = 0.0F;
   float m_fCamMaxVAngle = 1.3F;
   float m_fCamMinVAngle = -0.5F;
   float m_fFOV = 60.0F;
   Vector vBaseV = new Vector();
   Vector vBaseH = new Vector();
   Vector vBase = new Vector();

   void RotateV(float fRot) {
      this.m_fCamVAngle = this.m_fCamVAngle - fRot * this.m_fRotationV;
      if (this.m_fCamVAngle <= this.m_fCamMinVAngle || this.m_fCamVAngle >= this.m_fCamMaxVAngle) {
         this.m_fCamVAngle = this.m_fCamVAngle + fRot * this.m_fRotationV;
      }

      float cos = (float)Math.cos(this.m_fCamVAngle);
      float sin = (float)Math.sin(this.m_fCamVAngle);
      this.vBaseV.fY = cos * this.m_vCamBaseZ.fY + sin * this.m_vCamBaseZ.fZ;
      this.vBaseV.fZ = -sin * this.m_vCamBaseZ.fY + cos * this.m_vCamBaseZ.fZ;
      this.m_vCamBaseZ.fY = this.vBaseV.fY;
      this.m_vCamBaseZ.fZ = this.vBaseV.fZ;
      this.vBaseV.fY = cos * this.m_vCamBaseY.fY + sin * this.m_vCamBaseY.fZ;
      this.vBaseV.fZ = -sin * this.m_vCamBaseY.fY + cos * this.m_vCamBaseY.fZ;
      this.m_vCamBaseY.fY = this.vBaseV.fY;
      this.m_vCamBaseY.fZ = this.vBaseV.fZ;
   }

   public static void SetModule(SoccerModule Mod) {
      m_Mod = Mod;
   }

   void SetCamPosDir(Vector vPos, Vector vDir) {
      this.m_vCamBaseZ.Set(0.0F, 0.0F, 1.0F);
      vDir.Negate();
      this.vBase.Set(vDir);
      this.vBase.fX = 0.0F;
      this.vBase.Normalize();
      this.m_fCamVAngle = Tools.acos(this.vBase.Dot(this.m_vCamBaseZ));
      if (this.vBase.Cross(this.m_vCamBaseZ).fY < 0.0F) {
         this.m_fCamVAngle *= -1.0F;
      }

      this.vBase.Set(vDir);
      this.vBase.fY = 0.0F;
      this.vBase.Normalize();
      this.m_fCamHAngle = Tools.acos(this.vBase.Dot(this.m_vCamBaseZ));
      if (this.vBase.Cross(this.m_vCamBaseZ).fY > 0.0F) {
         this.m_fCamHAngle *= -1.0F;
      }

      this.m_vCamBaseZ.Set(vDir);
      this.m_vCamBaseZ.Normalize();
      float fDot = Vector.Up.Dot(this.m_vCamBaseZ);
      if (fDot == 1.0F) {
         this.vBase.Set(this.m_vCamBaseZ.Cross(Vector.Forward));
      } else if (fDot == -1.0F) {
         this.vBase.Set(Vector.Forward.Cross(this.m_vCamBaseZ));
      } else {
         this.vBase.Set(Vector.Up.Cross(this.m_vCamBaseZ));
      }

      this.vBase.Normalize();
      this.m_vCamBaseY.Set(this.m_vCamBaseZ.Cross(this.vBase));
      this.FromForwardUpPos(this.m_vCamBaseZ, this.m_vCamBaseY, vPos);
   }

   void OnCreate() {
      this.SetFOV(this.m_fFOV);
   }

   void Rotate(float dx, float dy) {
      this.m_vCamBaseZ.fX = 0.0F;
      this.m_vCamBaseZ.fY = 0.0F;
      this.m_vCamBaseZ.fZ = 1.0F;
      this.m_vCamBaseY.fX = 0.0F;
      this.m_vCamBaseY.fY = 1.0F;
      this.m_vCamBaseY.fZ = 0.0F;
      this.RotateV(dy);
      this.RotateH(dx);
      this.FromForwardUpPos(this.m_vCamBaseZ, this.m_vCamBaseY, this.GetPosition());
   }

   void RotateH(float fRot) {
      this.m_fCamHAngle = this.m_fCamHAngle + fRot * this.m_fRotationH;
      float cos = (float)Math.cos(this.m_fCamHAngle);
      float sin = (float)Math.sin(this.m_fCamHAngle);
      this.vBaseH.fX = cos * this.m_vCamBaseZ.fX + sin * this.m_vCamBaseZ.fZ;
      this.vBaseH.fZ = -sin * this.m_vCamBaseZ.fX + cos * this.m_vCamBaseZ.fZ;
      this.m_vCamBaseZ.fX = this.vBaseH.fX;
      this.m_vCamBaseZ.fZ = this.vBaseH.fZ;
      this.vBaseH.fX = cos * this.m_vCamBaseY.fX + sin * this.m_vCamBaseY.fZ;
      this.vBaseH.fZ = -sin * this.m_vCamBaseY.fX + cos * this.m_vCamBaseY.fZ;
      this.m_vCamBaseY.fX = this.vBaseH.fX;
      this.m_vCamBaseY.fZ = this.vBaseH.fZ;
   }

   public void OnDestroy() {
      m_Mod = null;
   }
}
