public class Actor extends TriggerObject {
   static final int _NOISE_UNKNOWN = 0;
   public float fHealth = 100.0F;
   boolean bDead = false;
   public float fMaxHealth = 1000.0F;
   int METHOD_UpdateNameSpritePos = 0;
   float fCheckHotSpotsInterval = 0.1F;
   String sHotSpotClass = null;
   CheckHotSpot[] aCheckHotSpots = null;
   Sprite cNameSpr = null;
   boolean bIsNameSprVisible = false;
   float fNameSprUpdateTime = 0.3F;
   float fNameSprMinDistance = 5000.0F;
   float fNameSprMaxAngle = 40.0F;
   float fNameSprMinDistance2;
   float fNameSprMaxAngleCos;
   int nSprSizeX = 100;
   int nSprSizeY = 50;
   String sName = null;
   boolean bNameSprIsShown = false;
   String sNameSprDisplayedTxt = new String();

   public void SGSave(FileChunk cFCParent) {
      super.SGSave(cFCParent);
      FileChunk cFC = GameObject.NewChunk(106, cFCParent);
      cFC.SaveFloat(this.fHealth);
      cFC.SaveBool(this.bDead);
      cFC.SaveFloat(this.fMaxHealth);
      cFC.SaveInt(this.aCheckHotSpots.length);

      for (int i = 0; i < this.aCheckHotSpots.length; i++) {
         cFC.SaveFloat(this.aCheckHotSpots[i].fLastDistance2);
         cFC.SaveInt(this.aCheckHotSpots[i].nHotSpotID);
         cFC.SaveBool(this.aCheckHotSpots[i].cHotSpot == null);
      }

      cFC.delete();
   }

   public void MakeBlastDamage(float fBlastDamage, Vector vPos, float fBlastRange, boolean bExcludeActor, Actor cExcludeObj) {
      Actor cActor = null;
      ControlObject[] aObjects = this.GetObjectsInRadiusFromClass(fBlastRange, "Actor");
      Vector vSpeed = null;

      for (int i = 0; i < aObjects.length; i++) {
         cActor = (Actor)aObjects[i];
         if (cExcludeObj != cActor && (!bExcludeActor || cActor != this) && !cActor.bDead) {
            float fRange = vPos.Distance(cActor.GetPosition());
            if (fRange < fBlastRange) {
               float fDamage = (fBlastRange - fRange) / fBlastRange;
               fDamage *= fBlastDamage;
               vSpeed = cActor.GetPosition();
               vSpeed.Sub(vPos);
               vSpeed.Normalize();
               vSpeed.Mul(100000.0F);
               cActor.TakeDamage(fDamage, this, Vector.Up, vSpeed, 5);
            }
         }
      }
   }

   public void DeleteHotSpot(HotSpot cHotSpotToDel) {
      for (int i = 0; i < this.aCheckHotSpots.length; i++) {
         if (this.aCheckHotSpots[i].cHotSpot == cHotSpotToDel) {
            cHotSpotToDel.delete();
            this.aCheckHotSpots[i].cHotSpot = null;
         }
      }
   }

   public void DeleteHotSpot(String sHotSpotToDel) {
      for (int i = 0; i < this.aCheckHotSpots.length; i++) {
         HotSpot cHot = this.aCheckHotSpots[i].cHotSpot;
         if (cHot != null && cHot.GetName().compareTo(sHotSpotToDel) == 0) {
            this.aCheckHotSpots[i].cHotSpot = null;
         }
      }
   }

   void LeftHotSpot(int nHotSpot) {
   }

   void InitializeMeshNameSprite() {
      if (this.METHOD_UpdateNameSpritePos == 0) {
         this.METHOD_UpdateNameSpritePos = this.RegisterCallMethod("UpdateNameSpritePos");
      }

      if (this.bIsNameSprVisible) {
         this.fNameSprMinDistance2 = this.fNameSprMinDistance * this.fNameSprMinDistance;
         this.fNameSprMaxAngleCos = (float)Math.cos(this.fNameSprMaxAngle * Math.PI / 180.0);
         this.bIsNameSprVisible = false;
         this.cNameSpr = (Sprite)this.CreateObject("Sprite");
         this.cNameSpr.SetNoTexture();
         this.cNameSpr.ProcessMouse(false);
         this.cNameSpr.SetSize(new Vector(this.nSprSizeX, this.nSprSizeY, 0.0F));
         this.cNameSpr.SetPos(new Vector(200.0F, 200.0F, 0.0F));
         this.cNameSpr.SetTextColor(1.0F, 1.0F, 1.0F, 1.0F);
         this.cNameSpr.SetFont("MSSansSerif8");
         this.cNameSpr.SetTextPosFlags(ESpriteText.MULTILINE);
         this.AddSprite(this.cNameSpr);
         this.CallMethodEvery(this.METHOD_UpdateNameSpritePos, this.fNameSprUpdateTime);
      }
   }

   void DeleteMeshNameSprite() {
      if (this.bIsNameSprVisible) {
         this.RemoveSprite(this.cNameSpr);
         this.cNameSpr.delete();
         this.cNameSpr = null;
         this.DisableCallMethod(this.METHOD_UpdateNameSpritePos);
      }
   }

