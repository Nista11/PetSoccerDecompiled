public class ScriptedEventList {
   ScriptedEvent m_EventList = null;
   ScriptedEvent m_LastEvent = null;

   void AddEvent(ScriptedEvent Event) {
      ScriptedEvent current = this.m_EventList;
      ScriptedEvent last = null;

      while (current != null) {
         if (Event.m_TriggerTime <= current.m_TriggerTime) {
            Event.m_NextEvent = current;
            if (last != null) {
               last.m_NextEvent = Event;
            } else {
               this.m_EventList = Event;
            }

            return;
         }

         last = current;
         current = current.m_NextEvent;
      }

      Event.m_NextEvent = null;
      if (last != null) {
         last.m_NextEvent = Event;
      } else {
         this.m_EventList = Event;
      }

      this.m_LastEvent = Event;
   }

   boolean CheckAndActivate(float time) {
      ScriptedEvent toActivate = null;
      if (this.m_EventList != null && time >= this.m_EventList.m_TriggerTime) {
         toActivate = this.m_EventList;
         this.m_EventList = toActivate.m_NextEvent;
         if (toActivate == this.m_LastEvent) {
            this.m_LastEvent = null;
         }

         toActivate.m_NextEvent = null;
         toActivate.Activate();
         return true;
      } else {
         return false;
      }
   }

   ScriptedEvent NewEventFromNow(int nType, float fTimeDelay) {
      float fTriggerTime = fTimeDelay;
      ScriptedEvent event = new ScriptedEvent(nType, fTriggerTime);
      this.AddEvent(event);
      return event;
   }

   ScriptedEvent NewEventFromNow(int nType, float fTimeDelay, String sText, float fp1, float fp2, int np1, int np2) {
      float fTriggerTime = fTimeDelay;
      ScriptedEvent event = new ScriptedEvent(nType, fTriggerTime, sText, fp1, fp2, np1, np2);
      this.AddEvent(event);
      return event;
   }

   ScriptedEvent NewEvent(int nType, float fTriggerTime) {
      ScriptedEvent event = new ScriptedEvent(nType, fTriggerTime);
      this.AddEvent(event);
      return event;
   }

   ScriptedEvent NewEvent(int nType, float fTriggerTime, float fMaxTime) {
      ScriptedEvent event = new ScriptedEvent(nType, fTriggerTime, fMaxTime);
      this.AddEvent(event);
      return event;
   }

   ScriptedEvent NewEvent(int nType, float fTriggerTime, String sText, float fp1, float fp2, int np1, int np2) {
      ScriptedEvent event = new ScriptedEvent(nType, fTriggerTime, sText, fp1, fp2, np1, np2);
      this.AddEvent(event);
      return event;
   }

   public void delete() {
   }
}
