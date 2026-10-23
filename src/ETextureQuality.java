public class ETextureQuality {
   static final int DONT_CARE = 1;
   static final int VERY_LOW = 2;
   static final int LOW = 3;
   static final int NORMAL = 4;
   static final int HIGH = 5;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 2:
            sRet = "VERY_LOW";
            break;
         case 3:
            sRet = "LOW";
            break;
         case 4:
            sRet = "NORMAL";
            break;
         case 5:
            sRet = "HIGH";
      }

      return sRet;
   }
}
