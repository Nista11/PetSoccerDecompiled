public class ActionReact extends Action {
   public void Inner() {
      super.m_cAIFootBaller.StartIdle();
      if (!super.m_cAIFootBaller.m_bEmptyReact) {
         super.m_cAIFootBaller.SetNoDone();
         super.m_cAIFootBaller.SetFight(((GoalReact)super.m_cAIFootBaller.GetGoal()).m_cOpponent);
      }

      if (super.m_cAIFootBaller.IsUserControled() && super.m_cAIFootBaller.HasFocus()) {
         super.m_cAIFootBaller.m_cTeam.SetFocus(null, false);
      }

      if (super.m_cAIFootBaller.m_bEmptyReact) {
         super.m_cAIFootBaller.m_bEmptyReact = false;
      } else {
         if (super.m_cAIFootBaller.m_bIsFalling) {
            super.m_cAIFootBaller.ChangeActivity("Reakcja_z_upadkiem");
         } else {
            super.m_cAIFootBaller.ChangeActivity("Reakcja");
         }
      }
   }
}
