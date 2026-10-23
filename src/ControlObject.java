public class ControlObject extends GameObject {
   private Vector m_vVolPosition = new Vector();
   private Vector m_vVolSpeed = new Vector();
   private Vector m_vVolLocalSpeed = new Vector();
   private Vector m_vVolForward = new Vector();
   private Vector m_vVolRight = new Vector();
   private Vector m_vVolUp = new Vector();

   public native void SetBlobMapFile(String var1);

   public native void SetMaxAngSpeed(float var1);

   public native float GetAngSpeed();

   public native void SetFallSpeed(Vector var1);

   native void PlaySound(int var1);

   public native void SetFrictionWheels(float var1);

   public native void SetCollHandler(int var1);

   public native void Move(Vector var1);

   final TriggerObject GetActiveTrigger(Vector vStart, Vector vDir, float fDistance) {
      Vector vEnd = new Vector(vDir);
      vEnd.Mul(fDistance);
      vEnd.Add(vStart);
      Collision stCollInfo = this.TraceObjectsExclude(vStart, vEnd, this);
      if (stCollInfo != null && stCollInfo.Obstacle instanceof TriggerObject) {
         TriggerObject Obj = (TriggerObject)stCollInfo.Obstacle;
         if (Obj.IsActive(this) && Obj.IsActive(this, stCollInfo.ObstacleElement) && Obj.CanActivate(stCollInfo.ObstacleElement)) {
            return Obj;
         }
      }

      return null;
   }

   public native void SetDestinationRadius(float var1);

   final native ControlObject[] GetObjectsInRadiusOfClass(float var1, String var2);

   final native ControlObject[] GetObjectsInRadiusFromClass(float var1, String var2);

   public final native void DeleteAllChildren();

   public final native ControlObject[] GetChildren();

   public native void SetMaxSwing(float var1);

   public native boolean IsClearFlag(int var1);

   public native void SetCollType(int var1);

   public native Vector PointLocalToWorld(Vector var1);

   public native void SetSpeedDir(Vector var1);

   public void UpdatePositionVector() {
      this.GetPosition(this.m_vVolPosition);
   }

   public native void SetUnImportanceFactor(float var1);

   public native void ClearCollFlags(int var1);

   public native void ReplaceCollFlags(int var1);

   public native int GetCollFlags();

   public native void DeleteAttachedFXes();

   public native void SetAbsorber(float var1);

   public native void SetPosition(Vector var1);

   public final native void AttachChild(ControlObject var1);

   public native void ApplyFloorShift(Vector var1);

   public native void SetBlobMapSize(float var1);

   public native void SetSpeed(Vector var1);

   public native void SetLocalSpeed(Vector var1);

   public native void SetDestSpeedValue(float var1);

   public native float GetSpeedValue();

   public void UpdateForwardVector() {
      this.GetForwardVector(this.m_vVolForward);
   }

   public native Vector GetRightVector();

   public native void GetRightVector(Vector var1);

   public native void SetScale(Vector var1);

   public native void SetPositionWorld(Vector var1);

   public void SetScale(float fX, float fY, float fZ) {
      this.SetScale(new Vector(fX, fY, fZ));
   }

   public native Vector GetUpVector();

   public native void GetUpVector(Vector var1);

   public native Vector VectorLocalToWorld(Vector var1);

   native void SetSoundVolume(int var1, float var2);

   public native float GetUnImportanceFactor();

   public final native void AttachAsChildTo(ControlObject var1);

   public native void SetPortal(ControlObject var1);

   public Vector GetPositionVectorVolatile() {
      this.GetPosition(this.m_vVolPosition);
      return this.m_vVolPosition;
   }

   public native void AlignToGround();

   native void DetachSound(int var1);

   native void StopSound(int var1);

   public final native void DetachFromParent();

   float CalcCurrentClientDistance() {
      Vector vPos = this.GetCurrentClientPosition();
      return vPos != null ? vPos.Distance(this.GetPosition()) : -1.0F;
   }

   public native float GetUnImportance();

   public native float GetCameraDistance();

   public native float GetDistanceTo(ControlObject var1);

   public native float GetDistanceTo(Vector var1);

   public native void ClearFlag(int var1);

   public native boolean GetPhysicsActive();

   public native void SetUnImportanceThreshold(float var1);

   native void DetachAllSounds();

   public native boolean IsInFrustum();

   native void SetSoundFreq(int var1, float var2);

   public native int GetFlags();

   public native void SetCollFlags(int var1);

   public native float GetUnImportanceThreshold();

   public native void TakeDamage(float var1, GameObject var2, Vector var3, Vector var4, int var5);

   public native void SetCollAction(int var1);

   public native void OutOfGridObject();

   public final native void SetInteraction(ControlObject var1, boolean var2);

   public final native void ActivateOnModuleGridIndependent();

   public native void SetFrictionCross(float var1);

   public native void SetUpDownhillAngles(float var1, float var2, float var3, float var4);

   public native float GetObjectSize();

   public native void SetDirLocal(Vector var1);

   public native Vector VectorWorldToLocal(Vector var1);

   public native void FromUpForwardPos(Vector var1, Vector var2, Vector var3);

   public final native void AttachAsChildToAndKeepWorldPos(ControlObject var1);

   public final native void DetachFromParentAndKeepWorldPos();

   public native float GetMass();

   public native boolean IsSetFlag(int var1);

   String GetPositionString() {
      return this.GetPosition().toString();
   }

   public native Vector GetForwardVector();

   public native void GetForwardVector(Vector var1);

   public void UpdateRightVector() {
      this.GetRightVector(this.m_vVolRight);
   }

   public void UpdateUpVector() {
      this.GetUpVector(this.m_vVolUp);
   }

   public void UpdateSpeedVector() {
      this.GetSpeed(this.m_vVolSpeed);
   }

   public void UpdateLocalSpeedVector() {
      this.GetLocalSpeed(this.m_vVolLocalSpeed);
   }

   public native void SetDir(Vector var1);

   public native void SetBlobMapYExtents(float var1, float var2);

   public native float GetDistance2To(ControlObject var1);

   public native float GetDistance2To(Vector var1);

   public native boolean MoveByEllipsoid(Vector var1);

   public final native void UnregisterInInteractionMap();

   public native void SetDestination(Vector var1, float var2);

   public final native ControlObject GetParent();

   public native Vector GetAbsoluteSpeed();

   public native float GetCurAngSpeed();

   public native Vector GetFallSpeed();

   public native void SetMaxFallSpeed(Vector var1);

   native int AttachSound(String var1);

   native int AttachSound(String var1, float var2, float var3);

   public native void RotateLocal(Vector var1, float var2);

   public native void SetDestinationPos(Vector var1);

   public native void SetWheelsAngle(float var1);

   public native void SetSpringer(float var1);

   final native boolean CheckTrace(ControlObject var1, Vector var2, Vector var3);

   public native void SetSpeedValue(float var1);

   final native boolean CheckTraceAbsolute(ControlObject var1, Vector var2, Vector var3);

   public native void SetFlag(int var1);

   public native void SetFacingFlag(boolean var1);

   public native void UpdatePhysics(float var1);

   public Vector GetRightVectorVolatile() {
      this.GetRightVector(this.m_vVolRight);
      return this.m_vVolRight;
   }

   public Vector GetUpVectorVolatile() {
      this.GetUpVector(this.m_vVolUp);
      return this.m_vVolUp;
   }

   public native void SetDestSpeedDir(Vector var1);

   public native void SetDestDir(Vector var1);

   public native void SetFacingDestDir(Vector var1);

   public native void SetPhysicsType(int var1);

   public Vector GetSpeedVectorVolatile() {
      this.GetSpeed(this.m_vVolSpeed);
      return this.m_vVolSpeed;
   }

   public Vector GetLocalSpeedVectorVolatile() {
      this.GetLocalSpeed(this.m_vVolLocalSpeed);
      return this.m_vVolLocalSpeed;
   }

   public native void ClearDestinationDir();

   final native void UpdatePathMap(boolean var1);

   final native void UpdatePathMap(boolean var1, int var2);

   public final native void RegisterInInteractionMap();

   public native void SetPhysicsActive(float var1);

   public native Vector GetScale();

   public native void SetPhysicsActive(boolean var1);

   public native void SetFlags(int var1);

   public native void SetMaxAcceleration(float var1);

   public native Vector GetPosition();

   public native void GetPosition(Vector var1);

   public native void SetFrictionWheels2(float var1);

   public native void SetMagicOffset(float var1);

   public final native void DeactivateOnModuleGridIndependent();

   public native void SetDestSpeed(Vector var1);

   public native void SetAngSpeed(float var1);

   public native Vector GetSpeed();

   public native void GetSpeed(Vector var1);

   public native Vector GetLocalSpeed();

   public native void GetLocalSpeed(Vector var1);

   public final native void DetachChild(ControlObject var1);

   native void AttachOneShotSound(String var1);

   native void AttachOneShotSound(String var1, float var2);

   native void AttachOneShotSound(String var1, float var2, float var3);

   public native void FlipYLocal(boolean var1);

   public native Vector PointWorldToLocal(Vector var1);

   public native void ClearDestinationPos();

   public final native void AttachChildAndKeepWorldPos(ControlObject var1);

   native boolean IsSoundPlaying(int var1);

   public native void SetJumpMode(int var1);

   public native void SetMaxClimbAngle(float var1);

   public native void Jump(Vector var1);

   public native void SetObjectSize(float var1);

   public native void SetMass(float var1);

   public Vector GetForwardVectorVolatile() {
      this.GetForwardVector(this.m_vVolForward);
      return this.m_vVolForward;
   }
}
