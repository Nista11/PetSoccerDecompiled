public class AIFrogReferee extends AIReferee {
   void UpdateExtents() {
      super.vMeshExtents = new Vector(55.0F, 83.6F, 55.0F);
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
