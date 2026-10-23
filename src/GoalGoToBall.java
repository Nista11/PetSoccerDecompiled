public class GoalGoToBall extends GoalGoToPos {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.InitTest(cFBaller);
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      }

      if (!cFBaller.HasFocus() && GameField.m_cBall.IsDestReached() && GameField.m_cBall.GetDistanceTo(super.m_vDestPos) > 50.0F) {
         this.UpdateDirection(cFBaller);
      }

      if (GameField.m_cBall.IsDestReached() && GameField.m_cBall.HasOwner()) {
         return true;
      } else if (!cFBaller.IsActive() && !cFBaller.IsHelpBallAttacker() && !cFBaller.IsGoalKeeper()) {
         return true;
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

   void UpdateDirection(AIFootBaller cFBaller) {
      cFBaller.ChangeDirectionLogic(cFBaller.m_cStrategy.GetActionDirToDest(cFBaller, GameField.m_cBall.GetPosition(), false));
      super.m_vDestPos = GameField.m_cBall.GetPosition();
   }
}
