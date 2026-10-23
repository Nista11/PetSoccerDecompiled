public class GoalBackInside extends Goal {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 0.7F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.m_bInited = true;
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      return !super.m_bInited
         ? false
         : cFBaller.GetZone() != 3
            && cFBaller.GetZone() != 4
            && GameField.GetZoneForPointVertical(cFBaller.GetPosition()) != 6
            && GameField.GetZoneForPointVertical(cFBaller.GetPosition()) != 5;
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      GameObject.LogLine(" ch: b_col");
      cFBaller.ChangeActivity("Stanie");
   }
}
