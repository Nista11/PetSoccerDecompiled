public class LinePoint {
   Vector vPos = new Vector();
   float fAngle = 0.0F;
   boolean bStartPoint = false;

   LinePoint() {
   }

   LinePoint(Vector vPosition) {
      this.vPos.Set(vPosition);
   }
}
