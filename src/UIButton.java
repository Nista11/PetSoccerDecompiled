public class UIButton extends UIControlObject {
   UITexture m_cCheckedTex = null;
   float m_fCheckedTextureAlpha = 1.0F;
   float m_fCheckedTextAlpha = 1.0F;
   Vector m_vCheckedTxtColor = null;
   UITexture m_cDisabledTex = null;
   float m_fDisabledTextureAlpha = 1.0F;
   float m_fDisabledTextAlpha = 1.0F;
   Vector m_vDisabledTxtColor = null;
   UITexture m_cFocusCheckTex = null;
   float m_fFocusCheckTextureAlpha = 1.0F;
   float m_fFocusCheckTextAlpha = 1.0F;
   Vector m_vHighLigthCheckTxtColor = null;
   boolean m_bCanCheck = false;
   boolean m_bCanCallPress = false;
   boolean m_bChecked = false;
   boolean m_bDisabled = false;
   boolean m_bDoubleClick = false;
   float m_fClickTime = 0.0F;
   float m_fDoubleClickTime = 0.3F;
   boolean m_bCallingPressButton = false;
   float m_fCallPressPeriod = 0.1F;
   boolean m_bMouseLeaveDestroyFocus = true;
   String m_sCheckSound = null;
   boolean m_bPlayCheckSound = false;

   void PressButton() {
      if (this.m_bDoubleClick) {
         this.m_bDoubleClick = false;
      } else {
         this.CallOnUIButton(this);
      }
   }

   void SetFocus(boolean bActive) {
      if (super.m_bActive) {
         if (super.m_bCanFocus && !this.m_bDisabled) {
            super.SetFocus(bActive);
         }
      }
   }

   public void OnTextureChange() {
      if (this.m_bChecked) {
         if (this.m_cCheckedTex != null) {
            this.SetTexture(this.m_cCheckedTex);
         }

         this.SetTextAlpha(this.m_fCheckedTextAlpha);
         if (this.m_vCheckedTxtColor != null) {
            this.SetTextColor(this.m_vCheckedTxtColor.fX, this.m_vCheckedTxtColor.fY, this.m_vCheckedTxtColor.fZ, super.m_fCurTextAlpha);
         }

         this.SetAlpha(this.m_fCheckedTextureAlpha);
      } else if (this.m_bDisabled) {
         if (this.m_cDisabledTex != null) {
            this.SetTexture(this.m_cDisabledTex);
         } else {
            this.SetNoTexture();
         }

         this.SetTextAlpha(this.m_fDisabledTextAlpha);
         if (this.m_vDisabledTxtColor != null) {
            this.SetTextColor(this.m_vDisabledTxtColor.fX, this.m_vDisabledTxtColor.fY, this.m_vDisabledTxtColor.fZ, super.m_fCurTextAlpha);
         }

         this.SetAlpha(this.m_fDisabledTextureAlpha);
      } else {
         this.SetTextAlpha(super.m_fTextAlpha);
         this.SetTextColor(super.m_vTextColor.fX, super.m_vTextColor.fY, super.m_vTextColor.fZ, super.m_fCurTextAlpha);
         super.OnTextureChange();
         this.SetAlpha(super.m_fTextureAlpha);
      }
   }

   void SetCheck(boolean bChecked) {
      if (super.m_bActive) {
         if (bChecked) {
            this.OnCheckSound();
            this.m_bChecked = true;
         } else {
            if (this.m_bCanCheck) {
               this.OnCheckSound();
            }

            this.m_bChecked = false;
         }

         this.OnTextureChange();
      }
   }

   void OnUIButtonDoubleClick(UIButton btnSender) {
      if (super.m_bActive && !this.m_bDisabled) {
         if (!super.m_bEditState) {
            this.Command(this, 1);
         }
      }
   }

   boolean Load(ParseKeyword key) {
      for (ParseKeyword paramKey = key.GetChild(); paramKey != null; paramKey = paramKey.GetNext()) {
         if (paramKey.Equals("TextureChecked")) {
            this.m_cCheckedTex = new UITexture(this);
            this.m_cCheckedTex.m_sFileName = paramKey.GetSParam(0);
            this.m_cCheckedTex.m_rRect = null;
            this.LoadTexture(this.m_cCheckedTex);
         }

         if (paramKey.Equals("TextureCheckedRect")) {
            this.m_cCheckedTex = new UITexture(this);
            this.m_cCheckedTex.m_sFileName = paramKey.GetSParam(0);
            this.m_cCheckedTex
               .SetRect(
                  paramKey.GetFParam(1), paramKey.GetFParam(2), paramKey.GetFParam(3), paramKey.GetFParam(4), paramKey.GetFParam(5), paramKey.GetFParam(6)
               );
            this.LoadTexture(this.m_cCheckedTex);
         }

         if (paramKey.Equals("TextureDisabled")) {
            this.m_cDisabledTex = new UITexture(this);
            this.m_cDisabledTex.m_sFileName = paramKey.GetSParam(0);
            this.m_cDisabledTex.m_rRect = null;
            this.LoadTexture(this.m_cDisabledTex);
         }

         if (paramKey.Equals("TextureDisabledRect")) {
            this.m_cDisabledTex = new UITexture(this);
            this.m_cDisabledTex.m_sFileName = paramKey.GetSParam(0);
            this.m_cDisabledTex
               .SetRect(
                  paramKey.GetFParam(1), paramKey.GetFParam(2), paramKey.GetFParam(3), paramKey.GetFParam(4), paramKey.GetFParam(5), paramKey.GetFParam(6)
               );
            this.LoadTexture(this.m_cDisabledTex);
         }

         if (paramKey.Equals("TextureHightlightCheck")) {
            this.m_cFocusCheckTex = new UITexture(this);
            this.m_cFocusCheckTex.m_sFileName = paramKey.GetSParam(0);
            this.m_cFocusCheckTex.m_rRect = null;
            this.LoadTexture(this.m_cFocusCheckTex);
         }

         if (paramKey.Equals("TextureHightlightCheckRect")) {
            this.m_cFocusCheckTex = new UITexture(this);
            this.m_cFocusCheckTex.m_sFileName = paramKey.GetSParam(0);
            this.m_cFocusCheckTex
               .SetRect(
                  paramKey.GetFParam(1), paramKey.GetFParam(2), paramKey.GetFParam(3), paramKey.GetFParam(4), paramKey.GetFParam(5), paramKey.GetFParam(6)
               );
            this.LoadTexture(this.m_cFocusCheckTex);
         }

         if (paramKey.Equals("TextDisableColor")) {
            float r = paramKey.GetFParam(0);
            float g = paramKey.GetFParam(1);
            float b = paramKey.GetFParam(2);
            this.m_vDisabledTxtColor = new Vector(r, g, b);
         }

         if (paramKey.Equals("TextCheckedColor")) {
            float r = paramKey.GetFParam(0);
            float g = paramKey.GetFParam(1);
            float b = paramKey.GetFParam(2);
            this.m_vCheckedTxtColor = new Vector(r, g, b);
         }

         if (paramKey.Equals("TextHighLightColor")) {
            float r = paramKey.GetFParam(0);
            float g = paramKey.GetFParam(1);
            float b = paramKey.GetFParam(2);
            super.m_vHighLigthTxtColor = new Vector(r, g, b);
         }

         if (paramKey.Equals("TextHighLightCheckColor")) {
            float r = paramKey.GetFParam(0);
            float g = paramKey.GetFParam(1);
            float b = paramKey.GetFParam(2);
            this.m_vHighLigthCheckTxtColor = new Vector(r, g, b);
         }

         if (paramKey.Equals("TextureCheckedAlpha")) {
            this.SetCheckedTextureAlpha(paramKey.GetFParam(0));
         }

         if (paramKey.Equals("TextCheckedAlpha")) {
            this.SetCheckedTextAlpha(paramKey.GetFParam(0));
         }

         if (paramKey.Equals("TextureDisabledAlpha")) {
            this.SetDisabledTextureAlpha(paramKey.GetFParam(0));
         }

         if (paramKey.Equals("TextDisabledAlpha")) {
            this.SetDisabledTextAlpha(paramKey.GetFParam(0));
         }

         if (paramKey.Equals("TextureFocusCheckAlpha")) {
            this.SetFocusCheckTextureAlpha(paramKey.GetFParam(0));
         }

         if (paramKey.Equals("TextFocusCheckAlpha")) {
            this.SetFocusCheckTextAlpha(paramKey.GetFParam(0));
         }

         if (paramKey.Equals("Checked")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.m_bChecked = true;
            }

            if (nVal == 0) {
               this.m_bChecked = false;
            }
         }

         if (paramKey.Equals("Disabled")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.m_bDisabled = true;
            }

            if (nVal == 0) {
               this.m_bDisabled = false;
            }
         }

         if (paramKey.Equals("DoubleClickTime")) {
            this.m_fDoubleClickTime = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("CallPressPeriod")) {
            this.m_fCallPressPeriod = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("DoubleClick")) {
            this.m_fDoubleClickTime = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("MouseLeaveDestroyFocus")) {
            if (paramKey.GetIParam(0) == 1) {
               this.m_bMouseLeaveDestroyFocus = true;
            } else {
               this.m_bMouseLeaveDestroyFocus = false;
            }
         }

         if (paramKey.Equals("CanCheck")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.m_bCanCheck = true;
            }

            if (nVal == 0) {
               this.m_bCanCheck = false;
            }
         }

         if (paramKey.Equals("CanCallPress")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.m_bCanCallPress = true;
            }

            if (nVal == 0) {
               this.m_bCanCallPress = false;
            }
         }

         if (paramKey.Equals("CheckSound")) {
            this.m_sCheckSound = paramKey.GetSParam(0);
         }
      }

      super.Load(key);
      return true;
   }

   void SetDisabled(boolean bDisabled) {
      if (super.m_bActive) {
         if (this.m_bDisabled != bDisabled) {
            this.m_bDisabled = bDisabled;
            this.OnTextureChange();
            if (bDisabled) {
               this.SetState("Disabled");
            } else {
               this.SetState("Idle");
            }
         }
      }
   }

   public void OnFocusSound() {
      if (!this.m_bDisabled) {
         if (super.m_bFocus && super.m_bPlayFocusSound && super.m_sFocusSound != null) {
            this.PlaySound(super.m_sFocusSound);
         }

         super.m_bPlayFocusSound = false;
      }
   }

   void ButtonPushed(UIButton btnSender) {
      float fPrevTime = this.m_fClickTime;
      this.m_fClickTime = this.GetTime();
      if (btnSender == null) {
         btnSender = this;
      }

      if (this.m_fClickTime - fPrevTime < this.m_fDoubleClickTime) {
         this.m_bDoubleClick = true;
         this.CallOnUIButtonDoubleClick(btnSender);
         this.m_fClickTime = 0.0F;
      } else {
         this.CallOnUIButton(btnSender);
      }
   }

   void ReleaseTexture(UITexture cTex) {
      if (cTex == this.m_cCheckedTex) {
         this.m_cCheckedTex = null;
      }

      if (cTex == this.m_cDisabledTex) {
         this.m_cDisabledTex = null;
      }

      if (cTex == this.m_cFocusCheckTex) {
         this.m_cFocusCheckTex = null;
      }

      super.ReleaseTexture(cTex);
   }

   void SetCheckedTextureAlpha(float fTextureAlpha) {
      this.m_fCheckedTextureAlpha = fTextureAlpha;
   }

   void SetCheckedTextAlpha(float fTextAlpha) {
      this.m_fCheckedTextAlpha = fTextAlpha;
   }

   void SetDisabledTextureAlpha(float fTextureAlpha) {
      this.m_fDisabledTextureAlpha = fTextureAlpha;
   }

   void SetDisabledTextAlpha(float fTextAlpha) {
      this.m_fDisabledTextAlpha = fTextAlpha;
   }

   void OnMouseLeave(float fMouseX, float fMouseY) {
      if (super.m_bActive && !this.m_bDisabled) {
         if (super.m_bEditState) {
            super.OnMouseLeave(fMouseX, fMouseY);
         } else if (!this.m_bDisabled) {
            if (this.m_bMouseLeaveDestroyFocus) {
               this.SetFocus(false);
            }

            this.SetState("Idle");
         }
      }
   }

   void OnUIButton(UIButton btnSender) {
      if (super.m_bActive && !this.m_bDisabled) {
         if (!super.m_bEditState) {
            this.Command(this, 0);
         }
      }
   }

   void Copy(UIWindow cWndDest, UIWindow cWndSrc) {
      UIButton cDest = (UIButton)cWndDest;
      UIButton cSrc = (UIButton)cWndSrc;
      super.Copy(cDest, cSrc);
      if (cSrc.m_cCheckedTex != null) {
         cDest.m_cCheckedTex = new UITexture(cDest);
         cDest.m_cCheckedTex.CopyTexture(cSrc.m_cCheckedTex);
      } else {
         cDest.m_cCheckedTex = null;
      }

      if (cSrc.m_vCheckedTxtColor != null) {
         cDest.m_vCheckedTxtColor = new Vector(cSrc.m_vCheckedTxtColor);
      } else {
         cDest.m_vCheckedTxtColor = null;
      }

      if (cSrc.m_cDisabledTex != null) {
         cDest.m_cDisabledTex = new UITexture(this);
         cDest.m_cDisabledTex.CopyTexture(cSrc.m_cDisabledTex);
      } else {
         cDest.m_cDisabledTex = null;
      }

      if (cSrc.m_vDisabledTxtColor != null) {
         cDest.m_vDisabledTxtColor = new Vector(cSrc.m_vDisabledTxtColor);
      } else {
         cDest.m_vDisabledTxtColor = null;
      }

      if (cSrc.m_cFocusCheckTex != null) {
         cDest.m_cFocusCheckTex = new UITexture(cDest);
         cDest.m_cFocusCheckTex.CopyTexture(cSrc.m_cFocusCheckTex);
      } else {
         cDest.m_cFocusCheckTex = null;
      }

      if (cSrc.m_vHighLigthCheckTxtColor != null) {
         cDest.m_vHighLigthCheckTxtColor = new Vector(cSrc.m_vHighLigthCheckTxtColor);
      } else {
         cDest.m_vHighLigthCheckTxtColor = null;
      }

      cDest.SetCheckedTextureAlpha(cSrc.m_fCheckedTextureAlpha);
      cDest.SetCheckedTextAlpha(cSrc.m_fCheckedTextureAlpha);
      cDest.SetDisabledTextureAlpha(cSrc.m_fDisabledTextureAlpha);
      cDest.SetDisabledTextAlpha(cSrc.m_fDisabledTextAlpha);
      cDest.SetFocusCheckTextureAlpha(cSrc.m_fFocusCheckTextureAlpha);
      cDest.SetFocusCheckTextAlpha(cSrc.m_fFocusCheckTextAlpha);
      cDest.m_bCanFocus = cSrc.m_bCanFocus;
      cDest.m_bCanCheck = cSrc.m_bCanCheck;
      cDest.m_bCanCallPress = cSrc.m_bCanCallPress;
      cDest.m_bChecked = cSrc.m_bChecked;
      cDest.m_bDisabled = cSrc.m_bDisabled;
      cDest.m_bDoubleClick = cSrc.m_bDoubleClick;
      cDest.m_fClickTime = cSrc.m_fClickTime;
      cDest.m_fDoubleClickTime = cSrc.m_fDoubleClickTime;
      cDest.m_fCallPressPeriod = cSrc.m_fCallPressPeriod;
      cDest.m_bMouseLeaveDestroyFocus = cSrc.m_bMouseLeaveDestroyFocus;
      cDest.m_sCheckSound = cSrc.m_sCheckSound;
   }

   boolean GetCheck() {
      return this.m_bChecked;
   }

   public void OnInit() {
      super.OnInit();
      this.SetState("Idle");
   }

   UIWindow GetSupervisor() {
      return super.m_cSupervisor;
   }

   public void SetTextColor(float r, float g, float b, float a) {
      super.SetTextColor(r, g, b, a);
   }

   void SetFocusCheckTextureAlpha(float fTextureAlpha) {
      this.m_fFocusCheckTextureAlpha = fTextureAlpha;
   }

   void SetFocusCheckTextAlpha(float fTextAlpha) {
      this.m_fFocusCheckTextAlpha = fTextAlpha;
   }

   public void OnFocusDisplay() {
      if (!this.m_bDisabled) {
         if (this.m_bChecked) {
            if (super.m_bFocus) {
               if (this.m_cFocusCheckTex != null) {
                  this.SetTexture(this.m_cFocusCheckTex);
               } else if (super.m_cFocusTexture != null) {
                  this.SetTexture(super.m_cFocusTexture);
               } else {
                  this.SetNoTexture();
               }

               this.SetTextAlpha(this.m_fFocusCheckTextAlpha);
               if (this.m_vHighLigthCheckTxtColor != null) {
                  this.SetTextColor(
                     this.m_vHighLigthCheckTxtColor.fX, this.m_vHighLigthCheckTxtColor.fY, this.m_vHighLigthCheckTxtColor.fZ, super.m_fCurTextAlpha
                  );
               } else if (super.m_vHighLigthTxtColor != null) {
                  this.SetTextColor(super.m_vHighLigthTxtColor.fX, super.m_vHighLigthTxtColor.fY, super.m_vHighLigthTxtColor.fZ, super.m_fCurTextAlpha);
               }

               this.SetAlpha(this.m_fFocusCheckTextureAlpha);
            } else {
               super.m_bFocus = false;
               this.OnTextureChange();
               this.SetAlpha(this.m_fCheckedTextureAlpha);
            }
         } else {
            super.OnFocusDisplay();
         }
      }
   }

   void OnMouseEnter(float fMouseX, float fMouseY) {
      if (super.m_bActive && !this.m_bDisabled) {
         if (super.m_bEditState) {
            super.OnMouseEnter(fMouseX, fMouseY);
         } else if (!this.m_bDisabled) {
            if (!super.m_bFocus) {
               super.m_bPlayFocusSound = true;
               this.SetFocus(true);
            }
         }
      }
   }

   public void ReleaseTextures() {
      super.ReleaseTextures();
      if (this.m_cCheckedTex != null) {
         this.ReleaseTexture(this.m_cCheckedTex);
      }

      if (this.m_cDisabledTex != null) {
         this.ReleaseTexture(this.m_cDisabledTex);
      }

      if (this.m_cFocusCheckTex != null) {
         this.ReleaseTexture(this.m_cFocusCheckTex);
      }
   }

   void OnCreate() {
      this.ProcessMouse(true);
      this.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_MIDDLE);
      super.OnCreate();
   }

   void OnCheckSound() {
      if (this.m_bPlayCheckSound && this.m_sCheckSound != null) {
         this.PlaySound(this.m_sCheckSound);
      }

      this.m_bPlayCheckSound = false;
   }

   void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
      if (!super.m_bFocus) {
         super.m_bPlayFocusSound = true;
         this.SetFocus(true);
      }
   }

   public void OnFrame() {
      if (super.m_bInited) {
         super.OnFrame();
      }
   }

   public class Disabled extends State {
      void OnMouseLeave(float fMouseX, float fMouseY) {
      }

      public void OnEnter() {
      }

      void OnLBDown(float fMouseX, float fMouseY) {
      }

      void OnRBDown(float fMouseX, float fMouseY) {
      }

      void OnMouseEnter(float fMouseX, float fMouseY) {
      }

      void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
      }
   }

   public class Idle extends State {
      void OnKeyPressed(int nKey, char nAsci) {
         if (m_bActive && !m_bDisabled) {
            if (!m_bEditState) {
               if (m_bFocus) {
                  if (nKey == 28) {
                     this.OnLBDown(0.0F, 0.0F);
                  }
               }
            }
         }
      }

      void OnLBUp(float fMouseX, float fMouseY) {
         GameObject.LogLine(this + " OnLbUp:Idle");
         if (m_bActive && !m_bDisabled) {
            if (CanProcessMouse()) {
               ButtonPushed(UIButton.this);
               if (m_bCanFocus) {
                  m_bFocus = false;
                  SetFocus(true);
               } else {
                  OnTextureChange();
               }
            }
         }
      }

      public void OnEnter() {
         if (m_bActive) {
            if (m_bCanCallPress) {
               if (m_bCallingPressButton) {
                  DisableCallMethod("PressButton");
               }

               m_bCallingPressButton = false;
            }
         }
      }

      void OnLBDown(float fMouseX, float fMouseY) {
         GameObject.LogLine(this + " OnLbDown:Idle");
         if (m_bActive && !m_bDisabled) {
            if (CanProcessMouse()) {
               SetState("LMBDown");
            }
         }
      }
   }

   public class LMBDown extends State {
      float fLastOnButtonTime;

      void OnKeyReleased(int nKey, char nAsci) {
         if (m_bActive && !m_bDisabled) {
            if (!m_bEditState) {
               if (m_bFocus) {
                  if (nKey == 28) {
                     this.OnLBUp(0.0F, 0.0F);
                  }
               }
            }
         }
      }

      void OnLBUp(float fMouseX, float fMouseY) {
         if (m_bActive) {
            if (CanProcessMouse()) {
               ButtonPushed(UIButton.this);
               if (m_bChecked && !m_bCanCheck) {
                  SetCheck(false);
               }

               if (m_bCanFocus) {
                  m_bFocus = false;
                  SetFocus(true);
               } else {
                  OnTextureChange();
               }

               SetState("Idle");
            }
         }
      }

      void OnMouseLeave(float fMouseX, float fMouseY) {
         if (m_bActive) {
            if (m_bChecked && !m_bCanCheck) {
               SetCheck(false);
            }

            if (m_bMouseLeaveDestroyFocus) {
               SetFocus(false);
            } else {
               m_bFocus = false;
               SetFocus(true);
            }

            SetState("Idle");
         }
      }

      public void OnEnter() {
         GameObject.LogLine(this + " Set LBDown State ");
         if (CanProcessMouse()) {
            if (m_bCanCheck) {
               if (m_bChecked) {
                  m_bPlayCheckSound = true;
                  SetCheck(false);
               } else {
                  m_bPlayCheckSound = true;
                  SetCheck(true);
               }
            } else {
               m_bPlayCheckSound = true;
               SetCheck(true);
            }

            if (m_bCanCallPress) {
               CallMethodEvery("PressButton", m_fCallPressPeriod);
               m_bCallingPressButton = true;
            }
         }
      }

      void OnMouseEnter(float fMouseX, float fMouseY) {
         if (m_bActive) {
            if (!m_bFocus) {
               m_bPlayFocusSound = true;
               SetFocus(true);
            }

            SetState("Idle");
         }
      }
   }
}