   public void InitHotSpotSystem() {
      if (this.sHotSpotClass != null) {
         GameObject[] objects = GameObject.GetObjectsFromClass(this.sHotSpotClass);
         GameObject.CrashLog("Found " + objects.length + " HotSpots of class <" + this.sHotSpotClass + ">\n");
         this.aCheckHotSpots = new CheckHotSpot[objects.length];

         for (int i = 0; i < this.aCheckHotSpots.length; i++) {
            HotSpot cHot = (HotSpot)objects[i];
            this.aCheckHotSpots[i] = new CheckHotSpot();
            this.aCheckHotSpots[i].cHotSpot = cHot;
            this.aCheckHotSpots[i].fLastDistance2 = 1.0E30F;
            this.aCheckHotSpots[i].nHotSpotID = cHot.GetUniqueID();
            cHot.fRadius2 = cHot.fRadius * cHot.fRadius;
            cHot.DeactivateOnModule();
            cHot.EnableRendering(false);
            cHot.SetFlags(4);
         }

         if (super.Role == 4) {
            this.CallMethodEvery("CheckHotSpots", this.fCheckHotSpotsInterval);
         }
      }
   }

   public void Die() {
      this.bDead = true;
   }

   void UpdateNameSpritePos() {
      if (this.IsInCameraNameSprRange()) {
         Vector vMin = new Vector();
         new Vector();
         this.cNameSpr.SetPos(new Vector(vMin.fX, vMin.fY - this.nSprSizeY, 0.0F));
         String sTxt = this.GetInfoText();
         if (sTxt.compareTo(this.sNameSprDisplayedTxt) != 0) {
            this.cNameSpr.DisplayText(sTxt);
            this.sNameSprDisplayedTxt = sTxt;
         }

         if (!this.bNameSprIsShown) {
            this.cNameSpr.Show();
            this.bNameSprIsShown = true;
         }
      } else if (this.bNameSprIsShown) {
         this.cNameSpr.Hide();
         this.bNameSprIsShown = false;
      }
   }

   public native void MakeNoise(float var1, int var2);

   public void Damage(float fDamage) {
      if (this.fHealth >= 0.0F) {
         this.fHealth -= fDamage;
         if (this.fHealth <= 0.0F) {
            this.fHealth = 0.0F;
            this.Die();
         }
      }
   }

   public void CheckHotSpots() {
      Vector vPos = this.GetPosition();

      for (int i = 0; i < this.aCheckHotSpots.length; i++) {
         if (this.aCheckHotSpots[i].cHotSpot != null) {
            float fDistance2 = vPos.Distance2(this.aCheckHotSpots[i].cHotSpot.GetPosition());
            if (this.aCheckHotSpots[i].fLastDistance2 > this.aCheckHotSpots[i].cHotSpot.fRadius2 && fDistance2 <= this.aCheckHotSpots[i].cHotSpot.fRadius2) {
               this.EnteredHotSpot(i);
               this.CallEnterHotSpot(this, this.aCheckHotSpots[i].cHotSpot);
            }

            if (this.aCheckHotSpots[i].cHotSpot != null) {
               if (this.aCheckHotSpots[i].fLastDistance2 <= this.aCheckHotSpots[i].cHotSpot.fRadius2 && fDistance2 > this.aCheckHotSpots[i].cHotSpot.fRadius2) {
                  this.LeftHotSpot(i);
                  this.CallLeaveHotSpot(this, this.aCheckHotSpots[i].cHotSpot);
               }

               this.aCheckHotSpots[i].fLastDistance2 = fDistance2;
            }
         }
      }
   }

   CheckHotSpot GetHotSpotByID(int nID) {
      for (int i = 0; i < this.aCheckHotSpots.length; i++) {
         if (this.aCheckHotSpots[i].nHotSpotID == nID) {
            return this.aCheckHotSpots[i];
         }
      }

      return null;
   }

   boolean IsInCameraNameSprRange() {
      Camera cCamera = this.GetModule().GetActiveCamera();
      Vector vCameraPos = cCamera.GetPosition();
      Vector vMeshPos = this.GetPosition();
      if (vCameraPos.Distance2(vMeshPos) < this.fNameSprMinDistance2) {
         Vector vMeshCamVect = vCameraPos;
         vMeshCamVect.Sub(vMeshPos);
         vMeshCamVect.Normalize();
         if (vMeshCamVect.Dot(cCamera.GetForwardVector()) > this.fNameSprMaxAngleCos) {
            return true;
         }
      }

      return false;
   }

   void OnCreate() {
      super.OnCreate();
      super.bActiveTrigger = false;
      this.InitializeMeshNameSprite();
      this.InitHotSpotSystem();
   }

   public void SGLoadChunk(int nChk, FileChunk cFC) {
      super.SGLoadChunk(nChk, cFC);
      if (nChk == 106) {
         this.fHealth = cFC.LoadFloat();
         this.bDead = cFC.LoadBool();
         this.fMaxHealth = cFC.LoadFloat();
         int nHotSpotsLoad = cFC.LoadInt();

         for (int i = 0; i < nHotSpotsLoad; i++) {
            float fLastDist = cFC.LoadFloat();
            int nHotSpotID = cFC.LoadInt();
            boolean bHotSpotDeleted = cFC.LoadBool();
            CheckHotSpot cCHS = this.GetHotSpotByID(nHotSpotID);
            if (cCHS == null) {
               GameObject.CrashLog(
                  "[Actor.SGLoadChunk] Actor <"
                     + this.GetUniqueID()
                     + ","
                     + this.GetName()
                     + "> hotspot <"
                     + nHotSpotID
                     + "> not on level but it's in save - skipping.\n"
               );
            } else {
               cCHS.fLastDistance2 = fLastDist;
               if (bHotSpotDeleted) {
                  cCHS.cHotSpot = null;
               }
            }
         }
      }
   }

   String GetInfoText() {
      return new String("nazwa_AI : \n" + this.GetName());
   }

   void EnteredHotSpot(int nHotSpot) {
   }
}
