public class GoalTakeBall extends GoalReact {
   boolean m_bAttack = false;

   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   void RealTakeBall(AIFootBaller cFBaller) {
      Ball cBall = GameField.m_cBall;
      float fAttachPos = cBall.GetPosition().Distance(cFBaller.GetPosition());
      if (fAttachPos > cFBaller.fCanAttachBallDistance) {
         fAttachPos = cFBaller.fCanAttachBallDistance;
      }

      float fHeighPosDiff = cBall.GetPosition().fY - cFBaller.GetPosition().fY;
      cBall.SetPosition(new Vector(0.0F, fHeighPosDiff, fAttachPos));
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      }

      if (!super.m_cAction.m_bDone) {
         return false;
      }

      if (cFBaller.HasBall() && cFBaller.m_bIsFalling && super.m_bFirstPartDone) {
         this.RealTakeBall(cFBaller);
      }

      return super.GoalTest(cFBaller);
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      if (cFBaller.m_bBallTakenSucces && cFBaller.HasBall() && !cFBaller.m_bIsFalling) {
         this.RealTakeBall(cFBaller);
      }

      super.ActionAfterReached(cFBaller);
   }
}
