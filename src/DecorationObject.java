public class DecorationObject extends MeshObject {
   public int m_nDetail = -1;

   public void OnCreate() {
      super.OnCreate();
      if (this.m_nDetail != -1) {
         int nGameDetail = SoccerGame.GetDetails();
         if (this.m_nDetail > nGameDetail) {
            this.EnableRendering(false);
            this.DeactivateOnModule();
         }
      }
   }
}
