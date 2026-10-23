public class PathsManager {
   java.util.Vector cPaths = new java.util.Vector();

   public Path GetPathById(int nPathID) {
      Path path = null;

      for (int i = 0; i < this.cPaths.size(); i++) {
         path = (Path)this.cPaths.elementAt(i);
         if (path.nPathID == nPathID) {
            return path;
         }
      }

      return null;
   }

   public void LoadPath(MapInputStream cStream) {
      Path path = new Path(cStream);
      this.cPaths.addElement(path);
   }

   public Path GetPathByName(String sPathName) {
      for (int i = 0; i < this.cPaths.size(); i++) {
         Path path = (Path)this.cPaths.elementAt(i);
         if (path.GetPathName().equals(sPathName)) {
            return path;
         }
      }

      return null;
   }

   public Path GetPathByNo(int nPathNo) {
      return nPathNo >= 0 && nPathNo <= this.cPaths.size() ? (Path)this.cPaths.elementAt(nPathNo) : null;
   }

   public int GetPathsNum() {
      return this.cPaths.size();
   }
}
