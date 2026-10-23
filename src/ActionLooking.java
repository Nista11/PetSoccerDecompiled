public class ActionLooking extends Action {
   public void Inner() {
      Vector vDir = new Vector(GameField.m_cBall.GetPosition());
      vDir.Sub(super.m_cAIFootBaller.GetPosition());
      super.m_cAIFootBaller.ChangeDirectionLogic(super.m_cAIFootBaller.m_cStrategy.GetActionDir(super.m_cAIFootBaller, vDir, false));
      super.m_cAIFootBaller.ChangeActivity("Rozgladanie");
   }
}
