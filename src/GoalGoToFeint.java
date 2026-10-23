public class GoalGoToFeint extends GoalGoToPos {
   AIFootBaller m_cOpponent = null;

   public void InitTest(AIFootBaller cFBaller) {
      this.m_cOpponent = (AIFootBaller)cFBaller.m_cDecContext.m_cObject;
      super.m_vDestPos = this.m_cOpponent.GetPosition();
      super.m_vStartPos = cFBaller.GetPosition();
      super.m_fTolerance = cFBaller.m_cStrategy.m_fDestPosTolerance;
      Vector vDist = new Vector(super.m_vDestPos);
      vDist.Sub(super.m_vStartPos);
      super.m_fPathLen = vDist.Len();
      super.m_bInited = true;
   }

   GoalGoToFeint() {
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      } else {
         return !this.IsChanceToReach(cFBaller) ? true : super.GoalTest(cFBaller);
      }
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      cFBaller.ResetFeint();
   }

   void delete() {
      this.m_cOpponent = null;
      super.delete();
   }

   public void PrepareFactors(AIFootBaller cFBaller) {
      super.m_fS = 0.5F;
   }
}
