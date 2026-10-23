public class MultiSoundDummy extends MeshObject {
   String[] m_FileNames = null;
   float fMinTime = 1.0F;
   float fMaxTime = 5.0F;

   public void InitSound() {
      this.DisableCallMethod("PlayRandomSound");
      this.CallMethodIn("PlayRandomSound", SoccerGame.GetRandom(this.fMinTime, this.fMaxTime));
   }

   public void PlayRandomSound() {
      if (this.m_FileNames != null) {
         int rnd = SoccerGame.GetRandom(0, 100);
         if (this.m_FileNames.length > 0) {
            rnd %= this.m_FileNames.length;
            if (this.m_FileNames[rnd] != null) {
               this.PlaySound(this.m_FileNames[rnd]);
            }
         }
      }

      this.CallMethodIn("PlayRandomSound", SoccerGame.GetRandom(this.fMaxTime, this.fMinTime));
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
