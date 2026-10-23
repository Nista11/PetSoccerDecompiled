public class AIBullReferee extends AIReferee {
   void UpdateExtents() {
      super.vMeshExtents = new Vector(101.0F, 85.0F, 101.0F);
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
