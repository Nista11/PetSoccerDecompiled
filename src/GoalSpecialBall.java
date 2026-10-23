public class GoalSpecialBall extends GoalGoToPos {
   public void InitTest(AIFootBaller cFBaller) {
      cFBaller.m_bSpecialGoalDone = false;
      cFBaller.SetIgnoreCollision();
      super.InitTest(cFBaller);
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      } else if (AIMatch.IsMatchState(7)) {
         return true;
      } else {
         return !this.IsChanceToReach(cFBaller) ? true : super.GoalTest(cFBaller);
      }
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      cFBaller.ChangeActivity("Stanie");
      cFBaller.ChangeDirectionLogic(cFBaller.m_cStrategy.GetActionDirToDest(cFBaller, GameField.cCenter.GetPosition(), false));
      cFBaller.DoSpecialBall();
      cFBaller.m_bSpecialGoalDone = true;
      cFBaller.ResetIgnoreCollision();
   }
}
