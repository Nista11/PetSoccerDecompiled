public class GoalGoToPos extends Goal {
   Vector m_vStartPos = null;
   Vector m_vDestPos = null;
   float m_fPathLen = 0.0F;
   float m_fTolerance = 0.0F;

   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      this.m_vStartPos = cFBaller.GetPosition();
      this.m_vDestPos = (Vector)cFBaller.m_cDecContext.m_cObject;
      Vector vDist = new Vector(this.m_vDestPos);
      vDist.Sub(this.m_vStartPos);
      this.m_fPathLen = vDist.Len() + 20.0F;
      this.m_fTolerance = cFBaller.m_cStrategy.m_fDestPosTolerance;
      super.m_bInited = true;
   }

   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return true;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      }

      Vector vDist = new Vector(cFBaller.GetPosition());
      vDist.Sub(this.m_vDestPos);
      return vDist.Len() <= this.m_fTolerance;
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
   }

   public boolean IsChanceToReach(AIFootBaller cFBaller) {
      if (super.m_bReached) {
         return true;
      }

      Vector vCurrDist = new Vector(this.m_vStartPos);
      vCurrDist.Sub(cFBaller.GetPosition());
      return vCurrDist.Len() < this.m_fPathLen;
   }

   void delete() {
      this.m_vStartPos = null;
      this.m_vDestPos = null;
      super.delete();
   }
}
