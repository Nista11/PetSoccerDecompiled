public class GoalAvoidCrowd extends GoalGoToPos {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.m_vStartPos = cFBaller.GetPosition();
      Vector vGateCenter = null;
      boolean bRightSide = false;
      if (cFBaller.m_nTeam == 0) {
         vGateCenter = GameField.cGateLeft.GetPosition();
         bRightSide = false;
      } else {
         vGateCenter = GameField.cGateRight.GetPosition();
         bRightSide = true;
      }

      float fRightSideDist = cFBaller.GetPosition().fX - vGateCenter.fX;
      super.m_vDestPos = new Vector(vGateCenter);
      if (bRightSide) {
         super.m_vDestPos.fZ = super.m_vDestPos.fZ - cFBaller.m_cStrategy.m_fGoalKeeperDistGate;
      } else {
         super.m_vDestPos.fZ = super.m_vDestPos.fZ + cFBaller.m_cStrategy.m_fGoalKeeperDistGate;
      }

      if (fRightSideDist > 0.0F) {
         super.m_vDestPos.fX = super.m_vDestPos.fX - GameField.m_fGateWidth;
      } else {
         super.m_vDestPos.fX = super.m_vDestPos.fX + GameField.m_fGateWidth;
      }

      Vector vDist = new Vector(super.m_vDestPos);
      vDist.Sub(super.m_vStartPos);
      super.m_fPathLen = vDist.Len();
      super.m_fTolerance = cFBaller.m_cStrategy.m_fDestPosTolerance;
      super.m_bInited = true;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      } else if (!this.IsChanceToReach(cFBaller)) {
         return true;
      } else {
         return cFBaller.HasBall() && cFBaller.m_cStrategy.IsFBDistanceOpp(cFBaller) ? super.GoalTest(cFBaller) : true;
      }
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      GameObject.LogLine(" ch: c_col");
      cFBaller.ChangeActivity("Stanie");
   }
}
