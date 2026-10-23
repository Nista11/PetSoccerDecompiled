public class EFilteringModes {
   static final int NO_FILTERING = 1;
   static final int BILINEAR_NO_MIPMAPS = 2;
   static final int BILINEAR = 128;
   static final int TRILINEAR = 129;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 1:
            sRet = "NO_FILTERING";
            break;
         case 2:
            sRet = "BILINEAR_NO_MIPMAPS";
            break;
         case 128:
            sRet = "BILINEAR";
            break;
         case 129:
            sRet = "TRILINEAR";
      }

      return sRet;
   }
}
