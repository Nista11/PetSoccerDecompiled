public class GoalFeint extends GoalGoToPos {
   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      super.m_vDestPos = new Vector(cFBaller.m_cFeint.m_vFeintPos);
      super.m_vStartPos = cFBaller.GetPosition();
      super.m_fTolerance = cFBaller.m_cStrategy.m_fDestPosTolerance / 2.0F;
      Vector vDist = new Vector(super.m_vDestPos);
      vDist.Sub(super.m_vStartPos);
      super.m_fPathLen = vDist.Len();
      super.m_bInited = true;
   }

   GoalFeint() {
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      } else if (cFBaller.m_cFeint == null) {
         return true;
      } else {
         return !this.IsChanceToReach(cFBaller) ? true : super.GoalTest(cFBaller);
      }
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      if (cFBaller.IsUserControled()) {
         cFBaller.ChangeActivity("Stanie");
         cFBaller.m_cTeam.SetFocus(cFBaller, false);
         cFBaller.UpdateMovement();
      } else if (cFBaller.m_cFeint != null) {
         cFBaller.m_cAISystem.RequestEvent(cFBaller, 10, cFBaller.m_cFeint.m_vDestPos);
      }

      cFBaller.ResetFeint();
      cFBaller.ResetFight();
   }
}
