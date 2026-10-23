public class GoalAvoidCollision extends GoalGoToPos {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.m_vDestPos = cFBaller.m_cStrategy.GetNextPoint(cFBaller);
      super.m_vStartPos = cFBaller.GetPosition();
      super.m_fTolerance = cFBaller.m_cStrategy.m_fDestPosTolerance / 2.0F;
      Vector vDist = new Vector(super.m_vDestPos);
      vDist.Sub(super.m_vStartPos);
      super.m_fPathLen = vDist.Len();
      super.m_fTime = SoccerGame.GetSoccerModule().GetTime();
      super.m_bInited = true;
   }

   GoalAvoidCollision() {
      super.m_bCanBreak = false;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      } else if (!this.IsChanceToReach(cFBaller)) {
         return true;
      } else {
         return SoccerGame.GetSoccerModule().GetTime() - super.m_fTime > 3.0F ? true : super.GoalTest(cFBaller);
      }
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      cFBaller.ResetGoal();
      cFBaller.ChangeActivity("Stanie");
      if (AIMatch.IsMatchState(0)) {
         cFBaller.m_cStrategy.SetDirToBall(cFBaller);
      }

      if (SoccerModule.m_cMatch.IsStabilizationNew()) {
         cFBaller.SetStabilization();
      }
   }
}
