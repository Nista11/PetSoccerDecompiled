public class ActionRestoreDistance extends Action {
   public void Inner() {
      FootBaller cFBaller = null;
      cFBaller = (FootBaller)super.m_cAIFootBaller.m_cDecContext.m_cObject;
      Vector vDiff = new Vector(super.m_cAIFootBaller.GetPosition());
      vDiff.Sub(cFBaller.GetPosition());
      vDiff.Normalize();
      Vector vForward = super.m_cAIFootBaller.GetForwardVector();
      vForward.Normalize();
      Vector vNormal = Vector.Cross(vForward, vDiff);
      Vector vDir = Vector.Cross(vNormal, vForward);
      super.m_cAIFootBaller.ChangeActivity("Bieganie");
      super.m_cAIFootBaller.ChangeDirectionLogic(super.m_cAIFootBaller.m_cStrategy.GetActionDir(super.m_cAIFootBaller, vDir, false));
      super.Inner();
   }

   public void Enter() {
      super.m_cAIFootBaller.ChangeActivity("Stanie");
      super.Enter();
   }
}
