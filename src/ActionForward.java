public class ActionForward extends Action {
   Vector m_vDestPos = null;

   public void Inner() {
      super.m_cAIFootBaller.ChangeActivity("Bieganie");
      super.m_cAIFootBaller.ChangeDirectionLogic(super.m_cAIFootBaller.m_cStrategy.GetActionDirToDest(super.m_cAIFootBaller, this.m_vDestPos, false));
   }

   void delete() {
      this.m_vDestPos = null;
      super.delete();
   }
}
