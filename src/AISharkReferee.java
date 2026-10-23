public class AISharkReferee extends AIReferee {
   void UpdateExtents() {
      super.vMeshExtents = new Vector(48.0F, 84.0F, 48.0F);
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
