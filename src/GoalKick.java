public class GoalKick extends GoalReact {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void ActionAfterFalling(AIFootBaller cFBaller) {
      if (!AIMatch.IsMatchState(0)) {
         SoccerModule.m_cMatch.StartGameDirectly();
      }

      cFBaller.RealKick();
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
