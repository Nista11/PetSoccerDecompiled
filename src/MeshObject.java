public class MeshObject extends GroupObject {
   public String MeshName = "data\\interface\\Wykrzyknik.3da";
   Window wndToolTip = null;
   int nWndToolTipTex = 0;

   public native void PhysicsSimulate();

   public native int PlayAnimAtTime(int var1, float var2);

   public native int PlayAnimAtTime(String var1, String var2, float var3);

   public int PlayAnimAtTime(String sSeqName, float fTime) {
      return this.PlayAnimAtTime("", sSeqName, fTime);
   }

   public native int GetFirstFrame(int var1);

   public native Vector PhysicsGetParticleSpeed(int var1);

   public native void SetMeshColor(Vector var1);

   native void LoadMesh();

   void LoadMesh(String sMeshName) {
      this.MeshName = sMeshName;
      this.LoadMesh();
   }

   public native void SetMaterialCulling(int var1, int var2);

   final native boolean UnCutBodyPart(byte var1, boolean var2);

   native void GetMeshExtentsInWorld(Vector var1, Vector var2);

   native void GetElementExtentsInWorld(Vector var1, Vector var2, int var3);

   public native Vector PointLocalToWorld(int var1, Vector var2);

   public native int GetNumMaterials();

   public final native void SetFlareDistanceTreshold(float var1);

   public native int GetMeshElemFromBoneID(byte var1);

   public native void PhysicsDirExplosion(Vector var1, Vector var2, float var3, float var4, float var5);

   public native void PhysicsExplosion(Vector var1, float var2, float var3, float var4);

   public native int GetElementID(String var1);

   public java.util.Vector GetElementsWithMask(String sMask) {
      java.util.Vector vID = new java.util.Vector(0);
      int nID = 0;
      String sElemName = null;
      nID = this.GetElementID(sMask);
      if (nID != -1) {
         vID.addElement(new Integer(nID));
      }

      for (int i = 0; i < 200; i++) {
         sElemName = sMask + (i < 10 ? "0" : "") + i;
         nID = this.GetElementID(sElemName);
         if (nID != -1) {
            vID.addElement(new Integer(nID));
         }
      }

      return vID.size() == 0 ? null : vID;
   }

   public native void RotateElement(int var1, Vector var2, float var3);

   final native boolean HideElement(int var1);

   public final native void AttachChild(ControlObject var1, String var2);

   public final native void AttachChild(ControlObject var1, int var2);

   public final native void EnableSpecularFlares(String var1, boolean var2);

   public final native void EnableSpecularFlares(boolean var1);

   public final native void SetMaxNumFlares(int var1);

   public native void PhysicsSetParameterFloat(int var1, float var2);

   public native int GetAnimID(String var1, String var2);

   public native int GetAnimID(int var1, String var2);

   public native int GetAnimID(int var1, int var2);

   public native void ReplicateParticleState();

   public native Vector GetBonePerpVector(byte var1);

   public native Vector GetElementRightVector(int var1);

   public native Vector GetElementUpVector(int var1);

   public native Vector VectorLocalToWorld(int var1, Vector var2);

   public native void SetUserSeqID(String var1, int var2);

   public native void SetMeshVisibilityRange(float var1, float var2);

   public native void SetAnimMorphTime(String var1, float var2, boolean var3);

   public native void SetAnimMorphTime(int var1, float var2, boolean var3);

   public void SetAnimMorphTime(String sElemName, float fTime) {
      this.SetAnimMorphTime(sElemName, fTime, false);
   }

   public void SetAnimMorphTime(float fTime) {
      this.SetAnimMorphTime("", fTime, true);
   }

   public final native Vector GetEllipsoid();

   public native void PhysicsOff();

   public native void SetAnimBlock(String var1, boolean var2);

   public native void SetMeshMaterialAmbient(float var1, float var2, float var3);

   public native void SetSkinElement(String var1, int var2);

   public native int FindPortalForDoor(int var1);

   public native void RotateElementWithAnim(int var1, Vector var2, float var3, boolean var4);

   public void RotateElementWithAnim(int nElemID, Vector vAxis, float fAngle) {
      this.RotateElementWithAnim(nElemID, vAxis, fAngle, false);
   }

   public native void SetLighting(boolean var1);

   public native Vector GetElementLocalPos(int var1);

   public native Vector PhysicsGetParticlePos(int var1);

   public native boolean InitAnimSeqStr(String var1);

   public native void PhysicsCreate(float var1);

   public native void PhysicsCreate(int var1, float var2);

   void OnCreate() {
      this.SetPhysicsType(0);
      this.SetPhysicsActive(false);
   }

   public void delete() {
      if (this.wndToolTip != null) {
         this.wndToolTip.ReleaseTextures();
         this.RemoveSprite(this.wndToolTip);
         this.wndToolTip.delete();
      }

      super.delete();
   }

   public native void SetTraceCollType(int var1);

   public native int GetLastFrame(int var1);

   native void GetScreenExtents(Camera var1, Vector var2, Vector var3);

   native void GetScreenExtents(Camera var1, Vector var2, Vector var3, int var4);

   public final native void SetEllipsoidNoExtents(float var1, float var2, float var3);

   public final native void SetExtents(Vector var1, Vector var2);

   public native void PhysicsSetParticleForce(int var1, Vector var2, float var3);

   public native float GetAnimFreq(String var1);

   final native boolean CutBodyPart(byte var1, boolean var2);

   public native void PhysicsSetParticleOrientation(int var1, Vector var2, float var3, float var4);

   public native String GetSkinElement(int var1);

   final native boolean UnhideElement(int var1);

   void CreateObjectNameWnd() {
      float fToolTipMargin = 2.0F;
      String sText = this.GetTextToShow();
      this.wndToolTip = (Window)this.CreateObject("Window");
      this.wndToolTip.SetModule(this.GetModule());
      this.nWndToolTipTex = this.wndToolTip.AddTexture("data\\interface\\er_t_blue.png", true, true);
      this.wndToolTip.SetTexture(this.nWndToolTipTex, new Rect(0.0F, 0.0F, 1.0F, 1.0F));
      this.wndToolTip.SetPos(new Vector(0.0F, 0.0F, 0.0F));
      this.wndToolTip.ProcessMouse(false);
      this.GetModule().AddSprite(this.wndToolTip);
      this.wndToolTip.MoveTop();
      this.wndToolTip.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_MIDDLE);
      this.wndToolTip.SetFont("MSSansSerif14");
      this.wndToolTip.SetTextColor(1.0F, 1.0F, 1.0F, 1.0F);
      Vector vTextSize = this.wndToolTip.GetTextExtent(sText);
      this.wndToolTip.DisplayText(sText);
      vTextSize.fX += 2.0F * fToolTipMargin;
      vTextSize.fY += 2.0F * fToolTipMargin;
      this.wndToolTip.SetSize(vTextSize);
   }

   public native boolean InitAnimSeq(String var1, int var2, int var3);

   public void PlayAnimSeq(int iStart, int iEnd) {
      this.InitAnimSeq("seq0", iStart, iEnd);
      this.PlayAnim("", "seq0", 1);
   }

   public final native void SetFlareTexture(String var1);

   public native Vector VectorWorldToLocal(int var1, Vector var2);

   public native int PlayAnim(int var1, int var2);

   public native int PlayAnim(String var1, String var2, int var3);

   public int PlayAnim(String sSeqName, int iCount) {
      return this.PlayAnim("", sSeqName, iCount);
   }

   public native void SetAnimLength(String var1, float var2);

   public native void FromUpForwardPosElementWorld(int var1, Vector var2, Vector var3, Vector var4);

   public native int LoadStamp();

   public native void BoneRotate(byte var1, Vector var2, float var3, boolean var4);

   public void BoneRotate(byte eBone, Vector vAxis, float fAngle) {
      this.BoneRotate(eBone, vAxis, fAngle, false);
   }

   public native Vector GetBoneDirVector(byte var1);

   public native Vector GetElementForwardVector(int var1);

   public native void CopyParticleState(MeshObject var1);

   public native boolean InitAnimSeqFile(String var1);

   native void GetMeshExtents(Vector var1, Vector var2);

   void ShowObjectName(boolean bShow, boolean bPosition) {
      if (Game.bCanShowObjectNames) {
         if (this.wndToolTip == null) {
            this.CreateObjectNameWnd();
         } else {
            if (!bShow) {
               this.wndToolTip.Hide();
            } else {
               if (this.GetModule() == null) {
                  return;
               }

               Vector vPosOnScreen = this.PointToScreen(this.GetModule().GetActiveCamera(), this.GetPosition());
               Vector vMinExtent = new Vector();
               Vector vMaxExtent = new Vector();
               this.GetScreenExtents(this.GetModule().GetActiveCamera(), vMinExtent, vMaxExtent, 0);
               MeshObject goCol = this.CheckForObjectsOnScreen((int)vPosOnScreen.fX, (int)vPosOnScreen.fY);
               if (goCol != this) {
                  vPosOnScreen = new Vector(vMinExtent);
                  vMaxExtent.Sub(vMinExtent);
                  vMaxExtent.Mul(0.5F);
                  vPosOnScreen.Add(vMaxExtent);
                  goCol = this.CheckForObjectsOnScreen((int)vPosOnScreen.fX + 10, (int)vPosOnScreen.fY - 10);
               }

               if (goCol != this) {
                  vPosOnScreen = vMaxExtent;
                  goCol = this.CheckForObjectsOnScreen((int)vPosOnScreen.fX - 10, (int)vPosOnScreen.fY - 10);
               }

               if (goCol == this) {
                  String sText = null;
                  if (bPosition) {
                     sText = this.GetTextToShow() + this.GetPosition().toString();
                  } else {
                     sText = this.GetTextToShow();
                  }

                  Vector vTipSize = this.wndToolTip.GetTextExtent(sText);
                  this.wndToolTip.SetSize(vTipSize);
                  this.wndToolTip.DisplayText(sText);
                  vPosOnScreen.fX = vPosOnScreen.fX - vTipSize.fX / 2.0F;
                  vPosOnScreen.fY = vPosOnScreen.fY - vTipSize.fY;
                  if (vPosOnScreen.fY < GameObject.GetScreenHeight()) {
                     this.wndToolTip.SetPos(vPosOnScreen);
                     this.wndToolTip.Show();
                  } else {
                     this.wndToolTip.Hide();
                  }
               } else {
                  this.wndToolTip.Hide();
               }
            }
         }
      }
   }

   public native void PhysicsHit(byte var1, Vector var2, Vector var3, float var4, float var5);

   public final native void SetEllipsoid(float var1, float var2, float var3);

   public native void ShowCoarseBox(boolean var1);

   public native byte GetBoneIDFromMeshElem(int var1);

   public native void SetBoneOrientation(byte var1, Vector var2, Vector var3);

   public native void PhysicsOn();

   public native void PhysicsClearParticleOrientation(int var1);

   native int AttachSound(int var1, String var2);

   native int AttachSound(int var1, String var2, float var3, float var4);

   public final native void SetFlareFadeSpeed(float var1, float var2);

   public native void FromUpForwardPosElement(int var1, Vector var2, Vector var3, Vector var4);

   public native float GetAnimLength(String var1);

   public native float GetAnimLength(int var1);

   public native void PhysicsRecord();

   public native void StopAnim(String var1);

   public native void StartAnim(String var1);

   public native int GetMaterialCulling(int var1);

   public native void SetElementLocalPos(int var1, Vector var2);

   public native void EnableRendering(boolean var1);

   public native void SetFrame(float var1, int var2);

   public native void SetElementAnimType(int var1, byte var2, boolean var3);

   public native void SetAnimType(byte var1, byte var2, boolean var3);

   public native void SetAnimFreq(String var1, float var2);

   public native void CopyElementsPosition(MeshObject var1);

   public native void ParticlePhysicsHit(Vector var1, Vector var2, float var3, float var4);

   boolean IsPointOnScreen(Vector vScreenPoint) {
      return vScreenPoint.fX >= 0.0F
         && vScreenPoint.fX < GameObject.GetScreenWidth()
         && vScreenPoint.fY >= 0.0F
         && vScreenPoint.fY < GameObject.GetScreenHeight();
   }

   final native boolean IsBodyPartCutted(byte var1);

   MeshObject CheckForObjectsOnScreen(int iXPos, int iYPos) {
      Module mod = this.GetModule();
      if (mod == null) {
         return null;
      } else {
         Vector vStart = this.GetOnScreenPoint(mod.GetActiveCamera(), iXPos, iYPos);
         Vector vScreenVector = this.GetOnScreenVector(mod.GetActiveCamera(), iXPos, iYPos);
         Vector vEnd = new Vector(vScreenVector);
         vEnd.Mul(100000.0F);
         vEnd.Add(vStart);
         Collision col = this.TraceObjects(vStart, vEnd);
         if (col == null || col.Obstacle == null) {
            return null;
         } else {
            return col.Obstacle instanceof MeshObject ? (MeshObject)col.Obstacle : null;
         }
      }
   }

   public native void SetFacingTowardsObserver(boolean var1);

   public native int GetElementsNumber();

   public native void SetLODCoeff(float var1);

   public native float GetMeshSize();

   final native boolean HasBodyCuttedParts();

   public native Vector PointWorldToLocal(int var1, Vector var2);

   public final native void AttachChildAndKeepWorldPos(ControlObject var1, String var2);

   public final native void AttachChildAndKeepWorldPos(ControlObject var1, int var2);

   public native boolean IsPlaying(String var1);

   public native boolean IsPlaying(int var1);

   public native Vector GetBoneJointPos(byte var1);

   public native Vector GetElementPos(int var1);

   public native float GetNumFrames();

   public final native void SetFlareSize(float var1);

   public native void PhysicsPlay(float var1);

   String GetTextToShow() {
      String sText = null;
      if (this.GetName().length() == 0) {
         sText = "NONAME ";
      } else {
         sText = this.GetName();
      }

      return sText;
   }
}
