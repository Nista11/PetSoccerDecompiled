public class EventFactory {
   static Event CreateEvent(String sClassName) {
      if (sClassName.equals("Event")) {
         return new Event();
      }

      if (sClassName.equals("EventDistance")) {
         return new EventDistance();
      }

      if (sClassName.equals("EventValidPos")) {
         return new EventValidPos();
      }

      if (sClassName.equals("EventBallToCatch")) {
         return new EventBallToCatch();
      }

      if (sClassName.equals("EventOutside")) {
         return new EventOutside();
      }

      if (sClassName.equals("EventGetBall")) {
         return new EventGetBall();
      }

      if (sClassName.equals("EventOpponentGetBall")) {
         return new EventOpponentGetBall();
      }

      if (sClassName.equals("EventActiveDistance")) {
         return new EventActiveDistance();
      }

      if (sClassName.equals("EventBallTaken")) {
         return new EventBallTaken();
      }

      if (sClassName.equals("EventPassChance")) {
         return new EventPassChance();
      }

      if (sClassName.equals("EventShotChance")) {
         return new EventShotChance();
      }

      if (sClassName.equals("EventEndFeint")) {
         return new EventEndFeint();
      }

      if (sClassName.equals("EventReact")) {
         return new EventReact();
      }

      if (sClassName.equals("EventBestPos")) {
         return new EventBestPos();
      }

      if (sClassName.equals("EventShot")) {
         return new EventShot();
      }

      if (sClassName.equals("EventBallToReceive")) {
         return new EventBallToReceive();
      }

      if (sClassName.equals("EventCrowd")) {
         return new EventCrowd();
      }

      if (sClassName.equals("EventStabilization")) {
         return new EventStabilization();
      }

      if (sClassName.equals("EventCollision")) {
         return new EventCollision();
      }

      if (sClassName.equals("EventPosToReach")) {
         return new EventPosToReach();
      }

      if (sClassName.equals("EventSpecialBall")) {
         return new EventSpecialBall();
      }

      if (sClassName.equals("EventSignReferee")) {
         return new EventSignReferee();
      }

      if (sClassName.equals("EventFreeTime")) {
         return new EventFreeTime();
      }

      if (sClassName.equals("EventKick")) {
         return new EventKick();
      }

      if (sClassName.equals("EventBend")) {
         return new EventBend();
      }

      GameObject.LogLine("I can not create the class: " + sClassName);
      return null;
   }

   static Event CreateEvent(Event cEvent) {
      Event cNewEvent = CreateEvent(cEvent.getClass().getName());
      if (cNewEvent != null) {
         cNewEvent.m_nId = cEvent.m_nId;
         cNewEvent.m_nImportance = cEvent.m_nImportance;
      }

      return cNewEvent;
   }
}
