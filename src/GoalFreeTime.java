public class GoalFreeTime extends Goal {
   float m_fTime = 0.0F;

   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.m_bInited = true;
      this.m_fTime = SoccerGame.GetSoccerModule().GetTime();
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      return !super.m_bInited ? false : SoccerGame.GetSoccerModule().GetTime() - this.m_fTime > cFBaller.m_fFreeTimeLong;
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
   }
}
