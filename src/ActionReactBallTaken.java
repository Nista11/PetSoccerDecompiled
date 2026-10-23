public class ActionReactBallTaken extends ActionReact {
   AIFootBaller m_cOpponent = null;

   public void Inner() {
      super.m_cAIFootBaller.StartIdle();
      super.m_cAIFootBaller.ResetFeint();
      if (super.m_cAIFootBaller.IsUserControled()) {
         super.m_cAIFootBaller.m_cTeam.SetFocus(null, false);
      }

      this.m_cOpponent = (AIFootBaller)super.m_cAIFootBaller.m_cDecContext.m_cObject;
      super.m_cAIFootBaller.m_bIsFalling = true;
      super.m_cAIFootBaller.m_bHasToInteria = true;
      if (this.m_cOpponent.m_cStrategy.IsForwardToPos(super.m_cAIFootBaller, this.m_cOpponent.GetPosition())) {
         super.m_cAIFootBaller.SetReactType("upadek_w_tyl");
      } else {
         super.m_cAIFootBaller.SetReactType("upadek_w_przod");
      }

      if (!super.m_cAIFootBaller.m_bWasCommentAfterBallTaken) {
         SoccerGame.game.GetCommentator().CommentReactBallTaken(super.m_cAIFootBaller.m_bIsFalling);
      }

      super.Inner();
      super.m_bDone = true;
   }

   void delete() {
      this.m_cOpponent = null;
      super.delete();
   }
}
