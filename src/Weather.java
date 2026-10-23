public class Weather {
   Disaster m_Disaster = null;

   void AddDisaster(Disaster ds) {
      this.KillDisaster();
      this.m_Disaster = ds;
   }

   void UpdateWeather(float time) {
      if (this.m_Disaster != null) {
         if (this.m_Disaster.Update(time)) {
            this.m_Disaster = null;
         }
      }
   }

   void KillDisaster() {
      if (this.m_Disaster != null) {
         this.m_Disaster.FinalDisaster();
      }

      this.m_Disaster = null;
   }
}
