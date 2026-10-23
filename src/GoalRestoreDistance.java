public class GoalRestoreDistance extends Goal {
   FootBaller m_cFBaller = null;

   public void CalculateZ(AIFootBaller cFBaller) {
      super.CalculateZ(cFBaller);
   }

   public void InitTest(AIFootBaller cFBaller) {
      this.m_cFBaller = (FootBaller)cFBaller.m_cDecContext.m_cObject;
      super.m_bInited = true;
   }

   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return super.m_bReached;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      } else {
         int nZone = GameField.GetZoneForPoint(cFBaller.GetPosition(), -1);
         if (nZone != 3
            && nZone != 4
            && GameField.GetZoneForPointVertical(cFBaller.GetPosition()) != 6
            && GameField.GetZoneForPointVertical(cFBaller.GetPosition()) != 5) {
            Vector vDiff = new Vector(cFBaller.GetPosition());
            vDiff.Sub(this.m_cFBaller.GetPosition());
            float fDistance = vDiff.Len();
            return fDistance > cFBaller.m_cStrategy.m_fRestoreDistance;
         } else {
            return true;
         }
      }
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      cFBaller.ChangeActivity("Stanie");
   }

   void delete() {
      this.m_cFBaller = null;
      super.delete();
   }

   public void PrepareFactors(AIFootBaller cFBaller) {
      super.m_fB = 1.0F;
   }
}
