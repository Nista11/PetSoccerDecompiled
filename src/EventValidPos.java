public class EventValidPos extends Event {
   public boolean TheSameEvent(AIFootBaller cFBaller) {
      if (cFBaller.HasGoal(5) && cFBaller.GoalUnreached()) {
         return false;
      }

      if (!cFBaller.HasGoal(2)) {
         return true;
      }

      if (!(cFBaller.m_cDecContext.m_cObject instanceof Vector)) {
         return true;
      }

      Vector vOldValidPos = (Vector)cFBaller.m_cDecContext.m_cObject;
      Vector vNewValidPos = cFBaller.m_vValidPos;
      float fDiff = cFBaller.GetPosition().Distance(vNewValidPos);
      float fDiffSec = vOldValidPos.Distance(vNewValidPos);
      if (cFBaller.IsGoalKeeper()) {
         if (fDiffSec >= cFBaller.m_cStrategy.m_fMinChangeValidPosDiffGK) {
            return true;
         }
      } else {
         float fScope = cFBaller.m_cStrategy.m_fMinChangeValidPosDiff;
         if (cFBaller.IsReferee()) {
            fScope = (float)(fScope * 1.5);
         }

         if (fDiff >= fScope && fDiffSec >= fScope) {
            return true;
         }
      }

      return false;
   }
}
