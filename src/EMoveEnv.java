public class EMoveEnv {
   static final int CHMOVE_AIR = 0;
   static final int CHMOVE_GROUND = 1;
   static final int CHMOVE_WATER = 2;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 0:
            sRet = "CHMOVE_AIR";
            break;
         case 1:
            sRet = "CHMOVE_GROUND";
            break;
         case 2:
            sRet = "CHMOVE_WATER";
      }

      return sRet;
   }
}
