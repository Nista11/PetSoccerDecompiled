public class Line {
   java.util.Vector vPoints = new java.util.Vector();

   int AddPoint(LinePoint pt) {
      this.vPoints.addElement(pt);
      return this.vPoints.size() - 1;
   }

   LinePoint GetPoint(int iNofPoint) {
      return iNofPoint >= 0 && iNofPoint < this.vPoints.size() ? (LinePoint)this.vPoints.elementAt(iNofPoint) : null;
   }

   int GetPointsCount() {
      return this.vPoints.size();
   }

   void delete() {
      if (this.vPoints != null) {
         this.vPoints.removeAllElements();
      }

      this.vPoints = null;
   }
}
