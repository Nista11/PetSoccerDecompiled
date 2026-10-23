import java.io.IOException;

public class GameSerializeSettings {
   static final int _SP_VER_1 = 9;
   static final int _SP_VER_2 = 10;
   static String _FILE_NAME_SETTINGS = "settings.dat";
   static CoreLogic Logic = new CoreLogic();
   static int m_nSaveVersion = 10;
   static final int RES_640_480 = 0;
   static final int RES_800_600 = 1;
   static final int RES_1024_768 = 2;
   static final int RES_1152_864 = 3;
   static final int DETAILS_LOW = 0;
   static final int DETAILS_NORMAL = 1;
   static final int DETAILS_HIGH = 2;
   int m_Details = 1;
   float m_MusicVolume = 0.26F;
   float m_FXVolume = 0.9F;
   float m_fCommentaryVolume = 0.9F;
   int m_Resolution = 1;
   boolean m_bShadows = true;
   int m_nLastPlayerIndex = 0;
   boolean m_bFirstTime = false;

   void SetCurrentSettings() {
      switch (this.m_Resolution) {
         case 0:
            SoccerGame.game.SetResolution(640, 480);
            break;
         case 1:
            SoccerGame.game.SetResolution(800, 600);
            break;
         case 2:
            SoccerGame.game.SetResolution(1024, 768);
      }

      int tq = 0;
      int nShadows = 0;
      switch (this.m_Details) {
         case 0:
            SoccerModule.m_bRenderTreesAndGrass = false;
            SoccerModule.m_bFBLighting = false;
            tq = 2;
            PerformanceSettings.SetCurrQuality(PerformanceSettings._QUALITY_MIN);
            nShadows = 1;
            break;
         case 1:
            SoccerModule.m_bRenderTreesAndGrass = true;
            SoccerModule.m_bFBLighting = false;
            tq = 4;
            PerformanceSettings.SetCurrQuality(PerformanceSettings._QUALITY_MED);
            nShadows = 1;
            break;
         case 2:
            SoccerModule.m_bRenderTreesAndGrass = true;
            SoccerModule.m_bFBLighting = true;
            tq = 5;
            nShadows = 2;
            PerformanceSettings.SetCurrQuality(PerformanceSettings._QUALITY_MAX);
      }

      if (Game._bSafeMode) {
         GameObject.CrashLog("Setting SafeMode\n");
         SoccerGame.game.SetBPP(16);
         SoccerGame.game.SetTextureBPP(16);
         SoccerGame.game.SetTextureFiltering(128);
      } else {
         GameObject.CrashLog("Setting NormalMode\n");
         SoccerGame.game.SetBPP(32);
         SoccerGame.game.SetTextureBPP(32);
         SoccerGame.game.SetTextureFiltering(129);
      }

      if (SoccerGame.m_bDebug) {
         GameObject.CrashLog("Setting TextureQuality " + tq);
      }

      SoccerGame.game.SetTextureQuality(tq);
      SoccerGame.game.SetAudioFXVolume((int)(this.m_FXVolume * 10.0F));
      if (this.m_bShadows) {
         SoccerGame.game.SetShadows(nShadows);
      } else {
         SoccerGame.game.SetShadows(0);
      }

      SoccerGame.game.ApplyVideoSettings();
      SoccerGame.game.ApplyAudioSettings();
   }

   GameSerializeSettings() {
   }

   void Load() {
      this.m_Resolution = this.GetResFromEngine();
      Stream s = new Stream(_FILE_NAME_SETTINGS);
      if (s.OpenStream(1)) {
         if (!this.LoadSettings(s)) {
            if (SoccerGame.m_bDebug) {
               GameObject.CrashLog("Nie udalo sie odczytac ustawien!!!");
            }

            this.m_bFirstTime = true;
            this.SetDefaultSettings();
         }
      } else {
         if (SoccerGame.m_bDebug) {
            GameObject.CrashLog("Nie udalo sie otworzyc pliku ustawien!!!");
         }

         this.m_bFirstTime = true;
         this.SetDefaultSettings();
      }
   }

   void SetDefaultSettings() {
      this.m_Details = -1;
      this.m_MusicVolume = 0.26F;
      this.m_FXVolume = 0.9F;
      this.m_Resolution = this.GetResFromEngine();
      this.m_fCommentaryVolume = 0.9F;
      this.m_bShadows = true;
      this.m_nLastPlayerIndex = 0;
      Logic.SetDefault();
   }

   boolean SaveSettings(Stream s) {
      try {
         s.out.writeInt(10);
         s.out.writeInt(this.m_Details);
         s.out.writeFloat(this.m_MusicVolume);
         s.out.writeFloat(this.m_FXVolume);
         s.out.writeFloat(this.m_fCommentaryVolume);
         s.out.writeInt(this.m_nLastPlayerIndex);
         s.out.writeBoolean(this.m_bShadows);
         Logic.Save(s);
         s.WriteMarker(1005);
         s.out.flush();
         return true;
      } catch (IOException e) {
         GameObject.CrashLog("GameSerializeSettings::SaveSettings() - IOException");
         return false;
      }
   }

   void SetFXVolume(float fVolume) {
      this.m_FXVolume = fVolume;
      SoccerGame.game.SetAudioFXVolume((int)(fVolume * 10.0F));
      SoccerGame.game.ApplyAudioSettings();
   }

   boolean LoadSettings(Stream s) {
      try {
         m_nSaveVersion = s.in.readInt();
         this.m_Details = s.in.readInt();
         this.m_MusicVolume = s.in.readFloat();
         this.m_FXVolume = s.in.readFloat();
         this.m_fCommentaryVolume = s.in.readFloat();
         this.m_nLastPlayerIndex = s.in.readInt();
         this.m_bShadows = s.in.readBoolean();
         if (!Logic.Load(s)) {
            return false;
         }

         GameObject.CrashLog("Logic loaded");
         if (!s.ReadMarker(1005)) {
            return false;
         }
      } catch (IOException e) {
         GameObject.CrashLog("GameSerializeSettings::SaveSettings() - IOException");
      }

      return true;
   }

   boolean IsFirstTime() {
      return this.m_bFirstTime;
   }

   int GetResFromEngine() {
      int nRes = 1;
      int nWidth = GameObject.GetScreenWidth();
      int nHeight = GameObject.GetScreenHeight();
      if (nWidth == 640 && nHeight == 480) {
         nRes = 0;
      }

      if (nWidth == 800 && nHeight == 600) {
         nRes = 1;
      }

      if (nWidth == 1024 && nHeight == 768) {
         nRes = 2;
      }

      return nRes;
   }

   void SetDetailLevel(int nDetails) {
      if (nDetails != this.m_Details) {
         boolean bAudience = false;
         this.m_Details = nDetails;
         if (this.m_Details == 0) {
            bAudience = false;
         } else {
            bAudience = true;
         }

         PlayerSave cPlayer = CoreLogic.GetPlayer();
         if (cPlayer != null) {
            cPlayer.m_bAudienceOn = bAudience;
         } else {
            SoccerModule.m_bRenderPublic = bAudience;
         }
      }
   }

   void Save() {
      SoccerGame.game.SaveVideoSettings("");
      Stream s = new Stream(_FILE_NAME_SETTINGS);
      if (s.OpenStream(0)) {
         if (!this.SaveSettings(s)) {
            GameObject.LogLine("Nie udalo sie zapisac ustawien!!!");
         }
      } else {
         GameObject.LogLine("Nie udalo sie zapisac ustawien!!!");
      }
   }
}
