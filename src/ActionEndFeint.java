public class ActionEndFeint extends Action {
   public void Inner() {
      super.m_cAIFootBaller
         .ChangeDirectionLogic(
            super.m_cAIFootBaller
               .m_cStrategy
               .GetActionDirToDest(super.m_cAIFootBaller, ((GoalEndFeint)super.m_cAIFootBaller.m_cDecContext.m_cGoal).m_vDestPos, false)
         );
      super.m_cAIFootBaller.ChangeActivity("Bieganie");
      GameObject.LogLine(" END FEINT");
      super.Inner();
   }
}
