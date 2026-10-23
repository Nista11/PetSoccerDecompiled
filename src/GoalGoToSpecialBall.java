public class GoalGoToSpecialBall extends GoalGoToPos {
   public void InitTest(AIFootBaller cFBaller) {
      cFBaller.m_bSpecialGoalDone = false;
      super.InitTest(cFBaller);
   }

   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return !(super.m_vStartPos.Distance(cFBaller.GetPosition()) < 50.0F);
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      } else if (!this.IsChanceToReach(cFBaller)) {
         return true;
      } else {
         return !AIMatch.IsMatchState(7) && cFBaller.HasBall() ? true : super.GoalTest(cFBaller);
      }
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      if (cFBaller.Condition()) {
         GameObject.LogLine(" go to SPECIAL BALL reached ");
      }

      cFBaller.m_bSpecialGoalDone = true;
      cFBaller.ChangeActivity("Stanie");
      if (!cFBaller.HasBall()) {
         cFBaller.m_cStrategy.SetDirToBall(cFBaller);
      }
   }

   public boolean IsChanceToReach(AIFootBaller cFBaller) {
      if (!super.IsChanceToReach(cFBaller)) {
         cFBaller.m_bSpecialGoalDone = false;
         return false;
      } else {
         return true;
      }
   }
}
