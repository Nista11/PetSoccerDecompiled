import java.io.IOException;

public class Path {
   static int _PATH_ONE_WAY = 1;
   static int _PATH_TWO_WAYS = 2;
   static int _PATH_LOOPED = 4;
   int nFlags = _PATH_ONE_WAY;
   int nPathID = -1;
   String sStringID = "";
   java.util.Vector aPoints = new java.util.Vector();

   int GetPathID() {
      return this.nPathID;
   }

   public void PathToCrashLog() {
      GameObject.CrashLog("Path:" + this + "\n");
      GameObject.CrashLog("PathID:" + this.nPathID + ", StringID:" + this.sStringID + ", Flags:" + this.nFlags + "\n");

      for (int i = 0; i < this.aPoints.size(); i++) {
         PathPoint p = (PathPoint)this.aPoints.elementAt(i);
         GameObject.CrashLog("Point. flags:" + p.nFlags + ", pos:" + p.vPosition + ", radius:" + p.fRadius + "\n");
      }
   }

   PathPoint GetPoint(int nNum) {
      return nNum >= 0 && nNum < this.aPoints.size() ? (PathPoint)this.aPoints.elementAt(nNum) : null;
   }

   boolean IsPathLooped() {
      return (this.nFlags & _PATH_LOOPED) != 0;
   }

   Path() {
   }

   Path(MapInputStream cStream) {
      try {
         this.nPathID = cStream.readInt();
         this.sStringID = cStream.readString();
         this.nFlags = cStream.readInt();
         switch (this.nFlags) {
            case 0:
               this.nFlags = _PATH_ONE_WAY;
               break;
            case 1:
               this.nFlags = _PATH_LOOPED;
               break;
            case 2:
               this.nFlags = _PATH_TWO_WAYS;
         }

         int nPoints = cStream.readInt();

         for (int i = 0; i < nPoints; i++) {
            PathPoint point = new PathPoint(cStream);
            point.LoadPathPointData(cStream);
            this.aPoints.addElement(point);
         }
      } catch (IOException e) {
         GameObject.CrashLog("[LoadPathData] File error while reading Path data !!!\n");
      }
   }

   boolean IsPathTwoWays() {
      return (this.nFlags & _PATH_TWO_WAYS) != 0;
   }

   public void LoadPointData(MapInputStream cStream) {
      try {
         PathPoint point = new PathPoint(cStream);
         this.aPoints.addElement(point);
      } catch (Exception e) {
         GameObject.CrashLog("[Path] Error in loading points data\n");
      }
   }

   Vector[] ConvertToVector() {
      Vector[] points = new Vector[this.GetPointsNum()];

      for (int i = 0; i < this.GetPointsNum(); i++) {
         points[i] = this.GetPoint(i).vPosition;
      }

      return points;
   }

   String GetPathName() {
      return this.sStringID;
   }

   boolean IsPathOneWay() {
      return (this.nFlags & _PATH_ONE_WAY) != 0;
   }

   int GetPointsNum() {
      return this.aPoints.size();
   }
}
