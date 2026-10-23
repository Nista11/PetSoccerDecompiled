import java.util.StringTokenizer;

public class ObjectRefList {
   public String sList = "";
   private GameObject[] aObjects = null;

   void Validate(Module cModule) {
      StringTokenizer cT = new StringTokenizer(this.sList, ";");
      this.aObjects = new GameObject[cT.countTokens()];
      int i = 0;

      while (cT.hasMoreTokens()) {
         String cID = cT.nextToken();

         try {
            int nID = Integer.decode(cID).intValue();
            this.aObjects[i++] = cModule.GetObjectByID(nID);
         } catch (NumberFormatException e) {
         }
      }
   }

   public GameObject GetObject(int n) {
      return n < this.aObjects.length ? this.aObjects[n] : null;
   }

   public int GetObjectsCount() {
      return this.aObjects.length;
   }
}
