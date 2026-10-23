public class EventBestPos extends Event {
   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return cFBaller.HasGoal(16) && cFBaller.GoalUnreached()
         ? false
         : SoccerGame.GetSoccerModule().GetTime() > cFBaller.m_cDecContext.m_cEvent.m_fTime + cFBaller.m_cStrategy.m_fPassChanceTime;
   }

   EventBestPos() {
      super.m_bSingleUpdate = true;
   }
}
