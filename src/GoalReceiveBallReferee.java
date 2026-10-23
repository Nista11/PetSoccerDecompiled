public class GoalReceiveBallReferee extends GoalReact {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      } else {
         return !super.m_cAction.m_bDone ? false : super.GoalTest(cFBaller);
      }
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      super.ActionAfterReached(cFBaller);
   }
}
