import java.io.IOException;

public class PatrolNode {
   static final int _PNF_NOPATHFINDER = 1;
   public Vector vPosition;
   float fRadius = 100.0F;
   byte iSpeed = 3;
   int nFlags = 0;
   float fStopTimeInterval = 0.0F;
   String sFunctionName = null;

   Vector GetPosition() {
      return new Vector(this.vPosition);
   }

   PatrolNode(MapInputStream cStream) throws IOException {
      this.vPosition = new Vector(cStream);
   }
}
