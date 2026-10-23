class FreeCamera extends Camera {
   static FreeCamera cCam = null;
   public MeshObject target = null;
   int iFwd;
   int iSide;
   int iRotZ;
   int iFOV;
   float fRotH;
   float fRotV;
   float fRotZ;
   float fSpeed = 500.0F;
   float fFOV = 60.0F;
   float m_fMouseSensitivity = 2.0F;
   float fAddSpeedX = 0.0F;
   float fAddSpeedZ = 0.0F;
   float fAddSpeedDelta = 100.0F;
   float fAddRotV = 0.0F;
   float fAddRotH = 0.0F;
   float fAddRotDelta = 0.05F;
   boolean bShiftL = false;
   boolean bShiftR = false;
   boolean bControlL = false;
   boolean bControlR = false;
   float fLastTime = 0.0F;

   void OnDeactivate() {
      this.UnregisterKeyRequest();
      this.UnregisterMouseAxisRequest();
   }

   void OnActivate() {
      this.RegisterKeyRequest();
      this.RegisterMouseAxisRequest();
      this.fLastTime = 0.0F;
      this.fFOV = 60.0F;
   }

   void OnInputMouseAxis(int nAxis, int nDelta) {
      switch (nAxis) {
         case 0:
            this.fRotH = this.fRotH + nDelta * this.m_fMouseSensitivity;
            break;
         case 1:
            this.fRotV = this.fRotV + nDelta * this.m_fMouseSensitivity;
            break;
         case 2:
            Vector CameraPos = this.GetPosition();
            Vector Forward = this.GetForwardVector();
            Vector Right = this.GetRightVector();
            Forward.Mul(nDelta);
            CameraPos.Add(Forward);
            this.FromForwardUpPos(this.GetForwardVector(), Vector.Up, CameraPos);
      }
   }

   public static FreeCamera GetCamera(GameObject cObj) {
      if (cCam == null) {
         cCam = (FreeCamera)cObj.CreateObject("FreeCamera");
      }

      return cCam;
   }

   void OnPostUpdate() {
      float fTime = GameObject.GetAbsoluteTime();
      float fDeltaTime = fTime - this.fLastTime;
      this.fLastTime = fTime;
      if (this.fLastTime != 0.0F) {
         Vector vFwd = this.GetForwardVector();
         Vector vRight = this.GetRightVector();
         Vector vPos = this.GetPosition();
         if (this.iFwd != 0) {
            vPos.Add(vFwd.Mul2(this.iFwd * this.fSpeed * fDeltaTime));
         }

         if (this.iSide != 0) {
            vPos.Add(vRight.Mul2(this.iSide * this.fSpeed * fDeltaTime));
         }

         vPos.Add(vFwd.Mul2(this.fAddSpeedZ * fDeltaTime));
         vPos.Add(vRight.Mul2(this.fAddSpeedX * fDeltaTime));
         if (this.target != null) {
            vFwd = vPos.Sub2(this.target.GetPosition());
         }

         this.FromForwardUpPos(vFwd, Vector.Up, vPos);
         if (this.target == null) {
            this.fRotZ = this.fRotZ + fDeltaTime * this.iRotZ * 20.0F;
            this.Rotate(this.fRotZ, 0.0F, 0.0F, 1.0F);
            if (this.fRotH != 0.0F) {
               this.Rotate(this.fRotH / 10.0F, 0.0F, 1.0F, 0.0F);
               this.fRotH = 0.0F;
            }

            if (this.fRotV != 0.0F) {
               this.Rotate(this.fRotV / 10.0F, 1.0F, 0.0F, 0.0F);
               this.fRotV = 0.0F;
            }

            if (this.fAddRotH != 0.0F) {
               this.Rotate(this.fAddRotH, 0.0F, 1.0F, 0.0F);
            }

            if (this.fAddRotV != 0.0F) {
               this.Rotate(this.fAddRotV, 1.0F, 0.0F, 0.0F);
            }
         }

         this.fFOV = this.fFOV + this.iFOV * fDeltaTime * 20.0F;
         if (this.fFOV < 0.1F) {
            this.fFOV = 0.1F;
         }

         if (this.fFOV > 175.0F) {
            this.fFOV = 175.0F;
         }

         this.SetFOV(this.fFOV);
      }
   }

   void OnInputKey(int nKeyCode, boolean bKeyState, char nKeyAscii) {
      if (nKeyCode == 42) {
         this.bShiftL = bKeyState;
      }

      if (nKeyCode == 54) {
         this.bShiftR = bKeyState;
      }

      if (nKeyCode == 29) {
         this.bControlL = bKeyState;
      }

      if (nKeyCode == 157) {
         this.bControlR = bKeyState;
      }

      if (bKeyState) {
         if (this.bShiftL || this.bShiftR) {
            switch (nKeyCode) {
               case 83:
                  this.fAddSpeedX = 0.0F;
                  this.fAddSpeedZ = 0.0F;
                  break;
               case 200:
                  this.fAddSpeedZ = this.fAddSpeedZ - this.fAddSpeedDelta;
                  break;
               case 203:
                  this.fAddSpeedX = this.fAddSpeedX - this.fAddSpeedDelta;
                  break;
               case 205:
                  this.fAddSpeedX = this.fAddSpeedX + this.fAddSpeedDelta;
                  break;
               case 208:
                  this.fAddSpeedZ = this.fAddSpeedZ + this.fAddSpeedDelta;
            }
         } else if (!this.bControlL && !this.bControlR) {
            switch (nKeyCode) {
               case 200:
                  this.iFwd = -1;
                  break;
               case 203:
                  this.iSide = -1;
                  break;
               case 205:
                  this.iSide = 1;
                  break;
               case 208:
                  this.iFwd = 1;
            }
         } else {
            switch (nKeyCode) {
               case 83:
                  this.fAddRotH = 0.0F;
                  this.fAddRotV = 0.0F;
                  break;
               case 200:
                  this.fAddRotV = this.fAddRotV + this.fAddRotDelta;
                  break;
               case 203:
                  this.fAddRotH = this.fAddRotH + this.fAddRotDelta;
                  break;
               case 205:
                  this.fAddRotH = this.fAddRotH - this.fAddRotDelta;
                  break;
               case 208:
                  this.fAddRotV = this.fAddRotV - this.fAddRotDelta;
            }
         }

         switch (nKeyCode) {
            case 12:
               this.iFOV = -1;
               break;
            case 13:
               this.iFOV = 1;
               break;
            case 51:
               this.fSpeed *= 2.0F;
               break;
            case 79:
               this.iRotZ = 1;
               break;
            case 81:
               this.iRotZ = -1;
               break;
            case 146:
               this.fSpeed = (float)(this.fSpeed * 0.5);
         }
      } else if (!this.bShiftL && !this.bShiftR) {
         switch (nKeyCode) {
            case 12:
            case 13:
               this.iFOV = 0;
               break;
            case 79:
            case 81:
               this.iRotZ = 0;
               break;
            case 200:
            case 208:
               this.iFwd = 0;
               break;
            case 203:
            case 205:
               this.iSide = 0;
         }
      }
   }
}
