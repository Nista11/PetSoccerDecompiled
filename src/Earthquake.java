public class Earthquake extends Disaster {
   Earthquake() {
      super.m_DisasterKind = 5;
      super.m_MaxLastTime = 20.0F;
   }

   Earthquake(float maxtime) {
      super.m_DisasterKind = 5;
      super.m_MaxLastTime = maxtime;
   }

   void InitDisaster() {
      GameObject.LogLine("Earthquake init");
      this.SetDarken(false);
      SoccerModule mod = SoccerGame.activeLevelModule;
      if (mod != null) {
         SoccerCamera cam = mod.GetSoccerCamera();
         if (cam != null) {
            cam.SetShaker(true, new Vector(100.0F, 100.0F, 100.0F), 0.1F);
            this.AttachDisasterSound(Disaster._EARTHQUAKE_SOUND);
         }
      }
   }

   void FinalDisaster() {
      GameObject.LogLine("Earthquake finalize");
      this.SetDarken(false);
      SoccerModule mod = SoccerGame.activeLevelModule;
      if (mod != null) {
         SoccerCamera cam = mod.GetSoccerCamera();
         if (cam != null) {
            cam.SetShaker(false, null, 0.2F);
            this.AttachDisasterSound(null);
         }
      }
   }

   boolean UpdateDisaster(float time, float last) {
      this.PlayDisasterSound(Disaster._EARTHQUAKE_SOUND);
      return last + time >= super.m_MaxLastTime;
   }
}
