public class EventActiveDistance extends Event {
   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return !cFBaller.IsDoingFeint();
   }

   EventActiveDistance() {
      super.m_bSingleUpdate = true;
   }
}
