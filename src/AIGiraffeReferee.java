public class AIGiraffeReferee extends AIReferee {
   void UpdateExtents() {
      super.vMeshExtents = new Vector(90.0F, 147.0F, 90.0F);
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
