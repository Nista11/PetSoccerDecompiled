public class SelectionDest extends MeshObject {
   float m_fSpeed = 900.0F;
   Vector m_vOldCorrectPos = null;
   boolean m_bActive = false;
   boolean m_bStarted = false;
   boolean m_bVisible = false;
   SoccerModule m_cModule = null;
   MeshObject m_cPointer = null;
   AITeam m_cTeam = null;
   static final int NEAR = 0;
   static final int MIDLE = 0;
   static final int FAR = 0;
   static final int UNAVAIBLE = 0;

   boolean IsActive() {
      return this.m_bActive;
   }

   public void SetPosition(Vector vPos) {
      vPos.fY = this.TerrainHeight(vPos.fX, vPos.fZ) + 1.0F;
      super.SetPosition(vPos);
   }

   public void OnDestroy() {
      this.m_cTeam = null;
      this.m_cModule = null;
      this.m_cPointer = null;
      this.m_vOldCorrectPos = null;
   }

   void WrtiteStateAsLog() {
      GameObject.LogD("SELDEST  ---------\n");
      GameObject.LogD(" - m_vOldCorrectPos " + this.m_vOldCorrectPos + "\n");
      GameObject.LogD(" - m_bActive " + this.m_bActive + "\n");
      GameObject.LogD(" - m_bStarted " + this.m_bStarted + "\n");
      GameObject.LogD(" - m_bVisible " + this.m_bVisible + "\n");
   }

   void UpdateMovement() {
      if (AIMatch.IsMatchState(7)) {
         this.SetSpeed(new Vector(0.0F, 0.0F, 0.0F));
      } else if (this.m_cTeam.GetTeamController()._KEY_STATES == 0) {
         this.SetSpeed(new Vector(0.0F, 0.0F, 0.0F));
      } else {
         Vector vNewDir = this.m_cTeam.GetTeamController().GetFieldDirFromKeys();
         if (vNewDir != null) {
            vNewDir.Normalize();
            vNewDir.Mul(this.m_fSpeed);
            this.SetSpeed(vNewDir);
         }
      }
   }

   void OnPhysicsUpdate(float fAbsoulteTime, float fSimInterval) {
      if (this.m_bActive) {
         Vector vPos = this.GetPosition();
         if (!Strategy.IsSelectionDestInCorrectArea(vPos)) {
            this.SetPosition(this.m_vOldCorrectPos);
         } else {
            GameField.SetDestPos(this.GetPosition(), false);
            if (!AIMatch.IsMatchState(7)) {
               SoccerModule.m_cMatch.UpdateOrder();
            }

            this.m_vOldCorrectPos = vPos;
         }

         AIFootBaller cSpecialFB = SoccerModule.m_cMatch.m_cSpecialFB;
         FootBaller.DirAction cActDir = cSpecialFB.m_cStrategy.GetActionDirToDest(cSpecialFB, vPos, false);
         if (cActDir != null && (cActDir.m_fAngle > 20.0F || cActDir.m_fAngle < -20.0F)) {
            cSpecialFB.ChangeDirectionLogic(cActDir);
         }
      }
   }

   void Hide() {
      this.EnableRendering(false);
      this.m_cPointer.EnableRendering(false);
      this.m_bVisible = false;
   }

   void FixCorrectPos() {
      Vector vBallPos = GameField.m_cBall.GetPosition();
      this.m_vOldCorrectPos = new Vector(vBallPos);
      Vector vPos = null;
      if (!AIMatch.IsMatchState(7)) {
         if (!AIMatch.IsMatchState(5) && !AIMatch.IsMatchState(6)) {
            boolean bLeft;
            if (this.m_cTeam.m_nSide == 0) {
               bLeft = false;
            } else {
               bLeft = true;
            }

            Vector vGatePos;
            if (bLeft) {
               vGatePos = GameField.cGateLeft.GetPosition();
               vGatePos.fZ += 700.0F;
            } else {
               vGatePos = GameField.cGateRight.GetPosition();
               vGatePos.fZ -= 700.0F;
            }

            vPos = vGatePos;
         } else {
            Vector vOff = new Vector(GameField.cCenter.GetPosition());
            float fY = vBallPos.fY;
            vOff.fY = 0.0F;
            vBallPos.fY = 0.0F;
            vOff.Sub(vBallPos);
            vOff.Normalize();
            if (AIMatch.IsMatchState(5)) {
               vOff.Mul(500.0F);
            } else {
               vOff.Mul(1400.0F);
            }

            vPos = new Vector();
            vBallPos.Add(vOff, vPos);
            vPos.fY = (float)(vPos.fY + 0.0);
         }
      } else {
         AIFootBaller cDestFB = SoccerModule.m_cMatch.m_cSpecialDestFB;
         vPos = cDestFB.m_cStrategy.GetStartGameDestPos(cDestFB);
      }

      this.SetPosition(vPos);
   }

   boolean IsVisible() {
      return this.m_bVisible;
   }

   void CreatePointer() {
      this.m_cPointer = (MeshObject)this.CreateObject("MeshObject");
      this.m_cPointer.MeshName = "data/meshes/animals/KursorZiemny.3DA";
      this.m_cPointer.LoadMesh();
      this.m_cPointer.ClearFlag(1);
      this.m_cPointer.ClearFlag(32);
      this.m_cPointer.ClearFlag(4);
      this.m_cPointer.ClearFlag(2);
      this.m_cPointer.SetCollFlags(12288);
      this.m_cPointer.SetSkinElement("data/textures/T_WskaznikPilki.png", 0);
      this.m_cPointer.SetPhysicsType(0);
      this.m_cPointer.SetPhysicsActive(false);
      this.m_cPointer.ClearFlag(4096);
   }

   void Show() {
      this.m_cPointer.EnableRendering(true);
      this.m_bVisible = true;
   }

   void WrtiteStateAsCrashLog() {
      GameObject.CrashLog(
         "SELDEST  ---------\n - m_vOldCorrectPos "
            + this.m_vOldCorrectPos
            + "\n"
            + " - m_bActive "
            + this.m_bActive
            + "\n"
            + " - m_bStarted "
            + this.m_bStarted
            + "\n"
            + " - m_bVisible "
            + this.m_bVisible
            + "\n"
      );
   }

   void OnCreate() {
      super.MeshName = "data\\interface\\zarowka.3da";
      super.OnCreate();
      this.LoadMesh();
      this.ClearFlag(1);
      this.ClearFlag(32);
      this.ClearFlag(4);
      this.ClearFlag(2);
      this.SetCollFlags(12288);
      this.SetPhysicsType(5);
      this.SetPhysicsActive(false);
      this.ClearFlag(4096);
      this.SetSkinElement("data/textures/CH_T_100procent_.png", 0);
      this.RegisterKeyRequest();
      this.CreatePointer();
      this.SetMass(0.0F);
      this.EnableRendering(false);
      SoccerGame.IncSel();
   }

   void Init(SoccerModule cModule) {
      this.m_cModule = cModule;
      this.m_cModule.AddControlObject(this.m_cPointer);
      this.m_cPointer.AttachAsChildTo(this);
      this.m_cPointer.SetPosition(new Vector(0.0F, 1.0F, 0.0F));
   }

   void SetActive(boolean bActive) {
      this.SetPhysicsActive(bActive);
      this.m_bActive = bActive;
      if (bActive) {
         this.UpdateMovement();
         this.FixCorrectPos();
         this.Show();
      } else {
         this.SetSpeed(new Vector(0.0F, 0.0F, 0.0F));
         this.Hide();
      }
   }
}
