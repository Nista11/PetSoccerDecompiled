class ReplaySign extends MeshObject {
   public void OnCreate() {
      super.OnCreate();
      this.RegisterKeyRequest();
   }

   void OnInputKey(int nKeyCode, boolean bKeyState, char nKeyAscii) {
   }
}
