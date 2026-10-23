public class AITurtleReferee extends AIReferee {
   void UpdateExtents() {
      super.vMeshExtents = new Vector(51.0F, 77.4F, 51.0F);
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
