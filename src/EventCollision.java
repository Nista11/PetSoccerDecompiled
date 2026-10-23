public class EventCollision extends Event {
   public boolean TheSameEvent(AIFootBaller cFBaller) {
      if (cFBaller.m_cDecContext.m_cGoal != null && cFBaller.m_cDecContext.m_cGoal.m_nId == 21 && !cFBaller.m_cDecContext.m_cGoal.m_bReached) {
         return false;
      } else if (SoccerGame.GetSoccerModule().GetTime() > cFBaller.m_cDecContext.m_cEvent.m_fTime + 2.0F) {
         GameObject.LogLine(" PassChance time TRUE: " + SoccerGame.GetSoccerModule().GetTime() + " :  start " + super.m_fTime);
         return true;
      } else {
         return false;
      }
   }
}
