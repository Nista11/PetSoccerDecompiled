public class StopAction extends Action {
   public void Inner() {
      super.m_cAIFootBaller.ChangeActivity("Stanie");
      super.Inner();
   }

   void Desc() {
   }

   public void Enter() {
      this.Inner();
   }

   public void Exit() {
   }
}
