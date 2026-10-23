public class GoalLooking extends Goal {
   float m_fTime = 0.0F;

   public void CalculateZ(AIFootBaller cFBaller) {
      if (!GameField.m_cBall.IsMoving() && AIMatch.IsMatchState(0)) {
         super.m_fZ = 0.4F;
      } else {
         super.m_fZ = 0.05F;
      }

      if (AIMatch.IsMatchState(6) || AIMatch.IsMatchState(7)) {
         super.m_fZ = 0.0F;
      }
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.m_bInited = true;
      this.m_fTime = SoccerGame.GetSoccerModule().GetTime();
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      return !super.m_bInited ? false : SoccerGame.GetSoccerModule().GetTime() - this.m_fTime > cFBaller.m_cStrategy.m_fLookingTime;
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      cFBaller.ChangeActivity("Stanie");
   }
}
