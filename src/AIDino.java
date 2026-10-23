public class AIDino extends AIFootBaller {
   void UpdateExtents() {
      super.vMeshExtents = new Vector(100.0F, 105.0F, 240.0F);
      super.UpdateExtents();
   }

   public void OnCreate() {
      super.OnCreate();
      super.m_fBallDribbleDistance = -10.0F;
   }

   public void GoLive() {
      GameObject.LogLine("Jestem w GoLive");
      super.m_currContext.SetValue("Emocje", "Spokojny", super.m_advSpace);
      super.GoLive();
   }
}
