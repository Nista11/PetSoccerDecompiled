public class ActionSignReferee extends ActionReact {
   public void Inner() {
      super.m_cAIFootBaller.m_bHasToInteria = false;
      super.m_cAIFootBaller.m_bIsFalling = true;
      super.m_cAIFootBaller.SetReactType("sedzia_daje_znak");
      GameField.m_cBall.PlaySound("Whistle.wav");
      super.Inner();
      super.m_bDone = true;
   }
}
