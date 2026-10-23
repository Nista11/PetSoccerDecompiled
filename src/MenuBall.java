public class MenuBall extends MeshObject {
   LightObject cLight = null;
   MeshObject cLightMesh = null;
   float fLightDistance = 100.0F;
   Vector m_vPosition = null;
   float fScale = 1.0F;
   float fPosDelta = 10.0F;
   float fScaleDelta = 10.0F;
   float fUpDelta = 0.1F;
   Vector vAxis = null;
   Vector vLocalAxis = null;
   int nMode = -1;
   static final int _MODE_LIGHT_POS = 0;
   static final int _MODE_LIGHT_COLOR = 1;
   boolean bRotate = true;
   static final float MAX_UPDATE = 0.2F;
   float fAngSpeed = 15.0F;
   float fLastTime = 0.0F;

   void Reset() {
      this.fLastTime = this.GetTime();
   }

   void DumpPos() {
      GameObject.CrashLog("\n");
      GameObject.CrashLog("Light Pos " + this.cLight.GetPosition().toString() + "\n");
      GameObject.CrashLog("Light Scale " + this.cLight.GetScale().toString() + "\n");
   }

   void SetLight(int nKeyCode) {
      switch (this.nMode) {
         case 0:
            Vector vPos = this.cLight.GetPosition();
            Tools.MovePointByKeys(vPos, nKeyCode, 0.0F);
            this.cLight.SetPosition(vPos);
            Tools.ShowInfo("pos " + vPos.toString() + " scale " + this.fScale, this.GetModule(), Tools._INFO_POS_TOP);
            break;
         case 1:
            Vector vColors = new Vector(this.cLight.m_fR, this.cLight.m_fG, this.cLight.m_fB);
            Tools.MovePointByKeys(vColors, nKeyCode, 0.01953125F);
            this.cLight.m_fR = vColors.fX;
            this.cLight.m_fG = vColors.fY;
            this.cLight.m_fB = vColors.fZ;
            Tools.ShowInfo("color " + vColors.toString(), this.GetModule(), Tools._INFO_POS_TOP);
      }
   }

   void OnCreate() {
      super.OnCreate();
      super.MeshName = "data/menu/MenuPilka.3DA";
      this.LoadMesh();
      this.SetName("MenuBall");
      this.RegisterKeyRequest();
      this.m_vPosition = new Vector(398.0F, 250.0F, 350.0F);
      this.SetPosition(this.m_vPosition);
      this.cLight = (LightObject)this.CreateObject("LightObject");
      this.GetModule().AddControlObject(this.cLight);
      this.cLight.SetPosition(new Vector(489.0F, 434.0F, 440.0F));
      this.cLight.SetScale(new Vector(181.0F, 181.0F, 181.0F));
   }

   void OnInputKey(int nKeyCode, boolean bKeyState, char nKeyAscii) {
      if (SoccerGame.m_bDebug) {
         if (bKeyState) {
            new Vector(1.0F, 1.0F, 1.0F);
            switch (nKeyCode) {
               case 3:
                  this.nMode = 0;
                  break;
               case 57:
                  Tools.ShowInfoTop(this.GetPosition().toString(), this.GetModule());
                  this.SetPosition(this.m_vPosition);
            }
         }
      }
   }

   public void OnFrame() {
      if (this.vAxis == null) {
         this.vAxis = new Vector(0.75837636F, 0.55369496F, -0.34392914F);
         this.vLocalAxis = this.VectorWorldToLocal(this.vAxis);
      }

      float fTime = this.GetTime();
      if (this.fLastTime == 0.0F) {
         this.fLastTime = fTime;
      }

      float fTimeDelta = fTime - this.fLastTime;
      this.fLastTime = fTime;
      if (fTimeDelta > 0.2F) {
         fTimeDelta = 0.0F;
      }

      float fAngle = this.fAngSpeed * fTimeDelta;
      if (this.bRotate) {
         this.RotateLocal(this.vLocalAxis, fAngle);
      }
   }
}
