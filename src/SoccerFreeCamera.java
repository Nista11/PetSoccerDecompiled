class SoccerFreeCamera extends Camera {
   float fCurSpeed;
   float fCurSpeedX;
   float a;
   float fDefCamSpeed = 2000.0F;
   float fCamSpeed = this.fDefCamSpeed;
   float fLastTime = 0.0F;

   void OnActivate() {
      this.fCurSpeed = 0.0F;
      this.fCurSpeedX = 0.0F;
      this.FromForwardUpPos(new Vector(0.5F, 0.0F, 0.5F), new Vector(0.0F, 1.0F, 0.0F), new Vector(0.0F, 3000.0F, 0.0F));
      this.RegisterKeyRequest();
      this.RegisterMouseAxisRequest();
   }

   void OnInputMouseAxis(int nAxis, int nDelta) {
      if (nAxis == 0) {
         Vector CameraPos = this.GetPosition();
         Vector Forward = this.GetForwardVector();
         this.FromForwardUpPos(Forward, Vector.Up, CameraPos);
         this.Rotate(100.0F * nDelta / 1000.0F, 0.0F, 1.0F, 0.0F);
      }

      if (nAxis == 1) {
         Vector CameraPos = this.GetPosition();
         Vector Forward = this.GetForwardVector();
         this.FromForwardUpPos(Forward, Vector.Up, CameraPos);
         this.Rotate(100.0F * nDelta / 1000.0F, 1.0F, 0.0F, 0.0F);
      }

      if (nAxis == 2) {
         Vector CameraPos = this.GetPosition();
         Vector Forward = this.GetForwardVector();
         Vector Right = this.GetRightVector();
         Forward.Mul(nDelta);
         CameraPos.Add(Forward);
         this.FromForwardUpPos(this.GetForwardVector(), Vector.Up, CameraPos);
      }
   }

   void OnInputKey(int nKeyCode, boolean bKeyState, char nKeyAscii) {
      super.OnInputKey(nKeyCode, bKeyState, nKeyAscii);
      if (nKeyCode == 200) {
         if (bKeyState) {
            this.fCurSpeed = this.fCamSpeed;
         } else {
            this.fCurSpeed = 0.0F;
         }
      }

      if (nKeyCode == 208) {
         if (bKeyState) {
            this.fCurSpeed = -this.fCamSpeed;
         } else {
            this.fCurSpeed = 0.0F;
         }
      }

      if (nKeyCode == 205) {
         if (bKeyState) {
            this.fCurSpeedX = this.fCamSpeed;
         } else {
            this.fCurSpeedX = 0.0F;
         }
      }

      if (nKeyCode == 203) {
         if (bKeyState) {
            this.fCurSpeedX = -this.fCamSpeed;
         } else {
            this.fCurSpeedX = 0.0F;
         }
      }

      if (nKeyCode == 201 && bKeyState) {
         this.fCamSpeed = this.fCamSpeed + this.fDefCamSpeed;
      }

      if (nKeyCode == 209 && bKeyState && this.fCamSpeed > this.fDefCamSpeed) {
         this.fCamSpeed = this.fCamSpeed - this.fDefCamSpeed;
      }

      if (nKeyCode == 57 && bKeyState) {
         GameObject.Log("Pozycja kamery:" + this.GetPosition() + "\n");
      }
   }

   void OnFrame() {
      float fTime = this.GetTime();
      float fDeltaTime = fTime - this.fLastTime;
      this.fLastTime = fTime;
      if (this.fLastTime != 0.0F) {
         Vector CameraPos = this.GetPosition();
         Vector Forward = this.GetForwardVector();
         Vector Right = this.GetRightVector();
         Forward.Mul(-this.fCurSpeed * fDeltaTime);
         Right.Mul(this.fCurSpeedX * fDeltaTime);
         CameraPos.Add(Forward);
         CameraPos.Add(Right);
         this.FromForwardUpPos(this.GetForwardVector(), Vector.Up, CameraPos);
      }
   }
}
