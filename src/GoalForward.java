public class GoalForward extends Goal {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.CalculateZ(cFBaller);
   }

   public void InitTest(AIFootBaller cFBaller) {
      ((ActionForward)super.m_cAction).m_vDestPos = cFBaller.m_cStrategy.CalculateForwardPos(cFBaller);
      super.m_bInited = true;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      return !super.m_bInited ? false : false;
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
   }

   public void PrepareFactors(AIFootBaller cFBaller) {
      super.PrepareFactors(cFBaller);
   }
}
