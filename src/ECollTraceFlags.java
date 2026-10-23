public class ECollTraceFlags {
   static final int _COARSE_BOX = 1;
   static final int _COARSE_ELIPSOID = 2;
   static final int _ELEMENT_BOX = 3;
   static final int _ELEMENT_ELIPSOID = 4;
   static final int _HULL = 5;
   static final int _EXTENTS = 6;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 1:
            sRet = "_COARSE_BOX";
            break;
         case 2:
            sRet = "_COARSE_ELIPSOID";
            break;
         case 3:
            sRet = "_ELEMENT_BOX";
            break;
         case 4:
            sRet = "_ELEMENT_ELIPSOID";
            break;
         case 5:
            sRet = "_HULL";
            break;
         case 6:
            sRet = "_EXTENTS";
      }

      return sRet;
   }
}
