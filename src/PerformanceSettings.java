public class PerformanceSettings {
   static int _QUALITY_MIN = 0;
   static int _QUALITY_MED = 1;
   static int _QUALITY_MAX = 2;
   static float _FIRST_PERSON_LOD = 0.05F;
   static float[] _ANIMAL_LOD = new float[]{0.95F, 0.5F, 0.15F};
   static float[] _PUBLIC_LOD = new float[]{0.95F, 0.9F, 0.8F};
   static float[] _TREES_LOD = new float[]{0.95F, 0.6F, 0.5F};
   static float[] _CAM_CLIP = new float[]{15000.0F, 15000.0F, 20000.0F};
   static float[] _TREES_CLIP = new float[]{7000.0F, 13000.0F, 17000.0F};
   static float[] _OBJECTS_CLIP = new float[]{7000.0F, 14000.0F, 18000.0F};
   static boolean[] _LIGHTING = new boolean[]{false, true, true};
   static int m_iCurrQuality = _QUALITY_MED;

   static void SetQuality(float fCpu, float fVideo, float fMem) {
      if (SoccerGame.m_bDebug) {
         GameObject.CrashLog("Benchmark:" + fCpu + "," + fVideo + "," + fMem);
      }

      float fValue = fCpu + fVideo + fMem;
      if (fValue < 350.0F) {
         m_iCurrQuality = _QUALITY_MAX;
      } else if (fValue < 750.0F) {
         m_iCurrQuality = _QUALITY_MED;
      } else {
         m_iCurrQuality = _QUALITY_MIN;
      }
   }

   static void SetCurrQuality(int iQuality) {
      m_iCurrQuality = iQuality;
      if (m_iCurrQuality < 0) {
         m_iCurrQuality = 0;
      }

      if (m_iCurrQuality > 2) {
         m_iCurrQuality = 2;
      }
   }
}
