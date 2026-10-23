public class MeshObjectToTree extends MeshObject {
   public float fScale = 1.0F;
   public float fRotation = 0.0F;

   void OnCreate() {
      Module cMod = this.GetModule();
      cMod.AddTree(super.MeshName, this.GetPosition(), this.fScale, this.fRotation, 0.0F, 100.0F, true);
      this.EnableRendering(false);
      this.DeactivateOnModule();
      this.CallMethodIn("delete", 0.0F);
   }
}
