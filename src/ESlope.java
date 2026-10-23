public class ESlope {
   static final int FLAT = 0;
   static final int UPHILL = 1;
   static final int DOWNHILL = 2;

   static String GetFlagName(int nFlag) {
      switch (nFlag) {
         case 0:
            return "FLAT";
         case 1:
            return "UPHILL";
         case 2:
            return "DOWNHILL";
         default:
            return "__UNKNOWN FLAG____";
      }
   }
}
