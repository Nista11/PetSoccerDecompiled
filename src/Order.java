public class Order {
   Vector m_vCenter = null;
   Vector m_vStartCenterOff = null;

   void SetCenterZ(float fZ) {
      this.m_vCenter.fZ = fZ;
   }

   Order() {
      this.m_vCenter = new Vector(0.0F, 0.0F, 0.0F);
   }

   void SetStartCenterOff(Vector vCenterOff) {
      this.m_vStartCenterOff = new Vector(vCenterOff);
   }

   void SetCenter(Vector vNewCenter) {
      this.m_vCenter = new Vector(vNewCenter);
   }
}
