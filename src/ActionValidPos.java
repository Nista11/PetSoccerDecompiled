public class ActionValidPos extends Action {
   public void Inner() {
      Vector vValidPos = null;
      if (super.m_cAIFootBaller.m_cDecContext.m_cGoal != null && super.m_cAIFootBaller.m_cDecContext.m_cGoal.m_nId == 2) {
         vValidPos = (Vector)super.m_cAIFootBaller.m_cDecContext.m_cObject;
      }

      if (vValidPos != null) {
         Vector vDist = new Vector(vValidPos);
         vDist.Sub(super.m_cAIFootBaller.GetPosition());
         if (!super.m_cAIFootBaller.IsGoalKeeper() && !super.m_cAIFootBaller.IsReferee()) {
            if (vDist.Len() < 175.0F
               && super.m_cAIFootBaller.m_cStrategy.IsBackwardToPos(super.m_cAIFootBaller, vValidPos)
               && !super.m_cAIFootBaller.IsReferee()) {
               Vector vDir = new Vector(vValidPos);
               vDir.Sub(super.m_cAIFootBaller.GetPosition());
               vDir.Mul(-1.0F);
               super.m_cAIFootBaller.ChangeDirectionLogic(super.m_cAIFootBaller.m_cStrategy.GetActionDir(super.m_cAIFootBaller, vDir, false));
               super.m_cAIFootBaller.GoBack(vValidPos);
            } else {
               super.m_cAIFootBaller.ChangeDirectionLogic(super.m_cAIFootBaller.m_cStrategy.GetActionDirToDest(super.m_cAIFootBaller, vValidPos, false));
               super.m_cAIFootBaller.ChangeActivity("Bieganie");
            }
         } else {
            float fStrafeScope = 100.0F;
            if (super.m_cAIFootBaller.IsReferee()) {
               fStrafeScope = 400.0F;
            }

            if (vDist.Len() < fStrafeScope) {
               super.m_cAIFootBaller.m_cStrategy.SetDirToBall(super.m_cAIFootBaller);
               if (super.m_cAIFootBaller.m_cStrategy.IsRightToPos(super.m_cAIFootBaller, vValidPos)) {
                  super.m_cAIFootBaller.StrafeRight_start(vValidPos);
               } else {
                  super.m_cAIFootBaller.StrafeRight_start(vValidPos);
               }
            } else {
               super.m_cAIFootBaller.ChangeDirectionLogic(super.m_cAIFootBaller.m_cStrategy.GetActionDirToDest(super.m_cAIFootBaller, vValidPos, false));
               super.m_cAIFootBaller.ChangeActivity("Bieganie");
            }
         }

         super.Inner();
         super.m_cAIFootBaller.CalcValidPosDeviation();
      }
   }
}
