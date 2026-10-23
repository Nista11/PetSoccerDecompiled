public class ECollFlags {
   static final int OBJCOL_TYPE_ELLIPSOID = 0;
   static final int OBJCOL_TYPE_PERFACE = 1;
   static final int OBJCOL_TYPE_PERFACEOBJECT = 2;
   static final int OBJCOL_ACTION_STOP = 0;
   static final int OBJCOL_ACTION_SLIDE = 16;
   static final int OBJCOL_ACTION_BOUNCE = 32;
   static final int OBJCOL_ACTION_GRAVITYSTEP = 48;
   static final int OBJCOL_HANDLER_NONE = 0;
   static final int OBJCOL_HANDLER_CALL = 256;
   static final int OBJCOL_HANDLER_OBJECT = 512;
   static final int OBJCOL_HANDLER_FULLINFO = 768;
   static final int OBJCOL_HANDLER_FULLINFOMOVE = 1024;
   static final int OBJCOL_FLAG_NOTERRAIN = 4096;
   static final int OBJCOL_FLAG_NOOBJECTS = 8192;
   static final int OBJCOL_FLAG_NOTREES = 16384;
   static final int OBJCOL_FLAG_ALIGNTOGROUND = 32768;
   static final int OBJCOL_FLAG_SLOPEHANDLER = 65536;
   static final int OBJCOL_FLAG_ONHITHANDLER = 131072;
   static final int OBJCOL_FLAG_ELLNORMAL = 262144;
   static final int OBJCOL_FLAG_AUTOATTACH = 524288;
   static final int OBJCOL_FLAG_SLIPDOWN = 1048576;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 0:
            sRet = "OBJCOL_TYPE_ELLIPSOID or OBJCOL_ACTION_STOP or OBJCOL_HANDLER_NONE";
            break;
         case 1:
            sRet = "OBJCOL_TYPE_PERFACE";
            break;
         case 2:
            sRet = "OBJCOL_TYPE_PERFACEOBJECT";
            break;
         case 16:
            sRet = "OBJCOL_ACTION_SLIDE";
            break;
         case 32:
            sRet = "OBJCOL_ACTION_BOUNCE";
            break;
         case 48:
            sRet = "OBJCOL_ACTION_GRAVITYSTEP";
            break;
         case 256:
            sRet = "OBJCOL_HANDLER_CALL";
            break;
         case 512:
            sRet = "OBJCOL_HANDLER_OBJECT";
            break;
         case 768:
            sRet = "OBJCOL_HANDLER_FULLINFO";
            break;
         case 1024:
            sRet = "OBJCOL_HANDLER_FULLINFOMOVE";
            break;
         case 4096:
            sRet = "OBJCOL_FLAG_NOTERRAIN";
            break;
         case 8192:
            sRet = "OBJCOL_FLAG_NOOBJECTS";
            break;
         case 16384:
            sRet = "OBJCOL_FLAG_NOTREES";
            break;
         case 32768:
            sRet = "OBJCOL_FLAG_ALIGNTOGROUND";
            break;
         case 65536:
            sRet = "OBJCOL_FLAG_SLOPEHANDLER";
            break;
         case 131072:
            sRet = "OBJCOL_FLAG_ONHITHANDLER";
            break;
         case 262144:
            sRet = "OBJCOL_FLAG_ELLNORMAL";
            break;
         case 524288:
            sRet = "OBJCOL_FLAG_AUTOATTACH";
      }

      return sRet;
   }
}
