public class GoalStabilization extends GoalGoToPos {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.m_vStartPos = cFBaller.GetPosition();
      super.m_vDestPos = new Vector(cFBaller.m_vStabilizationPos);
      Vector vDist = new Vector(super.m_vDestPos);
      vDist.Sub(super.m_vStartPos);
      super.m_fPathLen = vDist.Len();
      super.m_fTolerance = cFBaller.m_cStrategy.m_fValidPosTolerance;
      super.m_bInited = true;
   }

   GoalStabilization() {
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      return !super.m_bInited ? false : super.GoalTest(cFBaller);
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      cFBaller.ChangeActivity("Stanie");
      switch (AIMatch.GetMatchState()) {
         case 1:
            if (cFBaller.IsReferee()) {
               cFBaller.ChangeDirectionLogic(cFBaller.m_cStrategy.GetActionDir(cFBaller, GameField._DIR_S, false));
            } else {
               cFBaller.ChangeDirectionLogic(cFBaller.m_cStrategy.GetActionDir(cFBaller, GameField._DIR_S, false));
            }
         case 2:
         case 3:
         case 6:
         default:
            break;
         case 4:
         case 7:
            cFBaller.m_cStrategy.SetDirToBall(cFBaller);
            break;
         case 5:
            if (!cFBaller.IsReferee()) {
               cFBaller.m_cStrategy.SetDirToBall(cFBaller);
            } else {
               cFBaller.m_cStrategy.SetDirToCenter(cFBaller);
            }
      }

      cFBaller.ResetStabilization();
   }
}
