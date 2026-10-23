public class ActionGoToPos extends Action {
   public void Inner() {
      super.m_cAIFootBaller.ChangeActivity("Bieganie");
      super.m_cAIFootBaller
         .ChangeDirectionLogic(
            super.m_cAIFootBaller
               .m_cStrategy
               .GetActionDirToDest(super.m_cAIFootBaller, ((GoalGoToPos)super.m_cAIFootBaller.m_cDecContext.m_cGoal).m_vDestPos, false)
         );
      super.Inner();
   }
}
