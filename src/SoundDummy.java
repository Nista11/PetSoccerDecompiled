public class SoundDummy extends MeshObject {
   String sSound = null;
   int nSound = -1;
   float m_Min = 0.0F;
   float m_Max = 0.0F;

   public void InitSound() {
      if (this.nSound == -1 && this.sSound != null) {
         if (this.m_Min == 0.0F && this.m_Max == 0.0F) {
            this.nSound = super.AttachSound(this.sSound);
         } else {
            this.nSound = super.AttachSound(this.sSound, this.m_Min, this.m_Max);
         }
      }
   }

   public void OnCreate() {
      this.SetPhysicsType(0);
      this.SetPhysicsActive(false);
      this.EnableRendering(false);
      this.SetCollFlags(28672);
      this.ClearFlag(1);
      this.ClearFlag(8);
      this.ClearFlag(32);
   }
}
