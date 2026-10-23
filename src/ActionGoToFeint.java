public class ActionGoToFeint extends ActionGoToPos {
   public void Inner() {
      if (super.m_cAIFootBaller.HasGoal(12)) {
         if (super.m_cAIFootBaller.IsUserControled() && super.m_cAIFootBaller.HasFocus()) {
            super.m_cAIFootBaller.m_cTeam.SetFocus(null, false);
         }

         AIFootBaller.Feint cFeint = super.m_cAIFootBaller
            .m_cStrategy
            .CalcFeint(super.m_cAIFootBaller, ((GoalGoToFeint)super.m_cAIFootBaller.GetGoal()).m_cOpponent);
         super.m_cAIFootBaller.SetFeint(cFeint);
         super.Inner();
      }
   }
}
