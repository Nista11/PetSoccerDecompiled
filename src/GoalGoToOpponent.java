public class GoalGoToOpponent extends GoalGoToPos {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      }

      if (!cFBaller.IsActive() && !cFBaller.IsHelpAttacker() && !cFBaller.IsGoalKeeper()) {
         return true;
      }

      if (SoccerModule.m_cMatch.m_cBallPossesor != null && SoccerModule.m_cMatch.m_cBallPossesor != cFBaller.m_cTeam) {
         if (!cFBaller.IsActive() && !cFBaller.IsGoalKeeper() && cFBaller.GetDistanceTo(GameField.m_cBall) < cFBaller.m_cStrategy.m_fMinDistFBallers / 1.3) {
            cFBaller.ChangeActivity("Stanie");
            ((AITeam)cFBaller.m_cTeam).ResetHelpAttacker();
            return true;
         }

         if (!cFBaller.HasFocus() && GameField.m_cBall.GetDistanceTo(super.m_vDestPos) > 50.0F) {
            this.UpdateDirection(cFBaller);
         }

         if (cFBaller.IsGoalKeeper()) {
            Vector vGatePos = null;
            if (cFBaller.m_nTeam == 0) {
               vGatePos = GameField.cGateLeft.GetPosition();
            } else {
               vGatePos = GameField.cGateRight.GetPosition();
            }

            if (vGatePos.Distance(cFBaller.GetPosition()) > cFBaller.m_cStrategy.m_fGKAttackScope) {
               return true;
            }
         }

         return super.GoalTest(cFBaller);
      } else {
         return true;
      }
   }

   void UpdateDirection(AIFootBaller cFBaller) {
      cFBaller.ChangeDirectionLogic(cFBaller.m_cStrategy.GetActionDirToDest(cFBaller, GameField.m_cBall.GetPosition(), false));
      super.m_vDestPos = GameField.m_cBall.GetPosition();
   }
}
