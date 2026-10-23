public class ESoundAPI {
   static final int NO_SOUND = 0;
   static final int DSOUND3D = 3;
   static final int AUREAL3D = 4;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 0:
            sRet = "NO_SOUND";
         case 1:
         case 2:
         default:
            break;
         case 3:
            sRet = "DSOUND3D";
            break;
         case 4:
            sRet = "AUREAL3D";
      }

      return sRet;
   }
}
