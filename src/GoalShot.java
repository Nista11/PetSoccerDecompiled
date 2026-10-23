public class GoalShot extends Goal {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 0.5F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.m_bInited = true;
   }

   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return true;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      return super.m_bInited;
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      if (cFBaller.HasFocus()) {
         cFBaller.UpdateMovement();
      }
   }
}
