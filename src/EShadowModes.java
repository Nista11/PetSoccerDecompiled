public class EShadowModes {
   static final int NONE = 0;
   static final int BLOBS = 1;
   static final int SHADOWMAPS = 2;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 0:
            sRet = "NONE";
            break;
         case 1:
            sRet = "BLOBS";
            break;
         case 2:
            sRet = "SHADOWMAPS";
      }

      return sRet;
   }
}
