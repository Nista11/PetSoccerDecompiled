public class GoalValidPos extends GoalGoToPos {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.InitTest(cFBaller);
      super.m_bInited = true;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      }

      if (!this.IsChanceToReach(cFBaller)) {
         return true;
      }

      Vector vDist = new Vector(cFBaller.GetPosition());
      vDist.Sub(super.m_vDestPos);
      float fTolerance;
      if (cFBaller.IsGoalKeeper()) {
         fTolerance = cFBaller.m_cStrategy.m_fValidPosToleranceGK;
      } else {
         fTolerance = cFBaller.m_cStrategy.m_fValidPosTolerance;
      }

      return vDist.Len() <= fTolerance;
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      cFBaller.ChangeActivity("Stanie");
      if (GameField.m_cBall.IsOutside()) {
         cFBaller.m_cStrategy.SetDirToCenter(cFBaller);
      } else {
         cFBaller.m_cStrategy.SetDirToBall(cFBaller);
      }
   }
}
