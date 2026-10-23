public class AIDinoReferee extends AIReferee {
   void UpdateExtents() {
      super.vMeshExtents = new Vector(100.0F, 105.0F, 240.0F);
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
