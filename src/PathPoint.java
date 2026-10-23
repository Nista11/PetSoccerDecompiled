import java.io.IOException;

public class PathPoint {
   static final int _PPF_NOPATHFINDER = 1;
   public int nFlags = 0;
   public Vector vPosition = null;
   float fRadius = 100.0F;
   String sTextField = null;

   void LoadPathPointData(MapInputStream cStream) throws IOException {
      this.nFlags = cStream.readInt();
      this.fRadius = cStream.readFloat();
      this.sTextField = new String(cStream.readString());
      if (this.sTextField != null && this.sTextField.length() == 0) {
         this.sTextField = null;
      }
   }

   PathPoint(MapInputStream cStream) throws IOException {
      this.vPosition = new Vector(cStream);
   }

   PathPoint(Vector vPos) {
      this.vPosition = new Vector(vPos);
   }

   PathPoint(PathPoint point) {
      this.nFlags = point.nFlags;
      this.vPosition = new Vector(point.vPosition);
      this.fRadius = point.fRadius;
      if (point.sTextField != null && point.sTextField.length() != 0) {
         this.sTextField = new String(point.sTextField);
      } else {
         this.sTextField = null;
      }
   }
}
