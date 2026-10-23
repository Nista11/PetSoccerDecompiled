public class ActionShot extends Action {
   public void Inner() {
      if (super.m_cAIFootBaller.IsGoalKeeper()) {
         super.m_cAIFootBaller.PassDirBall(true, Strategy.m_fSpecialBallScopeGK);
      } else {
         super.m_cAIFootBaller.Shot();
      }
   }
}
