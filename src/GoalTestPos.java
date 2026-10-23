public class GoalTestPos extends GoalBend {
   Vector m_vStartPos = null;
   Vector m_vDestPos = null;
   float m_fPathLen = 0.0F;
   float m_fTolerance = 0.0F;
   boolean m_bBendDone = false;

   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      this.m_vStartPos = cFBaller.GetPosition();
      this.m_vDestPos = (Vector)cFBaller.m_cDecContext.m_cObject;
      Vector vDist = new Vector(this.m_vDestPos);
      cFBaller.SetLocalDest(this.m_vDestPos);
      vDist.Sub(this.m_vStartPos);
      this.m_fPathLen = vDist.Len() + 50.0F;
      this.m_fTolerance = cFBaller.m_cStrategy.m_fDestPosTolerance;
      super.m_cDirAction = cFBaller.m_cStrategy.GetActionDirToDest(cFBaller, this.m_vDestPos, true);
      this.m_bBendDone = false;
      super.m_bInited = true;
   }

   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return true;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      }

      if (!this.m_bBendDone) {
         GameObject.LogLine(cFBaller + " bend not done ");
         this.m_bBendDone = super.GoalTest(cFBaller);
         if (this.m_bBendDone) {
            GameObject.LogLine(cFBaller + " bend IS DONE");
            super.ActionAfterReached(cFBaller);
            this.ActionAfterBend(cFBaller);
         }
      }

      if (!this.m_bBendDone) {
         return false;
      }

      if (!this.IsChanceToReach(cFBaller)) {
         return true;
      }

      Vector vDist = new Vector(cFBaller.GetPosition());
      vDist.Sub(this.m_vDestPos);
      if (vDist.Len() <= this.m_fTolerance) {
         return true;
      }

      GameObject.LogLine(cFBaller + " go to pos not done yet ");
      return false;
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      GameObject.LogLine(cFBaller + " action after GO_TO_POS");
      cFBaller.ChangeActivity("Stanie");
   }

   void ActionAfterBend(AIFootBaller cFBaller) {
      GameObject.LogLine(cFBaller + "Action after bend ");
      cFBaller.ChangeActivity("Bieganie");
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
