public class GoalEndFeint extends Goal {
   AIFootBaller m_cOpponent = null;
   Vector m_vStartPos = null;
   Vector m_vDestPos = null;
   float m_fPathLen = 0.0F;

   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      this.m_vStartPos = cFBaller.GetPosition();
      this.m_vDestPos = (Vector)cFBaller.m_cDecContext.m_cObject;
      Vector vDist = new Vector(this.m_vDestPos);
      vDist.Sub(this.m_vStartPos);
      this.m_fPathLen = vDist.Len();
      super.m_bInited = true;
      super.m_bInited = true;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      }

      Vector vDiff = new Vector(cFBaller.GetPosition());
      vDiff.Sub(this.m_vDestPos);
      float fDistance = vDiff.Len();
      return vDiff.Len() <= cFBaller.m_cStrategy.m_fDestPosTolerance / 2.0F;
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      GameObject.LogLine(" GET ball po feint ");
      cFBaller.m_cAISystem.RequestEvent(cFBaller, 4, null);
   }

   void delete() {
      this.m_cOpponent = null;
      this.m_vStartPos = null;
      this.m_vDestPos = null;
      super.delete();
   }
}
