public class HudInfo extends UIWindow {
   UIStatic cScore = null;
   UIStatic cNameLeft = null;
   UIStatic cNameRight = null;
   UIWindow cLogoLeft = null;
   UIWindow cLogoRight = null;
   float m_fHideShowTime = 0.5F;
   float m_fStayTime = 5.0F;
   static int m_nShowPeriod = 25;
   float m_fPosYHidden = 0.0F;
   float m_fPosYShown = 0.0F;
   float m_fDestPosY = 0.0F;
   float m_fCurPosY = 0.0F;
   static final int _FADE_NONE = 0;
   static final int _FADE_OUT = 1;
   static final int _FADE_IN = 2;
   static final int _SLIDE_IN = 3;
   static final int _SLIDE_OUT = 4;
   int m_nFadeMode = 0;
   float m_fNowTime = 0.0F;
   float m_fFrameTime = 0.0F;
   float m_fLastUpdateTime = 0.0F;
   float m_FadeCurrentAlpha = 1.0F;

   void Update(int nLeft, int nRight) {
      this.cScore.SetText(nLeft + " : " + nRight);
   }

   boolean Slide(float destPosY, float speed, float dtime) {
      boolean ret = false;
      this.m_fCurPosY += speed * dtime;
      if (speed <= 0.0F) {
         if (this.m_fCurPosY <= destPosY) {
            this.m_fCurPosY = destPosY;
            ret = true;
            this.m_nFadeMode = 0;
            this.DisableCallMethod("StartSlideOut");
            this.CallMethodIn("StartSlideOut", this.m_fStayTime);
         }
      } else if (this.m_fCurPosY >= destPosY) {
         this.m_fCurPosY = destPosY;
         ret = true;
         this.m_nFadeMode = 0;
      }

      Vector vCurPos = this.GetPos();
      vCurPos.fY = this.m_fCurPosY;
      this.SetPos(vCurPos);
      return ret;
   }

   void StartFadeOut() {
      this.m_FadeCurrentAlpha = 1.0F;
      this.SetAlpha(this.m_FadeCurrentAlpha);
      this.m_nFadeMode = 1;
   }

   void StartSlideOut() {
      this.m_nFadeMode = 4;
      this.m_fDestPosY = GameObject.GetScreenHeight();
      this.m_fCurPosY = this.GetPos().fY;
   }

   public void Hide() {
      this.StartSlideOut();
   }

   void StartFadeIn() {
      this.m_FadeCurrentAlpha = 0.0F;
      this.SetAlpha(this.m_FadeCurrentAlpha);
      this.m_nFadeMode = 2;
   }

   void StartSlideIn() {
      this.m_nFadeMode = 3;
      this.m_fDestPosY = GameObject.GetScreenHeight() - this.GetSize().fY;
      this.m_fCurPosY = this.GetPos().fY;
      this.DisableCallMethod("StartSlideOut");
   }

   public void Show() {
      super.Show();
      if (this.cNameLeft != null) {
         this.cNameLeft.Show();
      }

      if (this.cNameRight != null) {
         this.cNameRight.Show();
      }

      if (this.cLogoLeft != null) {
         this.cLogoLeft.Show();
      }

      if (this.cLogoRight != null) {
         this.cLogoRight.Show();
      }

      if (this.cScore != null) {
         this.cScore.Show();
      }

      this.StartSlideIn();
   }

   void Init() {
      this.cScore = (UIStatic)this.GetElem("ID_INFO_SCORE");
      if (this.cScore == null) {
         GameObject.CrashLog("[Error]HudInfo.Init() brak elementu ID_INFO_SCORE\n");
      } else {
         this.cScore.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_MIDDLE);
      }

