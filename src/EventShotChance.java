public class EventShotChance extends Event {
   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return cFBaller.m_cDecContext.m_cGoal != null && cFBaller.m_cDecContext.m_cGoal.m_nId == 6 && !cFBaller.m_cDecContext.m_cGoal.m_bReached
         ? false
         : SoccerGame.GetSoccerModule().GetTime() > super.m_fTime + cFBaller.m_cStrategy.m_fPassChanceTime;
   }

   EventShotChance() {
      super.m_bSingleUpdate = true;
   }
}
