public class AIGorillaReferee extends AIReferee {
   void UpdateExtents() {
      super.vMeshExtents = new Vector(110.0F, 72.5F, 110.0F);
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
