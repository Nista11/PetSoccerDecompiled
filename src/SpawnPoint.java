public class SpawnPoint extends FieldObject {
   public String sFootballerType = "ATTACKER";
   public boolean bReferee = false;
   public boolean bStart = false;
   public boolean bPresentation = false;
   public int nNumber = -1;

   public String toString() {
      return super.toString()
         + " "
         + this.GetName()
         + " nr "
         + this.nNumber
         + " bStart "
         + this.bStart
         + " bPresentation "
         + this.bPresentation
         + " bReferee "
         + this.bReferee
         + " type "
         + this.sFootballerType;
   }

   SpawnPoint() {
      super.MeshName = "Data/Interface/dot.3da";
   }

   int GetFootballerType() {
      if (this.bReferee) {
         return 3;
      } else if (this.sFootballerType.compareTo("ATTACKER") == 0) {
         return 0;
      } else if (this.sFootballerType.compareTo("DEFENDER") == 0) {
         return 1;
      } else {
         return this.sFootballerType.compareTo("GOALKEEPER") == 0 ? 2 : 1;
      }
   }
}
