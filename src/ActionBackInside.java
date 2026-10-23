public class ActionBackInside extends Action {
   public void Inner() {
      Vector vForward = super.m_cAIFootBaller.GetForwardVector();
      vForward.Normalize();
      Vector vTemp = new Vector(GameField.cCenter.GetPosition());
      vTemp.Sub(super.m_cAIFootBaller.GetPositionVectorVolatile());
      Vector vNormal = Vector.Cross(vTemp, vForward);
      Vector vDir = Vector.Cross(vForward, vNormal);
      super.m_cAIFootBaller.ChangeActivity("Bieganie");
      super.m_cAIFootBaller.ChangeDirectionLogic(super.m_cAIFootBaller.m_cStrategy.GetActionDir(super.m_cAIFootBaller, vDir, false));
      super.Inner();
   }
}
