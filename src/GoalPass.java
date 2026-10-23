public class GoalPass extends Goal {
   AIFootBaller m_cDestFB = null;
   Vector m_vDestPos = null;

   public void CalculateZ(AIFootBaller cFBaller) {
      super.CalculateZ(cFBaller);
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.m_bInited = true;
   }

   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return super.m_bReached;
   }

   boolean SelectionConfirm() {
      return true;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      return !super.m_bInited ? false : ((ActionPass)super.m_cAction).m_bPassDone;
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
   }

   void delete() {
      this.m_cDestFB = null;
      this.m_vDestPos = null;
      super.delete();
   }

   public void PrepareFactors(AIFootBaller cFBaller) {
      if (cFBaller.m_cDecContext.m_cObject instanceof AIFootBaller.Pass) {
         AIFootBaller.Pass cPass = (AIFootBaller.Pass)cFBaller.GetObject();
         this.m_vDestPos = cPass.m_vDestPos;
         this.m_cDestFB = cPass.m_cDestFB;
         super.m_fS = 0.5F;
         if (cFBaller.IsSuperSpeed() || cFBaller.IsSuperFeint()) {
            super.m_fS = 0.1F;
         }
      } else {
         float fScope = cFBaller.m_cStrategy.GetHalfFieldDistance();
         if (cFBaller.IsGoalKeeper()) {
            fScope = Strategy.m_fSpecialBallScopeGK;
         }

         AIFootBaller cDestFBaller = (AIFootBaller)cFBaller.m_cStrategy.FindBestFootBaller(cFBaller, fScope);
         if (cDestFBaller != null) {
            this.m_vDestPos = cFBaller.m_cStrategy.ChosePassPosition(cFBaller, cDestFBaller);
            this.m_cDestFB = cDestFBaller;
            if (cFBaller.HasEvent(0)) {
               super.m_fS = cFBaller.m_cStrategy.m_fPassChoiceCoef;
            } else {
               super.m_fS = 0.5F;
            }

            if (cFBaller.IsSuperSpeed() || cFBaller.IsSuperFeint()) {
               super.m_fS = 0.1F;
            }
         } else {
            super.m_fS = 0.0F;
         }
      }

      if (cFBaller.IsGoalKeeper()) {
         super.m_fS = 1.0F;
      }
   }
}
