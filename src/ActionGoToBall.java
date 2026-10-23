public class ActionGoToBall extends ActionGoToPos {
   public void Inner() {
      Vector vDest = ((GoalGoToBall)super.m_cAIFootBaller.GetGoal()).m_vDestPos;
      Vector vDist = new Vector(super.m_cAIFootBaller.GetPosition());
      vDist.Sub(vDest);
      if (vDist.Len() <= super.m_cAIFootBaller.m_cStrategy.m_fDestPosTolerance) {
         super.m_bDone = true;
      } else {
         super.Inner();
      }
   }
}
