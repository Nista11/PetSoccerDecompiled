public class Action {
   AIFootBaller m_cAIFootBaller = null;
   boolean m_bAtomic = false;
   String m_sName = "Akcja standardowa";
   boolean m_bDone = false;

   public void Inner() {
      this.Exit();
   }

   Action() {
      SoccerGame.IncAction();
   }

   void Desc() {
   }

   public void Enter() {
      this.Inner();
   }

   public void Exit() {
   }

   void delete() {
      this.m_cAIFootBaller = null;
   }
}
