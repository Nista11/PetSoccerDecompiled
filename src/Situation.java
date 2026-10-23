public class Situation {
   float m_fFreedom = 0.0F;
   float m_fOpportunity = 0.0F;
   float m_fGateDistance = 0.0F;
   float m_fAccess = 0.0F;
   float m_fSituation = 0.0F;

   float Calculate(AIFootBaller cAIFootBaller) {
      if (this.m_fAccess < 0.1) {
         this.m_fOpportunity = 0.0F;
      } else {
         this.m_fOpportunity = cAIFootBaller.m_cStrategy.m_f_pGateDistance * this.m_fGateDistance + cAIFootBaller.m_cStrategy.m_f_pAccess * this.m_fAccess;
      }

      if (this.m_fFreedom < 0.1) {
         float fGateDistInfluence = 0.0F;
      } else {
         float var3 = this.m_fGateDistance;
      }

      this.m_fSituation = this.m_fFreedom * cAIFootBaller.m_cStrategy.m_f_pSw + this.m_fOpportunity * cAIFootBaller.m_cStrategy.m_f_pSp;
      return this.m_fSituation;
   }

   public String toString() {
      String sResult = " S: " + this.m_fSituation;
      sResult = sResult + " sw(" + this.m_fFreedom + "),";
      sResult = sResult + "sp(" + this.m_fOpportunity + ")";
      sResult = sResult + "fDist(" + this.m_fGateDistance + ")";
      return sResult + "fAcces(" + this.m_fAccess + ")";
   }

   Situation() {
   }

   float GetValue() {
      return this.m_fSituation;
   }
}
