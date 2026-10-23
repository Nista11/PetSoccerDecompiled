class Button extends Window {
   int nBtnType;
   int nBtnState = 256;
   int nUncheckedTex = 0;
   int nCheckedTex = 0;
   int nDisabledTex = 0;
   int nHighlightedTex = 0;
   Rect rUncheckedTex = new Rect();
   Rect rCheckedTex = new Rect();
   Rect rDisabledTex = new Rect();
   Rect rHighlightedTex = new Rect();
   int nID;
   int nIDExtra;
   boolean bCallingPressButton = false;
   String sText = "";
   String sTextExtra = "";
   boolean bMouseInside = false;
   boolean bDoubleClick = false;
   float fClickTime = 0.0F;

   void SetText(String sNewText) {
      this.sText = sNewText;
   }

   void SetCheck(boolean bCheck) {
      if ((this.nBtnState & 2048) != 2048) {
         if (bCheck) {
            if (this.nCheckedTex != 0) {
               this.SetTexture(this.nCheckedTex, this.rCheckedTex);
            }

            this.nBtnState = 512;
         } else {
            if (this.nUncheckedTex != 0) {
               this.SetTexture(this.nUncheckedTex, this.rUncheckedTex);
            }

            this.nBtnState = 256;
         }
      }
   }

   void ButtonPushedRB(Button btnSender) {
      if (btnSender == null) {
         btnSender = this;
      }

      this.CallOnButtonRB(btnSender);
   }

   void ButtonPushed(Button btnSender) {
      float fDblClckTime = 0.3F;
      float fPrevTime = this.fClickTime;
      this.fClickTime = this.GetTime();
      if (btnSender == null) {
         btnSender = this;
      }

      if (this.fClickTime - fPrevTime < fDblClckTime) {
         this.bDoubleClick = true;
         this.CallOnButtonDoubleClick(btnSender);
         this.fClickTime = 0.0F;
      } else {
         this.CallOnButton(btnSender);
      }
   }

   void OnRBUp(float fMouseX, float fMouseY) {
   }

   void OnMouseLeave(float fMouseX, float fMouseY) {
      this.bMouseInside = false;
      super.OnMouseLeave(fMouseX, fMouseY);
      if ((this.nBtnState & 2048) != 2048) {
         if ((this.nBtnState & 1024) == 1024) {
            this.SetHighlight(false, true);
            this.nBtnState &= -1025;
            if (this.nBtnType == 1 || this.nBtnType == 64) {
               this.SetCheck(false);
            }
         } else {
            this.SetHighlight(false, true);
         }
      }
   }

   void Enable(boolean bEnable) {
      if (bEnable) {
         this.nBtnState &= -2049;
         this.SetCheck((this.nBtnState & 512) == 512);
         this.SetState("Idle");
      } else {
         this.nBtnState |= 2048;
         if (this.nDisabledTex != 0) {
            this.SetTexture(this.nDisabledTex, this.rDisabledTex);
         }

         this.SetState("Disabled");
      }
   }

   String GetText() {
      return this.sText;
   }

   boolean GetCheck() {
      return (this.nBtnState & 512) == 512;
   }

   void SetHighlight(boolean bHighlight, boolean bNotify) {
      if ((this.nBtnState & 2048) != 2048) {
         if (this.nBtnType != 8 && this.nBtnType != 4) {
            if (bHighlight) {
               if ((this.nBtnState & 4096) == 0) {
                  this.nBtnState |= 4096;
                  if (this.nHighlightedTex != 0) {
                     this.SetTexture(this.nHighlightedTex, this.rHighlightedTex);
                     if (bNotify) {
                        this.ButtonHighlighted(this);
                     }
                  }
               }
            } else if ((this.nBtnState & 4096) == 4096) {
               this.nBtnState &= -4097;
               this.SetCheck((this.nBtnState & 512) == 512);
            }
         }
      }
   }

   void OnMouseEnter(float fMouseX, float fMouseY) {
      this.bMouseInside = true;
      this.SetHighlight(true, true);
   }

   public void ReleaseTextures() {
      super.ReleaseTextures();
      if (this.nUncheckedTex != 0) {
         this.ReleaseTexture(this.nUncheckedTex);
         this.nUncheckedTex = 0;
      }

      if (this.nCheckedTex != 0) {
         this.ReleaseTexture(this.nCheckedTex);
         this.nCheckedTex = 0;
      }

      if (this.nDisabledTex != 0) {
         this.ReleaseTexture(this.nDisabledTex);
         this.nDisabledTex = 0;
      }

      if (this.nHighlightedTex != 0) {
         this.ReleaseTexture(this.nHighlightedTex);
         this.nHighlightedTex = 0;
      }
   }

   void Init(UIElement data, Module module) {
      this.SetModule(module);
      this.nID = data.nID;
      this.nIDExtra = data.nIDExtra;
      this.nBtnType = data.nFlags & 0xFF;
      if ((data.nFlags & 0xFF00) != 0) {
         this.nBtnState = data.nFlags & 0xFF00;
      }

      if (data.sUncheckedTex.length() > 0) {
         this.nUncheckedTex = this.AddTexture(data.sUncheckedTex, true, true);
         this.rUncheckedTex = data.rUncheckedTex;
      }

      if (data.sCheckedTex.length() > 0) {
         this.nCheckedTex = this.AddTexture(data.sCheckedTex, true, true);
         this.rCheckedTex = data.rCheckedTex;
      }

      if (data.sHighlightedTex.length() > 0) {
         this.nHighlightedTex = this.AddTexture(data.sHighlightedTex, true, true);
      }

      this.rHighlightedTex = data.rHighlightedTex;
      if (data.sDisabledTex.length() > 0) {
         this.nDisabledTex = this.AddTexture(data.sDisabledTex, true, true);
      }

      this.rDisabledTex = data.rDisabledTex;
      if (this.nBtnState == 256) {
         if (this.nUncheckedTex != 0) {
            this.SetTexture(this.nUncheckedTex, this.rUncheckedTex);
         }
      } else if (this.nCheckedTex != 0) {
         this.SetTexture(this.nCheckedTex, this.rCheckedTex);
      }

      this.sText = data.sText;
      this.SetSize(data.vSize);
      this.SetRelativePos(data.vPos);
      this.ProcessMouse(true);
      this.Show();
      this.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_MIDDLE);
      this.SetState("Idle");
   }

   void ButtonHighlighted(Button btnSender) {
      if (btnSender == null) {
         btnSender = this;
      }

      this.CallOnButtonHighlight(btnSender);
   }

   void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
      super.OnMouseMove(fMouseX, fMouseY, iButtonsFlags);
      this.bMouseInside = true;
      this.SetHighlight(true, true);
   }

   void PressButton() {
      if (this.bDoubleClick) {
         this.bDoubleClick = false;
      } else {
         this.CallOnButton(this);
      }
   }

   public class Disabled extends State {

      void OnMouseLeave(float fMouseX, float fMouseY) {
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
      public void OnEnter() {
         if (nBtnType == 64) {
            if (bCallingPressButton) {
               DisableCallMethod("PressButton");
            }

            bCallingPressButton = false;
         }
      }

      void OnLBDown(float fMouseX, float fMouseY) {
         if (CanProcessMouseBtns()) {
            if (nBtnType == 1 || nBtnType == 64) {
               SetCheck(true);
            }

            nBtnState |= 1024;
            SetState("LMBDown");
         }
      }

      void OnRBDown(float fMouseX, float fMouseY) {
         if (CanProcessMouseBtns()) {
            SetState("RMBDown");
         }
      }
   }

   public class LMBDown extends State {
      float fLastOnButtonTime;
      float fPeriod;

      public LMBDown() {
         
         this.fPeriod = 0.1F;
      }

      void OnLBUp(float fMouseX, float fMouseY) {
         if (CanProcessMouseBtns()) {
            if (nBtnType != 2 && nBtnType != 8) {
               SetCheck(false);
            } else if ((nBtnState & 512) == 512) {
               SetCheck(false);
            } else {
               SetCheck(true);
            }

            ButtonPushed(Button.this);
            SetHighlight(true, false);
            SetState("Idle");
         }
      }

      void OnMouseLeave(float fMouseX, float fMouseY) {
         OnMouseLeave(fMouseX, fMouseY);
         SetHighlight(false, true);
         SetCheck(false);
         SetState("Idle");
      }

      public void OnEnter() {
         if (nBtnType == 64) {
            CallMethodEvery("PressButton", 0.1F);
            bCallingPressButton = true;
         }
      }

      void OnRBDown(float fMouseX, float fMouseY) {
         SetState("Idle");
      }

      void OnMouseEnter(float fMouseX, float fMouseY) {
         SetHighlight(true, true);
         SetState("Idle");
      }
   }

   public class RMBDown extends State {

      void OnRBUp(float fMouseX, float fMouseY) {
         ButtonPushedRB(Button.this);
         SetState("Idle");
      }

      void OnMouseLeave(float fMouseX, float fMouseY) {
         OnMouseLeave(fMouseX, fMouseY);
         SetHighlight(false, true);
         SetState("Idle");
      }

      public void OnEnter() {
      }

      void OnRBDown(float fMouseX, float fMouseY) {
         SetState("Idle");
      }

      void OnMouseEnter(float fMouseX, float fMouseY) {
         SetHighlight(true, true);
         SetState("Idle");
      }
   }
}
