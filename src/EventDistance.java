public class EventDistance extends Event {
   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return cFBaller.HasGoal(12) && cFBaller.GoalUnreached() ? false : !cFBaller.IsDoingFeint();
   }

   EventDistance() {
      super.m_bSingleUpdate = true;
   }
}
