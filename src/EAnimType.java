public class EAnimType {
   static final byte _OFF = 0;
   static final byte _TRANSFORM = 1;
   static final byte _SEQUENCE = 2;
   static final byte _PHYSICS = 4;
   static final byte _IK = 8;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 0:
            sRet = "_OFF";
            break;
         case 1:
            sRet = "_TRANSFORM";
            break;
         case 2:
            sRet = "_SEQUENCE";
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            break;
         case 4:
            sRet = "_PHYSICS";
            break;
         case 8:
            sRet = "_IK";
      }

      return sRet;
   }
}
