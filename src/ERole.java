public class ERole {
   static final byte _NONE = 0;
   static final byte _PROXY = 1;
   static final byte _SIMULATED = 2;
   static final byte _AUTONOMOUS = 3;
   static final byte _AUTHORITY = 4;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 0:
            sRet = "_NONE";
            break;
         case 1:
            sRet = "_PROXY";
            break;
         case 2:
            sRet = "_SIMULATED";
            break;
         case 3:
            sRet = "_AUTONOMOUS";
            break;
         case 4:
            sRet = "_AUTHORITY";
      }

      return sRet;
   }
}
