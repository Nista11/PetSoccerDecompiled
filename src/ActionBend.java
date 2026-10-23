public class ActionBend extends ActionReact {
   public void Inner() {
      super.m_cAIFootBaller.StartIdle();
      super.m_cAIFootBaller.m_bHasToInteria = false;
      super.m_cAIFootBaller.m_bEmptyReact = false;
      super.m_cAIFootBaller.m_bIsFalling = false;
      super.m_cAIFootBaller.m_bJumping = false;
      super.m_cAIFootBaller.m_bHeadShot = false;
      super.m_cAIFootBaller.m_bEmptyReact = false;
      GoalBend cGoal = (GoalBend)super.m_cAIFootBaller.GetGoal();
      FootBaller.DirAction cDirAction = cGoal.m_cDirAction;
      super.m_cAIFootBaller.SetReactType("strzal");
      super.Inner();
      super.m_bDone = true;
   }
}
