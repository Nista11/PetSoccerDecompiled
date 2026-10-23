public class ActionPass extends Action {
   boolean m_bPassDone = false;

   public void Inner() {
      this.m_bPassDone = false;
      Vector vDestPos = ((GoalPass)super.m_cAIFootBaller.GetGoal()).m_vDestPos;
      AIFootBaller cDestFB = ((GoalPass)super.m_cAIFootBaller.GetGoal()).m_cDestFB;
      if (super.m_cAIFootBaller.IsGoalKeeper()) {
         if (vDestPos != null) {
            super.m_cAIFootBaller.PassDestPosition(cDestFB, vDestPos, false);
            GameObject.LogLine(" GK action: sel dest pos");
         } else if (super.m_cAIFootBaller.PassDirBall(false, Strategy.m_fSpecialBallScopeGK) == null) {
            super.m_cAIFootBaller.KickGoalKeeperForward();
            GameObject.LogLine(" GK action: sel kickforward");
         }
      } else if (vDestPos != null) {
         super.m_cAIFootBaller.PassDestPosition(cDestFB, vDestPos, false);
      } else {
         GameObject.LogLine("m_vDestPos " + vDestPos);
      }

      this.m_bPassDone = true;
   }
}
