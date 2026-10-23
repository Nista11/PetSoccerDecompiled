public class UIMenuButtonFlying extends UIMenuButton {
   Spring cSpringX = null;
   Spring cSpringY = null;
   Vector vDefAttenuation = new Vector(0.94F, 0.96F, 0.0F);
   Vector vDefAttenuationFocus = new Vector(1.0F, 0.96F, 0.0F);
   Vector vDefAttenuationFocusY = new Vector(0.98F, 0.0F, 0.0F);
   float fLastTime = 0.0F;
   Vector vPosition = null;
   static final int _SLIDE_NONE = 0;
   static final int _SLIDE_IN = 1;
   int m_nSlideMode = 0;
   boolean m_bShowing = false;
   float m_fSlideInTime = 0.1F;
   float m_fDestPosX = 0.0F;
   float m_fCurPosX = 0.0F;
   float m_fSlideSpeed = 0.0F;
   float m_fFrameTime = 0.0F;
   float m_fSlideInDelay = 0.0F;
   boolean m_bHidden = true;
   float fMinVelocity = 0.1F;
   float fMul = 1.75F;
   Vector vSpringForce = new Vector();
   float fForcePeriod = 0.35F;
   boolean m_bFocusPrev = false;
   float fYMin = 30.0F;
   float fYMax = 40.0F;
   float fXMin = 50.0F;
   float fXMax = 75.0F;
   Vector vPrevSize = null;
   Vector vPrevPos = null;
   Vector vPrevRelPos = null;

   public void SetFocus(boolean bFocus) {
      if (this.CanProcessMouse()) {
         super.SetFocus(bFocus);
         UIControlObject cSup = super.m_cSupervisor;

         while (!(cSup instanceof UserInterface)) {
            cSup = cSup.m_cSupervisor;
         }

         if (this.m_bFocusPrev != super.m_bFocus && (cSup instanceof MenuMain || cSup instanceof MenuOptions)) {
            if (super.m_bFocus) {
               cSup.OnUINotify(this, 0);
            } else {
               cSup.OnUINotify(this, 1);
            }
         }

         this.m_bFocusPrev = super.m_bFocus;
      }
   }

   public void SetSize(Vector vSize) {
      if (this.vPrevSize == null) {
         this.vPrevSize = vSize;
      } else {
         if (this.vPrevSize.IsEqual(vSize)) {
            return;
         }

         this.vPrevSize = vSize;
      }

      super.SetSize(vSize);
   }

   public void SetCheck(boolean bCheck) {
      super.SetCheck(bCheck);
      this.cSpringX.Reset();
      this.cSpringY.Reset();
   }

   void OnKeyPressed(int nKey, char nAsci) {
   }

   boolean Slide(float destPosX, float speed, float dtime) {
      boolean ret = false;
      this.m_fCurPosX += speed * dtime;
      if (speed >= 0.0F) {
         if (this.m_fCurPosX >= destPosX) {
            this.m_fCurPosX = destPosX;
            ret = true;
            this.m_nSlideMode = 0;
         }
      } else if (this.m_fCurPosX <= destPosX) {
         this.m_fCurPosX = destPosX;
         ret = true;
         this.m_nSlideMode = 0;
      }

      Vector vCurPos = this.GetPos();
      vCurPos.fX = this.m_fCurPosX;
      this.SetPos(vCurPos);
      return ret;
   }

   public void SetDisabled(boolean bDisabled) {
      this.SetFocus(false);
      super.SetDisabled(bDisabled);
   }

   public void SetPos(Vector vPos) {
      if (this.vPrevPos == null) {
         this.vPrevPos = vPos;
      } else {
         if (this.vPrevPos.IsEqual(vPos)) {
            return;
         }

         this.vPrevPos = vPos;
      }

      super.SetPos(vPos);
   }

   void SlideIn() {
      this.m_bShowing = true;
      this.SetFocus(false);
      this.m_fDestPosX = this.GetRealByParentX();
      if (this.m_fDestPosX + this.GetSize().fX / 2.0F <= GameObject.GetScreenWidth() / 2.0F) {
         this.m_fCurPosX = -this.GetSize().fX;
         this.m_fSlideSpeed = (this.m_fDestPosX - this.m_fCurPosX) / this.m_fSlideInTime;
      } else {
         this.m_fCurPosX = GameObject.GetScreenWidth();
         this.m_fSlideSpeed = (this.m_fDestPosX - this.m_fCurPosX) / this.m_fSlideInTime;
      }

      this.SetPos(new Vector(this.m_fCurPosX, this.GetPos().fY, 0.0F));
   }

   void ApplySpringRandomForce(boolean bSpringX) {
      if (bSpringX) {
         float fX = SoccerGame.GetRandom(this.fXMin, this.fXMax);
         if (GameObject.RandomFloat(1.0F) <= 0.5F) {
            fX *= -1.0F;
         }

         this.cSpringX.SetVelocity(new Vector(fX, 0.0F, 0.0F));
      } else {
         float fY = SoccerGame.GetRandom(this.fYMin, this.fYMax);
         if (GameObject.RandomFloat(1.0F) <= 0.5F) {
            fY *= -1.0F;
         }

         this.cSpringY.SetVelocity(new Vector(fY, 0.0F, 0.0F));
      }
   }

   public void SetRelativePos(Vector vRelPos) {
      if (this.vPrevRelPos == null) {
         this.vPrevRelPos = vRelPos;
      } else {
         if (this.vPrevRelPos.IsEqual(vRelPos)) {
            return;
         }

         this.vPrevRelPos = vRelPos;
      }

      super.SetRelativePos(vRelPos);
   }

   public void DisplayText(String s) {
      super.DisplayText(s);
      this.vPosition = this.GetTextPos();
      if (this.vPosition != null) {
         Vector vDev = this.GetFlyingTextPos();
         this.SetTextPos(this.vPosition.fX + vDev.fX, this.vPosition.fY + vDev.fY);
      }
   }

   public void OnFocusControl() {
      super.OnFocusControl();
   }

   void StartSlideIn() {
      this.m_nSlideMode = 1;
      this.fLastTime = GameObject.GetAbsoluteTime();
      this.PlaySound("Button_fly.wav");
   }

   public void OnFocusDisplay() {
      if (super.m_bFocus) {
         this.fLastTime = GameObject.GetAbsoluteTime();
         this.cSpringX.SetAttenuation(this.vDefAttenuationFocus);
         this.cSpringY.SetAttenuation(this.vDefAttenuationFocusY);
         this.ApplySpringRandomForce(true);
         this.ApplySpringRandomForce(false);
      } else {
         this.fLastTime = GameObject.GetAbsoluteTime();
         this.cSpringX.SetAttenuation(this.vDefAttenuation);
         this.cSpringY.SetAttenuation(this.vDefAttenuation);
      }

      super.OnFocusDisplay();
   }

   boolean CanProcessMouse() {
      return !super.m_bActive ? false : this.CanProcessCapturedMouse();
   }

   public void OnCreate() {
      super.OnCreate();
      this.cSpringX = new Spring();
      this.cSpringX.SetAttenuation(this.vDefAttenuation);
      this.cSpringX.SetForceFactor(new Vector(130.0F, 130.0F, 0.0F));
      this.cSpringY = new Spring();
      this.cSpringY.SetAttenuation(this.vDefAttenuation);
      this.cSpringY.SetForceFactor(new Vector(130.0F, 130.0F, 0.0F));
   }

   Vector GetFlyingTextPos() {
      Vector vRes = new Vector();
      vRes.fX = this.cSpringX.GetPosition().fX;
      vRes.fY = this.cSpringY.GetPosition().fX;
      return vRes;
   }

   public void OnFrame() {
      this.m_fFrameTime = GameObject.GetAbsoluteTime() - this.fLastTime;
      if (!this.IsVisible()) {
         this.m_bHidden = true;
      } else {
         if (this.m_bHidden) {
            this.m_bHidden = false;
            this.fLastTime = GameObject.GetAbsoluteTime();
         }

         this.cSpringX.Calculate(this.m_fFrameTime);
         this.cSpringY.Calculate(this.m_fFrameTime);
         if (this.vPosition != null) {
            Vector vDev = this.GetFlyingTextPos();
            if (super.m_bFocus && !super.m_bChecked) {
               if (this.cSpringX.GetVelocity().Len() < this.fMinVelocity) {
                  this.ApplySpringRandomForce(true);
               }

               if (this.cSpringY.GetVelocity().Len() < this.fMinVelocity) {
                  this.ApplySpringRandomForce(false);
               }
            }

            this.SetTextPos(this.vPosition.fX + vDev.fX * this.fMul, this.vPosition.fY + vDev.fY * this.fMul);
            this.SetTextPosFlags(super.m_nTextPosFlags);
         }
      }

      super.OnFrame();
      if (this.m_bShowing) {
         this.DisableCallMethod("StartSlideIn");
         if (this.m_fSlideInDelay != 0.0F) {
            this.CallMethodIn("StartSlideIn", this.m_fSlideInDelay);
         } else {
            this.StartSlideIn();
         }

         this.m_bShowing = false;
      }

      switch (this.m_nSlideMode) {
         case 1:
            this.Slide(this.m_fDestPosX, this.m_fSlideSpeed, this.m_fFrameTime);
         case 0:
         default:
            this.fLastTime = GameObject.GetAbsoluteTime();
      }
   }
}
