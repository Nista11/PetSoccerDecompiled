public class DecisionContext {
   static final int NOBODY = 0;
   static final int MY_TEAM = 1;
   static final int OPPONENT_TEAM = 2;
   int m_nAIFootBallerType = -1;
   boolean m_bActive = false;
   int m_nBallPossesor = 0;
   Situation m_cSituation = null;
   float m_fPassAcces = 0.0F;
   Goal m_cGoal = null;
   Event m_cEvent = null;
   Object m_cObject = null;

   DecisionContext() {
      this.m_cSituation = new Situation();
   }

   void delete() {
      if (this.m_cGoal != null) {
         this.m_cGoal.delete();
      }

      this.m_cGoal = null;
      if (this.m_cEvent != null) {
         this.m_cEvent.delete();
      }

      this.m_cEvent = null;
      if (this.m_cObject instanceof AIFootBaller.Shot) {
         ((AIFootBaller.Shot)this.m_cObject).delete();
      }

      this.m_cObject = null;
      this.m_cSituation = null;
   }
}
