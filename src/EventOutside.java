public class EventOutside extends Event {
   public boolean TheSameEvent(AIFootBaller cFBaller) {
      if (SoccerGame.GetSoccerModule().GetTime() > cFBaller.m_cDecContext.m_cEvent.m_fTime + 2.0F) {
         GameObject.LogLine(" OUTSIDE time TRUE: " + SoccerGame.GetSoccerModule().GetTime() + " :  start " + super.m_fTime);
         return true;
      } else {
         return false;
      }
   }

   EventOutside() {
      super.m_bSingleUpdate = true;
   }
}
