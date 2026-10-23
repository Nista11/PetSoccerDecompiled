public class Clock {
   static float _MIN_UPDATE_TIME = 0.01F;
   float m_fTime;
   float m_fLastTime;
   float m_fTempPeriod;
   boolean m_bStop;
   float m_SpeedUp = 1.0F;
   private float m_Precision = 0.001F;

   void SetPrecision(float prec) {
      if (prec < 1.0E-4F) {
         prec = 1.0E-4F;
      }

      if (prec > 1.0F) {
         prec = 1.0F;
      }

      this.m_Precision = prec;
   }

   float Update() {
      if (this.m_bStop) {
         return 0.0F;
      }

      float CurTime = SoccerGame.GetSoccerModule().GetTime();
      float Period = CurTime - this.m_fLastTime;
      Period *= this.m_SpeedUp;
      if (Period >= _MIN_UPDATE_TIME) {
         this.m_fTime += Period;
         this.m_fTempPeriod = 0.0F;
         float rem = Period % 1.0F % this.m_Precision;
         Period -= rem;
         this.m_fLastTime = CurTime - rem;
      } else {
         this.m_fTempPeriod = Period;
         Period = 0.0F;
      }

      return Period;
   }

   Clock() {
      this.Reset();
   }

   float Stop() {
      float Period = this.Update();
      this.m_bStop = true;
      return Period;
   }

   float GetMissionExactTime() {
      return this.m_bStop ? this.m_fTime : this.m_fTime + this.m_SpeedUp * (SoccerGame.GetSoccerModule().GetTime() - this.m_fLastTime);
   }

   float GetMatchTimeF() {
      this.Update();
      return this.m_fTime;
   }

   void Reset() {
      this.m_bStop = true;
      this.m_fTime = 0.0F;
      this.m_fLastTime = SoccerGame.GetSoccerModule().GetTime();
      this.m_fTempPeriod = 0.0F;
   }

   void Reset(float fCurTime) {
      this.Reset();
      this.m_fLastTime = fCurTime;
      this.m_fTime = fCurTime;
   }

   void SetSpeedUp(float speed) {
      this.m_SpeedUp = speed;
   }

   void Start() {
      if (this.m_bStop) {
         this.m_fLastTime = SoccerGame.GetSoccerModule().GetTime() - this.m_fTempPeriod;
         this.m_fTempPeriod = 0.0F;
         this.m_bStop = false;
      }
   }

   Vector GetMatchTime() {
      this.Update();
      float fTime = this.GetMatchTimeF();
      float fSeconds = (float)Math.floor(fTime);
      float fSSeconds = (float)Math.floor((fTime - fSeconds) * 100.0F);
      float fMinuts = (float)Math.floor(fSeconds / 60.0F);
      fSeconds -= fMinuts * 60.0F;
      return new Vector(fMinuts, fSeconds, fSSeconds);
   }
}
