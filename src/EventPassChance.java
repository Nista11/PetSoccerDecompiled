public class EventPassChance extends Event {
   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return cFBaller.m_cDecContext.m_cGoal != null && cFBaller.m_cDecContext.m_cGoal.m_nId == 6 && !cFBaller.m_cDecContext.m_cGoal.m_bReached
         ? false
         : SoccerGame.GetSoccerModule().GetTime() > cFBaller.m_cDecContext.m_cEvent.m_fTime + cFBaller.m_cStrategy.m_fPassChanceTime;
   }

   EventPassChance() {
      super.m_bSingleUpdate = true;
   }

   void Init() {
      super.Init();
   }
}
