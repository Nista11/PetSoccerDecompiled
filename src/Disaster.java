public abstract class Disaster {
   boolean m_Initialized = false;
   static final int _NONE = 0;
   static final int _STORM = 1;
   static final int _STORM_AND_FOG = 2;
   static final int _STORM_AND_FLASH = 3;
   static final int _SNOW = 4;
   static final int _EARTHQUAKE = 5;
   static String[] _THUNDER = new String[]{"Data\\Sounds\\Piorun1.wav", "Data\\Sounds\\Piorun2.wav", "Data\\Sounds\\Piorun3.wav", "Data\\Sounds\\Piorun4.wav"};
   static String _STORM_SOUND = "Data\\Sounds\\deszcz.wav";
   static String _SNOW_SOUND = "Data\\Sounds\\Zimaloop.wav";
   static String _EARTHQUAKE_SOUND = "Data\\Sounds\\trzesienie.wav";
   float m_DarkenLow = 0.5F;
   float m_DarkenHigh = 4.0F;
   float m_DarkenTime = 4.0F;
   float m_MaxDivisor = 0.0F;
   float m_fYellowStart = 0.0F;
   float m_fYellowMiddle = 0.0F;
   float m_fYellowEnd = 0.0F;
   boolean m_Flashes = false;
   float m_FlashMinPeriod = 10.0F;
   float m_FlashMaxPeriod = 15.0F;
   float m_ToFlash = this.m_FlashMinPeriod;
   boolean m_DarkenOrLighten = false;
   String m_RainName = null;
   float m_MaxParticles = 2000.0F;
   int m_DisasterKind = 0;
   float m_LastTime = 0.0F;
   float m_MaxLastTime = 0.0F;
   float m_RefreshTime = 0.0F;
   boolean m_InitSafe = false;

   void SetParticles(int number) {
      if (this.m_RainName != null) {
         Module module = SoccerGame.GetSoccerModule();
         if (number < 1) {
            number = 1;
         }

         module.SetRainDensity(this.m_RainName, number);
      }
   }

   final boolean Update(float gametime) {
      if (this.m_DisasterKind == 0) {
         return true;
      }

      if (!this.m_Initialized) {
         this.m_RefreshTime = gametime;
         this.InitDisaster();
         this.m_Initialized = true;
         if (!this.m_InitSafe) {
            this.m_InitSafe = true;
         }
      }

      float time = gametime - this.m_RefreshTime;
      boolean ret = this.UpdateDisaster(time, this.m_LastTime);
      this.UpdateFlash(time);
      this.m_LastTime += time;
      this.m_RefreshTime = gametime;
      this.DarkenOrLighten();
      if (ret) {
         this.FinalDisaster();
      }

      return ret;
   }

   void SetDarken(boolean darken) {
      this.m_DarkenOrLighten = darken;
   }

   void PlayDisasterSound(String wavefile) {
      SoccerModule mod = SoccerGame.GetSoccerModule();
      SoccerCamera cam = mod.GetSoccerCamera();
      if (wavefile != null) {
         cam.PlayDisasterSound(wavefile);
      } else {
         cam.DetachDisasterSound();
      }
   }

   void PlayThunder() {
      int rndThunder = (int)SoccerGame.GetRandom(0.0F, 16.0F) % _THUNDER.length;
      SoccerGame.GetSoccerModule().PlaySound(_THUNDER[rndThunder]);
   }

   void SetYellow(float start, float end, float middle, float divisor) {
      this.m_fYellowStart = start;
      this.m_fYellowEnd = end;
      this.m_fYellowMiddle = middle;
      this.m_MaxDivisor = divisor;
   }

   void DarkenOrLighten() {
      if (this.m_DarkenOrLighten) {
         float coeff = 1.0F;
         float particles = 0.0F;
         float divisor = 1.0F;
         float yellow = 0.0F;
         float volume = 0.0F;
         float fdiff = this.m_LastTime;
         if (fdiff < this.m_DarkenTime) {
            divisor = 1.0F + this.m_MaxDivisor * (fdiff / this.m_LastTime);
            yellow = (this.m_fYellowEnd - this.m_fYellowStart) * fdiff / this.m_DarkenTime + this.m_fYellowStart;
            coeff = (this.m_DarkenHigh - this.m_DarkenLow) * (1.0F - fdiff / this.m_DarkenTime) + this.m_DarkenLow;
            particles = this.m_MaxParticles * (fdiff / this.m_DarkenTime);
            volume = fdiff / this.m_DarkenTime;
         } else {
            fdiff = this.m_MaxLastTime - this.m_LastTime;
            if (fdiff < 0.0F) {
               fdiff = 0.0F;
            }

            if (fdiff < this.m_DarkenTime) {
               divisor = 1.0F + this.m_MaxDivisor * (fdiff / this.m_LastTime);
               yellow = (this.m_fYellowEnd - this.m_fYellowStart) * fdiff / this.m_DarkenTime + this.m_fYellowStart;
               coeff = (this.m_DarkenHigh - this.m_DarkenLow) * (1.0F - fdiff / this.m_DarkenTime) + this.m_DarkenLow;
               particles = this.m_MaxParticles * (fdiff / this.m_DarkenTime);
               volume = fdiff / this.m_DarkenTime;
            } else {
               divisor = 1.0F + this.m_MaxDivisor;
               yellow = SoccerGame.GetRandom(this.m_fYellowMiddle, this.m_fYellowEnd);
               coeff = this.m_DarkenLow;
               particles = this.m_MaxParticles;
               volume = 1.0F;
            }
         }

         this.SetParticles((int)particles);
         this.SetSoundVolume(volume);
      }
   }

   void AttachDisasterSound(String wavefile) {
      SoccerModule mod = SoccerGame.GetSoccerModule();
      SoccerCamera cam = mod.GetSoccerCamera();
      if (wavefile != null) {
         cam.AttachDisasterSound(wavefile);
      } else {
         cam.DetachDisasterSound();
      }
   }

   abstract void InitDisaster();

   abstract void FinalDisaster();

   void SetFlashes(boolean state) {
      this.m_Flashes = state;
      if (SoccerGame.GetSoccerModule().m_nLevelID == 19) {
         this.m_FlashMinPeriod = 2.0F;
         this.m_FlashMaxPeriod = 5.0F;
      }

      this.m_ToFlash = this.m_FlashMinPeriod;
   }

   void SetSoundVolume(float volume) {
      SoccerModule mod = SoccerGame.GetSoccerModule();
      SoccerCamera cam = mod.GetSoccerCamera();
      cam.SetDisasterSoundVolume(volume);
   }

   abstract boolean UpdateDisaster(float var1, float var2);

   void UpdateFlash(float time) {
      if (this.m_Flashes) {
         this.m_ToFlash -= time;
         if (this.m_ToFlash <= 0.0F) {
            this.m_ToFlash = SoccerGame.GetRandom(this.m_FlashMinPeriod, this.m_FlashMaxPeriod);
            SoccerModule mod = SoccerGame.GetSoccerModule();
            SoccerCamera cam = mod.GetSoccerCamera();
            cam.Flash(4, 0.5F);
            this.PlayThunder();
         }
      }
   }
}
