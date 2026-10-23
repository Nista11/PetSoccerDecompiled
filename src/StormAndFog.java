public class StormAndFog extends Disaster {
   StormAndFog() {
      super.m_DisasterKind = 2;
      super.m_MaxLastTime = 2000.0F;
   }

   StormAndFog(float maxtime) {
      super.m_DisasterKind = 2;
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
      SoccerGame.GetSoccerModule().FogSetColor(0.5F, 0.5F, 1.0F);
      SoccerGame.GetSoccerModule().FogSetNear(500.0F);
      SoccerGame.GetSoccerModule().FogSetFar(20000.0F);
      this.AttachDisasterSound(Disaster._STORM_SOUND);
   }

   void FinalDisaster() {
      Module module = SoccerGame.GetSoccerModule();
      module.StopRain("Rain_Effect");
      this.SetDarken(false);
      super.m_MaxParticles = 4000.0F;
      this.SetParticles(0);
      float fFogNear = SoccerGame.GetSoccerModule().fFogNear;
      float fFogFar = SoccerGame.GetSoccerModule().fFogFar;
      Vector vFogColor = new Vector(SoccerGame.GetSoccerModule().vFogColor);
      SoccerGame.GetSoccerModule().FogSetColor(vFogColor.fX, vFogColor.fY, vFogColor.fZ);
      SoccerGame.GetSoccerModule().FogSetNear(fFogNear);
      SoccerGame.GetSoccerModule().FogSetFar(fFogFar);
      this.AttachDisasterSound(null);
   }

   boolean UpdateDisaster(float time, float last) {
      this.PlayDisasterSound(Disaster._STORM_SOUND);
      return last + time >= super.m_MaxLastTime;
   }
}
