public class Event {
   static final int OPTIONAL = 0;
   static final int CRITICAL = 1;
   boolean m_bSingleUpdate = false;
   int m_nId = -1;
   int m_nImportance = 0;
   float m_fTime = 0.0F;
   static final int EVENT_DISTANCE = 0;
   static final int EVENT_VALID_POS = 1;
   static final int EVENT_BALL_TO_CATCH = 2;
   static final int EVENT_OUTSIDE = 3;
   static final int EVENT_GET_BALL = 4;
   static final int EVENT_OPPONENT_GET_BALL = 5;
   static final int EVENT_ACTIVE_DISTANCE = 6;
   static final int EVENT_BALL_TAKEN = 7;
   static final int EVENT_PASS_CHANCE = 8;
   static final int EVENT_SHOT_CHANCE = 9;
   static final int EVENT_END_FEINT = 10;
   static final int EVENT_REACT = 11;
   static final int EVENT_BEST_POS = 12;
   static final int EVENT_SHOT = 13;
   static final int EVENT_BALL_TO_RECEIVE = 14;
   static final int EVENT_CROWD = 15;
   static final int EVENT_STABILIZATION = 16;
   static final int EVENT_COLLISION = 17;
   static final int EVENT_POS_TO_REACHED = 18;
   static final int EVENT_SPECIAL_BALL = 19;
   static final int EVENT_SIGN_REFEREE = 20;
   static final int EVENT_FREE_TIME = 21;
   static final int EVENT_KICK = 22;
   static final int EVENT_BEND = 23;

   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return true;
   }

   Event() {
      SoccerGame.IncEvent();
   }

   void Desc() {
      GameObject.LogLine("Event " + this.getClass().getName() + " id: " + this.m_nId);
   }

   void Init() {
      this.m_fTime = SoccerGame.GetSoccerModule().GetTime();
   }

   public void delete() {
   }
}
