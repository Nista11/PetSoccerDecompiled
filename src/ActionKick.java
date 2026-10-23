public class ActionKick extends ActionReact {
   public void Inner() {
      super.m_cAIFootBaller.StartIdle();
      super.m_cAIFootBaller.m_bHasToInteria = false;
      super.m_cAIFootBaller.m_bEmptyReact = false;
      Ball cBall = GameField.m_cBall;
      super.m_cAIFootBaller.m_bIsFalling = true;
      super.m_cAIFootBaller.m_bJumping = false;
      super.m_cAIFootBaller.m_bHeadShot = false;
      super.m_cAIFootBaller.m_bEmptyReact = false;
      super.m_cAIFootBaller.SetReactType("strzal");
      super.Inner();
      super.m_bDone = true;
   }
}
