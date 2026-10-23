class Camera extends GameObject {
   float fRadiusObjectNames = 10000.0F;

   public native void SetFarZoom(float var1);

   void ShowObjectsNames(boolean bShow, boolean bPosition) {
      GameObject[] obj = this.GetObjectsInRadiusFromClass(this.GetPosition(), this.fRadiusObjectNames, "MeshObject");
      if (obj != null) {
         for (int i = 0; i < obj.length; i++) {
            ((MeshObject)obj[i]).ShowObjectName(bShow, bPosition);
         }
      }
   }

   native Vector GetPosition();

   public final native Vector PointToScreenClampToFrustum(Vector var1);

   native Vector GetForwardVector();

   native void SetClipFar(float var1);

   native Vector GetRightVector();

   native void SetFOV(float var1);

   native void SetBaseFOV(float var1);

   native Vector GetUpVector();

   native void SetClipNear(float var1);

   native float GetClipFar();

   native float GetClipNear();

   native void Rotate(float var1, float var2, float var3, float var4);

   void OnInputKey(int nKeyCode, boolean bKeyState, char nKeyAscii) {
      if (Game.bCanShowObjectNames) {
         if (nKeyCode == 49) {
            this.ShowObjectsNames(bKeyState, false);
         }

         if (nKeyCode == 50) {
            this.ShowObjectsNames(bKeyState, true);
         }
      }
   }

   native void FromForwardUpPos(Vector var1, Vector var2, Vector var3);

   native void SetPosition(Vector var1);
}
