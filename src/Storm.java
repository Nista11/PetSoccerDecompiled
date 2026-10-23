public class Storm extends Disaster {
   Storm() {
      super.m_DisasterKind = 1;
      super.m_MaxLastTime = 2000.0F;
   }

   Storm(float maxtime) {
      super.m_DisasterKind = 1;
      super.m_MaxLastTime = maxtime;
   }

   void InitDisaster() {
      SoccerModule module = SoccerGame.GetSoccerModule();
      super.m_RainName = "Rain_Effect";
      module.StartRain(super.m_RainName);
      super.m_DarkenLow = 0.2F;
      super.m_DarkenHigh = 1.0F;
      super.m_DarkenTime = 7.0F;
      this.SetDarken(true);
      super.m_MaxParticles = 2000.0F;
      this.SetParticles(1);
      this.AttachDisasterSound(Disaster._STORM_SOUND);
   }

   void FinalDisaster() {
      Module module = SoccerGame.GetSoccerModule();
      module.StopRain("Rain_Effect");
      this.SetDarken(false);
      super.m_MaxParticles = 4000.0F;
      this.SetParticles(0);
      this.AttachDisasterSound(null);
   }

   boolean UpdateDisaster(float time, float last) {
      this.PlayDisasterSound(Disaster._STORM_SOUND);
      return last + time >= super.m_MaxLastTime;
   }
}
