public class AIBearReferee extends AIReferee {
   void UpdateExtents() {
      super.vMeshExtents = new Vector(59.5F, 100.0F, 59.5F);
      super.UpdateExtents();
   }

   public void OnCreate() {
      super.OnCreate();
   }

   public void GoLive() {
      GameObject.LogLine("Jestem w GoLive");
      super.m_currContext.SetValue("Emocje", "Spokojny", super.m_advSpace);
      super.GoLive();
   }
}
