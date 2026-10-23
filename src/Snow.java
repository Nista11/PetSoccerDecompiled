public class Snow extends Disaster {
   Snow() {
      super.m_DisasterKind = 4;
      super.m_MaxLastTime = 2000.0F;
   }

   Snow(float maxtime) {
      super.m_DisasterKind = 4;
      super.m_MaxLastTime = maxtime;
   }

   void InitDisaster() {
      Module module = SoccerGame.GetSoccerModule();
      super.m_RainName = "Snow_Effect";
      module.StartRain(super.m_RainName);
      super.m_DarkenLow = 0.5F;
      super.m_DarkenHigh = 1.0F;
      super.m_DarkenTime = 3.0F;
      this.SetDarken(true);
      super.m_MaxParticles = 2000.0F;
      this.SetParticles(1);
      this.AttachDisasterSound(Disaster._SNOW_SOUND);
   }

   void FinalDisaster() {
      Module module = SoccerGame.GetSoccerModule();
      module.StopRain("Snow_Effect");
      this.SetDarken(false);
      this.SetParticles(0);
      this.AttachDisasterSound(null);
   }

   boolean UpdateDisaster(float time, float last) {
      this.PlayDisasterSound(Disaster._SNOW_SOUND);
      return last + time >= super.m_MaxLastTime;
   }
}
