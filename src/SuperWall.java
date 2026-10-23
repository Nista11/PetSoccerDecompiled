public class SuperWall extends MeshObject {
   static final String ANIM_UP = "Wyrastanie";
   static final String ANIM_DOWN = "Chowanie";
   static final String[] m_sSuperDefenceSounds = new String[]{"data/sounds/superbramka.wav", "data/sounds/superbramkaloop.wav"};
   int m_nSuperDefenceSound = -1;
   static final int _SLIDE_NONE = 0;
   static final int _SLIDE = 1;
   int m_nSlideMode = 0;
   boolean m_bShowing = false;
   float m_fSlideInTime = 1.0F;
   float m_fDestPosY = 0.0F;
   float m_fCurPosY = 0.0F;
   float m_fSlideSpeed = 0.0F;
   float m_fFrameTime = 0.0F;
   float fLastTime = 0.0F;
   Vector m_vDestPos = null;

   public void SetPosition(Vector vPos) {
      super.SetPosition(vPos);
      this.m_fCurPosY = vPos.fY;
   }

   void SetDestPosition(Vector vDestPos) {
      this.m_vDestPos = new Vector(vDestPos);
      this.m_fDestPosY = this.m_vDestPos.fY;
   }

   boolean Slide(float destPosY, float speed, float dtime) {
      boolean ret = false;
      this.m_fCurPosY += speed * dtime;
      if (speed >= 0.0F) {
         if (this.m_fCurPosY >= destPosY) {
            this.m_fCurPosY = destPosY;
            ret = true;
            this.m_nSlideMode = 0;
         }
      } else if (this.m_fCurPosY <= destPosY) {
         this.m_fCurPosY = destPosY;
         ret = true;
         this.m_nSlideMode = 0;
      }

      Vector vCurPos = this.GetPosition();
      vCurPos.fY = this.m_fCurPosY;
      this.SetPosition(vCurPos);
      return ret;
   }

   void Hide() {
      this.fLastTime = this.GetTime();
      this.m_vDestPos.fY -= 400.0F;
      this.SetDestPosition(this.m_vDestPos);
      this.m_nSlideMode = 1;
      this.m_fSlideSpeed = (this.m_fDestPosY - this.GetPosition().fY) / this.m_fSlideInTime;
      if (this.m_nSuperDefenceSound != -1) {
         this.DetachSound(this.m_nSuperDefenceSound);
         this.m_nSuperDefenceSound = -1;
      }
   }

   void Show() {
      this.fLastTime = this.GetTime();
      this.m_nSlideMode = 1;
      this.m_fSlideSpeed = (this.m_fDestPosY - this.GetPosition().fY) / this.m_fSlideInTime;
      int nRnd = GameObject.RandomInt(100);
      nRnd %= 2;
      this.m_nSuperDefenceSound = this.AttachSound(m_sSuperDefenceSounds[nRnd]);
   }

   void OnCreate() {
      super.MeshName = "data\\meshes\\objects\\Murek.3da";
      super.OnCreate();
      this.LoadMesh();
      this.SetFlag(1);
      this.ClearFlag(256);
      this.SetFlag(32);
      this.SetCollAction(0);
      this.SetCollType(2);
      this.SetCollHandler(1024);
      this.SetPhysicsType(0);
      this.ClearFlag(4096);
      this.SetPhysicsActive(false);
      this.RegisterKeyRequest();
      this.SetLighting(false);
      this.RegisterInInteractionMap();
   }

   public void OnFrame() {
      this.m_fFrameTime = this.GetTime() - this.fLastTime;
      switch (this.m_nSlideMode) {
         case 1:
            this.Slide(this.m_fDestPosY, this.m_fSlideSpeed, this.m_fFrameTime);
         case 0:
         default:
            this.fLastTime = this.GetTime();
      }
   }
}
