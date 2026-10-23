public class GoalDefence extends GoalReact {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      } else if (cFBaller.m_bDefenceNone) {
         return true;
      } else {
         return !super.m_cAction.m_bDone ? false : super.GoalTest(cFBaller);
      }
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      cFBaller.ResetDefence();
      cFBaller.SetInteraction(GameField.m_cBall, true);
      super.ActionAfterReached(cFBaller);
   }
}