      this.cNameLeft = (UIStatic)this.GetElem("ID_INFO_LEFT");
      if (this.cNameLeft == null) {
         GameObject.CrashLog("[Error]HudInfo.Init() brak elementu ID_INFO_LEFT\n");
      } else {
         this.cNameLeft.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_MIDDLE);
      }

      this.cNameRight = (UIStatic)this.GetElem("ID_INFO_RIGHT");
      if (this.cNameRight == null) {
         GameObject.CrashLog("[Error]HudInfo.Init() brak elementu ID_INFO_RIGHT\n");
      } else {
         this.cNameRight.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_MIDDLE);
      }

      this.cLogoLeft = this.GetElem("ID_INFO_LEFT_LOGO");
      if (this.cLogoLeft == null) {
         GameObject.CrashLog("[Error]HudInfo.Init() brak elementu ID_INFO_LEFT_LOGO\n");
      }

      this.cLogoRight = this.GetElem("ID_INFO_RIGHT_LOGO");
      if (this.cLogoRight == null) {
         GameObject.CrashLog("[Error]HudInfo.Init() brak elementu ID_INFO_RIGHT_LOGO\n");
      }

      this.Update(0, 0);
      this.m_fCurPosY = this.GetPos().fY;
   }

   public void delete() {
      this.cLogoLeft = null;
      this.cLogoRight = null;
      this.cNameLeft = null;
      this.cNameRight = null;
      this.cScore = null;
      super.delete();
   }

   void SetTeams(String sNameLeft, UITexture cTextureLeft, String sNameRight, UITexture cTextureRight) {
      this.cNameLeft.SetText(sNameLeft);
      this.cNameRight.SetText(sNameRight);
      if (this.cLogoLeft.m_cCurTexture != null) {
         this.cLogoLeft.ReleaseTexture(this.cLogoLeft.m_cCurTexture.m_nId);
         this.cLogoLeft.m_cCurTexture.m_nId = 0;
      }

      cTextureLeft.m_nId = this.cLogoLeft.AddTexture(cTextureLeft.m_sFileName);
      cTextureLeft.m_cWindow = this.cLogoLeft;
      this.cLogoLeft.SetTexture(cTextureLeft);
      if (this.cLogoRight.m_cCurTexture != null) {
         this.cLogoRight.ReleaseTexture(this.cLogoRight.m_cCurTexture.m_nId);
         this.cLogoRight.m_cCurTexture.m_nId = 0;
      }

      cTextureRight.m_nId = this.cLogoRight.AddTexture(cTextureRight.m_sFileName);
      cTextureRight.m_cWindow = this.cLogoRight;
      this.cLogoRight.SetTexture(cTextureRight);
   }

   boolean Fade(float dest, float speed, float dtime) {
      boolean ret = false;
      this.m_FadeCurrentAlpha += speed * dtime;
      if (speed >= 0.0F) {
         if (this.m_FadeCurrentAlpha >= dest) {
            this.m_FadeCurrentAlpha = dest;
            ret = true;
            this.m_nFadeMode = 0;
         }
      } else if (this.m_FadeCurrentAlpha <= dest) {
         this.m_FadeCurrentAlpha = dest;
         ret = true;
         this.m_nFadeMode = 0;
      }

      this.SetAlpha(this.m_FadeCurrentAlpha);
      return ret;
   }

   public void SetAlpha(float fAlpha) {
      super.SetAlpha(fAlpha);
      if (this.cNameLeft != null) {
         this.cNameLeft.SetAlpha(fAlpha);
         this.cNameLeft.SetTextAlpha(fAlpha);
         this.cNameRight.SetAlpha(fAlpha);
         this.cNameRight.SetTextAlpha(fAlpha);
         this.cLogoLeft.SetAlpha(fAlpha);
         this.cLogoRight.SetAlpha(fAlpha);
         this.cScore.SetAlpha(fAlpha);
         this.cScore.SetTextAlpha(fAlpha);
      }
   }

   public void OnFrame() {
      super.OnFrame();
      this.m_fNowTime = this.GetTime();
      this.m_fFrameTime = this.m_fNowTime - this.m_fLastUpdateTime;
      switch (this.m_nFadeMode) {
         case 0:
         default:
            break;
         case 1:
            this.Fade(0.0F, -1.0F / this.m_fHideShowTime, this.m_fFrameTime);
            break;
         case 2:
            this.Fade(1.0F, 1.0F / this.m_fHideShowTime, this.m_fFrameTime);
            break;
         case 3:
            this.Slide(this.m_fDestPosY, -this.GetSize().fY / this.m_fHideShowTime, this.m_fFrameTime);
            break;
         case 4:
            this.Slide(this.m_fDestPosY, this.GetSize().fY / this.m_fHideShowTime, this.m_fFrameTime);
      }

      this.m_fLastUpdateTime = this.m_fNowTime;
   }
}
