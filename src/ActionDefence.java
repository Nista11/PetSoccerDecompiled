public class ActionDefence extends ActionReact {
   AIFootBaller m_cOpponent = null;

   public void Inner() {
      GameObject.LogLine("action defence");
      super.m_cAIFootBaller.StartIdle();
      super.m_cAIFootBaller.SetInteraction(GameField.m_cBall, false);
      super.m_cAIFootBaller.m_bHasToInteria = false;
      AIFootBaller.Shot cShot = (AIFootBaller.Shot)super.m_cAIFootBaller.m_cDecContext.m_cObject;
      if (cShot != null) {
         super.m_cAIFootBaller.m_bJumping = false;
         cShot.m_nReactType = super.m_cAIFootBaller.m_cStrategy.GetDefenceType(super.m_cAIFootBaller, cShot);
         super.m_cAIFootBaller.SetDefence(cShot);
         super.m_cAIFootBaller.m_bDefenceNone = false;
         switch (cShot.m_nReactType) {
            case 0:
               super.m_cAIFootBaller.m_cStrategy.SetDirToBall(super.m_cAIFootBaller);
               GameObject.LogLine(super.m_cAIFootBaller + "DEFENCE_NONE");
               super.m_cAIFootBaller.m_bDefenceNone = true;
               break;
            case 1:
               super.m_cAIFootBaller.m_cStrategy.SetDirForwardField(super.m_cAIFootBaller);
               super.m_cAIFootBaller.SetReactType("rzut_lewo");
               super.m_cAIFootBaller.m_bIsFalling = true;
               GameObject.LogLine(super.m_cAIFootBaller + "rzut w lewo");
               break;
            case 2:
               super.m_cAIFootBaller.m_cStrategy.SetDirForwardField(super.m_cAIFootBaller);
               super.m_cAIFootBaller.SetReactType("rzut_prawo");
               super.m_cAIFootBaller.m_bIsFalling = true;
               GameObject.LogLine(super.m_cAIFootBaller + "rzut w prawo");
               break;
            case 3:
               super.m_cAIFootBaller.m_cStrategy.SetDirToBall(super.m_cAIFootBaller);
               super.m_cAIFootBaller.SetReactType("chwyt_gora");
               super.m_cAIFootBaller.m_bIsFalling = false;
               GameObject.LogLine(super.m_cAIFootBaller + "zlapanie gora");
               break;
            case 4:
               super.m_cAIFootBaller.m_cStrategy.SetDirToBall(super.m_cAIFootBaller);
               super.m_cAIFootBaller.SetReactType("chwyt_dol");
               GameObject.LogLine(super.m_cAIFootBaller + "zlapanie dol");
               super.m_cAIFootBaller.m_bIsFalling = false;
         }

         if (cShot.m_nReactType != 0) {
            super.Inner();
            super.m_bDone = true;
         }
      }
   }

   void delete() {
      this.m_cOpponent = null;
      super.delete();
   }
}
