public class ActionReceiveBallReferee extends Action {
   public void Inner() {
      super.m_cAIFootBaller.StartIdle();
      super.m_cAIFootBaller.m_bHasToInteria = false;
      Ball cBall = GameField.m_cBall;
      float fAttachPos = 0.0F;
      float fHeighPosDiff = 50.0F;
      super.m_cAIFootBaller.m_bIsFalling = false;
      super.m_cAIFootBaller.m_bJumping = false;
      super.m_cAIFootBaller.m_bHeadShot = false;
      super.m_cAIFootBaller.AttachBall(0, 0, null);
      GameField.m_cBall.SetPosition(new Vector(0.0F, fHeighPosDiff, fAttachPos));
      super.m_cAIFootBaller.SetReactType("sedzia_podnosi_pilke");
      super.Inner();
      GameObject.LogLine("Action take refereee done:");
      super.m_bDone = true;
   }
}
