public class EFlags {
   static final int _NO_FLAGS = 0;
   static final int _COLLISION = 1;
   static final int _NO_ANIMATION_REFRESH = 2;
   static final int _NO_ANIMATION = 4;
   static final int _BLOCK_TRACE = 8;
   static final int _STOPPED_BY_PATHFINDER = 16;
   static final int _BLOCK_MOVE = 32;
   static final int _NO_BODY_PHYSICS = 64;
   static final int _PORTAL_OBJECT = 128;
   static final int _CAST_SHADOWS = 256;
   static final int _ALWAYS_ON_TOP = 512;
   static final int _OUTDOOR_PORTAL_OBJECT = 1024;
   static final int _PORTAL_INDEPENDENT = 2048;
   static final int _RECEIVE_SHADOWS = 4096;
   static final int _FXPARTICLE_COLLISION = 8192;
   static final int _DYNAMIC_CUBE_ENVMAP = 16384;
   static final int _PHYSICS_COL_CORRECTION = 32768;
   static final int USE_TERRAIN_LIGHTMAP_FOR_LIGHTING = 65536;

   static String GetFlagName(int nFlag) {
      String sRet = "__UNKNOWN FLAG____";
      switch (nFlag) {
         case 0:
            sRet = "_NO_FLAGS";
            break;
         case 1:
            sRet = "_COLLISION";
            break;
         case 2:
            sRet = "_NO_ANIMATION_REFRESH";
            break;
         case 4:
            sRet = "_NO_ANIMATION";
            break;
         case 8:
            sRet = "_BLOCK_TRACE";
            break;
         case 16:
            sRet = "_STOPPED_BY_PATHFINDER";
            break;
         case 32:
            sRet = "_BLOCK_MOVE";
            break;
         case 64:
            sRet = "_NO_BODY_PHYSICS";
            break;
         case 128:
            sRet = "_PORTAL_OBJECT";
            break;
         case 256:
            sRet = "_CAST_SHADOWS";
            break;
         case 512:
            sRet = "_ALWAYS_ON_TOP";
            break;
         case 1024:
            sRet = "_OUTDOOR_PORTAL_OBJECT";
            break;
         case 2048:
            sRet = "_PORTAL_INDEPENDENT";
            break;
         case 4096:
            sRet = "_RECEIVE_SHADOWS";
            break;
         case 8192:
            sRet = "_FXPARTICLE_COLLISION";
            break;
         case 32768:
            sRet = "_PHYSICS_COL_CORRECTION";
      }

      return sRet;
   }
}
