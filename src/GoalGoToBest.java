public class GoalGoToBest extends GoalGoToPos {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 0.5F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.InitTest(cFBaller);
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      } else {
         return !this.IsChanceToReach(cFBaller) ? true : super.GoalTest(cFBaller);
      }
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      if (!cFBaller.HasBall()) {
         cFBaller.ChangeActivity("Stanie");
         cFBaller.m_cStrategy.SetDirToBall(cFBaller);
      }
   }
}
