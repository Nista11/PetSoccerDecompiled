public class EventFreeTime extends Event {
   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return !cFBaller.GoalUnreached();
   }
}
