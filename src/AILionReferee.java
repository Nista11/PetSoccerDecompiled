public class AILionReferee extends AIReferee {
   void UpdateExtents() {
      super.vMeshExtents = new Vector(62.0F, 88.0F, 62.0F);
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
