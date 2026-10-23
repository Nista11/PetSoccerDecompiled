public class ActionFeint extends ActionGoToPos {
   public void Inner() {
      if (super.m_cAIFootBaller.m_cFeint != null) {
         super.m_cAIFootBaller.SetFight(super.m_cAIFootBaller.m_cFeint.m_cOpponent);
         if (super.m_cAIFootBaller.m_cFeint.IsSucces() || super.m_cAIFootBaller.IsUserControled()) {
            SoccerGame.game.GetCommentator().CommentFeint();
         }
      }

      super.Inner();
   }
}
