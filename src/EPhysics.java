public class EPhysics {
   static final int _NONE = 0;
   static final int _WALK = 1;
   static final int _4WHEEL = 2;
   static final int _FLY = 3;
   static final int _FALL = 4;
   static final int _GRAVITYWALK = 5;
   static final int _NEWFLY = 6;
   static final int _RIGIDBODY = 7;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 0:
            sRet = "_NONE";
            break;
         case 1:
            sRet = "_WALK";
            break;
         case 2:
            sRet = "_4WHEEL";
            break;
         case 3:
            sRet = "_FLY";
            break;
         case 4:
            sRet = "_FALL";
            break;
         case 5:
            sRet = "_GRAVITYWALK";
            break;
         case 6:
            sRet = "_NEWFLY";
            break;
         case 7:
            sRet = "_RIGIDBODY";
      }

      return sRet;
   }
}
