public class MenuCamera extends BaseCamera {
   Vector m_vCameraDistance = new Vector(520.0F, 300.0F, 400.0F);
   boolean m_bStaticPos = false;
   ControlObject m_Observed = null;
   Vector m_vObservedPos = null;
   Vector m_vCameraObserverPoint = new Vector(0.0F, 300.0F, 400.0F);
   Vector vBase = new Vector();

   void ForceUpdate() {
      this.OnPostUpdate();
      this.ForceRender();
   }

   void OnInputMouseAxis(int nAxis, int nDelta) {
   }

   void OnPostUpdate() {
      Vector vObservedPosition = null;
      if (this.m_Observed == null) {
         if (this.m_vObservedPos == null) {
            return;
         }

         vObservedPosition = this.m_vObservedPos;
      } else {
         vObservedPosition = this.m_Observed.GetPosition();
      }

      Vector vDestCamPos = new Vector(vObservedPosition);
      vDestCamPos.Add(this.m_vCameraDistance);
      if (this.m_bStaticPos) {
         vDestCamPos = this.m_vCameraDistance;
      }

      vObservedPosition.Add(this.m_vCameraObserverPoint);
      Vector vDestCamDir = new Vector(vObservedPosition);
      vDestCamDir.Sub(vDestCamPos);
      vDestCamDir.Normalize();
      Vector vCurrCamDir = this.GetForwardVector();
      vCurrCamDir.Negate();
      Vector vCurrCamPos = this.GetPosition();
      vCurrCamDir.Set(vDestCamDir);
      vCurrCamPos.Set(vDestCamPos);
      this.SetCamPosDir(vCurrCamPos, vCurrCamDir);
   }

   void SetObservationPos(Vector vPos) {
      if (vPos == null) {
         this.m_bStaticPos = false;
      } else {
         this.m_bStaticPos = true;
         this.m_vCameraDistance = vPos;
      }
   }

   void DumpCameraPos() {
      GameObject.CrashLog("\n");
      GameObject.CrashLog("CamPOs " + this.m_vCameraDistance.toString() + "\n");
      GameObject.CrashLog("BallPos " + this.m_vCameraObserverPoint.toString() + "\n");
      GameObject.CrashLog("\n");
   }

   void SetCamPosDir(Vector vPos, Vector vDir) {
      vDir.Negate();
      super.m_vCamBaseZ.Set(vDir);
      super.m_vCamBaseZ.Normalize();
      float fDot = Vector.Up.Dot(super.m_vCamBaseZ);
      if (fDot == 1.0F) {
         this.vBase.Set(super.m_vCamBaseZ.Cross(Vector.Forward));
      } else if (fDot == -1.0F) {
         this.vBase.Set(Vector.Forward.Cross(super.m_vCamBaseZ));
      } else {
         this.vBase.Set(Vector.Up.Cross(super.m_vCamBaseZ));
      }

      this.vBase.Normalize();
      super.m_vCamBaseY.Set(super.m_vCamBaseZ.Cross(this.vBase));
      this.FromForwardUpPos(super.m_vCamBaseZ, super.m_vCamBaseY, vPos);
   }

   void OnCreate() {
      this.SetClipNear(1.0F);
      this.SetClipFar(PerformanceSettings._CAM_CLIP[PerformanceSettings.m_iCurrQuality]);
   }

   public void SetObserved(ControlObject Obj) {
      this.m_Observed = Obj;
   }

   public void SetObserved(Vector vPos) {
      this.m_Observed = null;
      this.m_vObservedPos = vPos;
   }

   void OnInputKey(int nKeyCode, boolean bKeyState, char nKeyAscii) {
   }
}
