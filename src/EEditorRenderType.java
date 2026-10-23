public class EEditorRenderType {
   static final int _MESH = 0;
   static final int _CIRCLE = 1;
   static final int _RECTANGLE = 2;
   static final int _TRIANGLE = 3;
   static final int _SPHERE = 4;
   static final int _BOX = 5;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 0:
            sRet = "_MESH";
            break;
         case 1:
            sRet = "_CIRCLE";
            break;
         case 2:
            sRet = "_RECTANGLE";
            break;
         case 3:
            sRet = "_TRIANGLE";
            break;
         case 4:
            sRet = "_SPHERE";
            break;
         case 5:
            sRet = "_BOX";
      }

      return sRet;
   }
}
