public class Sound extends MediaObject {
   float m_fRangeMin = 100.0F;
   float m_fRangeMax = 500.0F;
   float m_fLength = 1.0F;
   float m_fPause = 0.0F;
   boolean m_bIsCyclic = false;

   Sound(String sName) {
      super(sName);
   }
}
