public class GoalBend extends GoalReact {
   FootBaller.DirAction m_cDirAction = null;

   public void CalculateZ(AIFootBaller cFBaller) {
      super.m_fZ = 1.0F;
   }

   public void InitTest(AIFootBaller cFBaller) {
      this.m_cDirAction = (FootBaller.DirAction)cFBaller.GetObject();
      super.InitTest(cFBaller);
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      if (!super.m_bInited) {
         return false;
      } else {
         return !super.m_cAction.m_bDone ? false : super.GoalTest(cFBaller);
      }
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
      super.ActionAfterReached(cFBaller);
   }

   void delete() {
      if (this.m_cDirAction != null) {
         this.m_cDirAction.delete();
      }

      this.m_cDirAction = null;
      super.delete();
   }
}
