public class Goal {
   static final int NO_GOAL = -1;
   static final int RESTORE_DISTANCE = 0;
   static final int STOP = 1;
   static final int VALID_POS = 2;
   static final int GO_TO_BALL = 3;
   static final int BACK_INSIDE = 4;
   static final int LOOKING = 5;
   static final int PASS = 6;
   static final int FORWARD = 7;
   static final int SHOT = 8;
   static final int GO_TO_OPPONENT = 9;
   static final int TAKE_BALL = 10;
   static final int REACT_BALL_TAKEN = 11;
   static final int GO_TO_FEINT = 12;
   static final int FEINT = 13;
   static final int END_FEINT = 14;
   static final int REACT = 15;
   static final int GO_TO_BEST = 16;
   static final int DEFENCE = 17;
   static final int RECEIVE_BALL = 18;
   static final int AVOID_CROWD = 19;
   static final int STABILIZATION = 20;
   static final int AVOID_COLLISION = 21;
   static final int GO_TO_SPECIAL_BALL = 22;
   static final int SPECIAL_BALL = 23;
   static final int RECEIVE_BALL_REFEREE = 24;
   static final int SIGN_REFEREE = 25;
   static final int FREE_TIME = 26;
   static final int KICK = 27;
   static final int BEND = 28;
   float m_fTime = 0.0F;
   int m_nId = -1;
   float m_fZ = 0.0F;
   boolean m_bReached = false;
   boolean m_bInited = false;
   float m_fProbability = 0.0F;
   float m_fP = 0.0F;
   float m_fB = 0.0F;
   float m_fS = 0.0F;
   float m_fSN = 0.0F;
   float m_fD = 0.0F;
   float m_f_pP_defense = 0.0F;
   float m_f_pP_center = 0.0F;
   float m_f_pP_attack = 0.0F;
   float m_f_pB_defense = 0.0F;
   float m_f_pB_center = 0.0F;
   float m_f_pB_attack = 0.0F;
   float m_f_pS_defense = 0.0F;
   float m_f_pS_center = 0.0F;
   float m_f_pS_attack = 0.0F;
   float m_f_pSN_defense = 0.0F;
   float m_f_pSN_center = 0.0F;
   float m_f_pSN_attack = 0.0F;
   float m_f_pD_defense = 0.0F;
   float m_f_pD_center = 0.0F;
   float m_f_pD_attack = 0.0F;
   Action m_cAction = null;
   boolean m_bCanBreak = true;
   boolean m_bFight = false;

   public void CalculateZ(AIFootBaller cFBaller) {
      switch (cFBaller.GetZone()) {
         case 0:
         case 3:
         case 4:
            this.m_fZ = this.m_f_pP_defense * this.m_fP
               + this.m_f_pB_defense * this.m_fB
               + this.m_f_pS_defense * this.m_fS
               + this.m_f_pSN_defense * this.m_fSN
               + this.m_f_pD_defense * this.m_fD;
            break;
         case 1:
            this.m_fZ = this.m_f_pP_center * this.m_fP
               + this.m_f_pB_center * this.m_fB
               + this.m_f_pS_center * this.m_fS
               + this.m_f_pSN_center * this.m_fSN
               + this.m_f_pD_center * this.m_fD;
            break;
         case 2:
            this.m_fZ = this.m_f_pP_attack * this.m_fP
               + this.m_f_pB_attack * this.m_fB
               + this.m_f_pS_attack * this.m_fS
               + this.m_f_pSN_attack * this.m_fSN
               + this.m_f_pD_attack * this.m_fD;
      }
   }

   public void InitTest(AIFootBaller cFBaller) {
      this.m_fTime = SoccerGame.GetSoccerModule().GetTime();
      this.m_bInited = true;
   }

   public boolean TheSameEvent(AIFootBaller cFBaller) {
      return true;
   }

   Goal() {
      SoccerGame.IncGoal();
   }

   void Load(ParseKeyword key) {
      for (ParseKeyword paramKey = key.GetChild(); paramKey != null; paramKey = paramKey.GetNext()) {
         if (paramKey.Equals("Action")) {
            String sActionClassName = paramKey.GetSParam(0);
            int nAtomic = paramKey.GetIParam(1);
            this.m_cAction = ActionFactory.CreateAction(sActionClassName);
            if (nAtomic == 0) {
               this.m_cAction.m_bAtomic = false;
            } else {
               this.m_cAction.m_bAtomic = true;
            }
         }

         if (paramKey.Equals("pP")) {
            GameObject.LogLine("          --pP");
            float f_pP = paramKey.GetFParam(0);
            this.m_f_pP_defense = f_pP;
            this.m_f_pP_center = f_pP;
            this.m_f_pP_attack = f_pP;
         }

         if (paramKey.Equals("pP_defense")) {
            GameObject.LogLine("          --pP_defense");
            this.m_f_pP_defense = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pP_center")) {
            GameObject.LogLine("          --pP_center");
            this.m_f_pP_center = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pP_attack")) {
            GameObject.LogLine("          --pP_attack");
            this.m_f_pP_attack = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pB")) {
            float f_pB = paramKey.GetFParam(0);
            this.m_f_pB_defense = f_pB;
            this.m_f_pB_center = f_pB;
            this.m_f_pB_attack = f_pB;
         }

         if (paramKey.Equals("pB_defense")) {
            GameObject.LogLine("          --pP_defense");
            this.m_f_pB_defense = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pB_center")) {
            GameObject.LogLine("          --pP_center");
            this.m_f_pB_center = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pB_attack")) {
            GameObject.LogLine("          --pP_attack");
            this.m_f_pB_attack = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pS")) {
            float f_pS = paramKey.GetFParam(0);
            this.m_f_pS_defense = f_pS;
            this.m_f_pS_center = f_pS;
            this.m_f_pS_attack = f_pS;
         }

         if (paramKey.Equals("pS_defense")) {
            GameObject.LogLine("          --pP_defense");
            this.m_f_pS_defense = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pS_center")) {
            GameObject.LogLine("          --pP_center");
            this.m_f_pS_center = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pS_attack")) {
            GameObject.LogLine("          --pP_attack");
            this.m_f_pS_attack = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pSN")) {
            float f_pSN = paramKey.GetFParam(0);
            this.m_f_pSN_defense = f_pSN;
            this.m_f_pSN_center = f_pSN;
            this.m_f_pSN_attack = f_pSN;
         }

         if (paramKey.Equals("pSN_defense")) {
            GameObject.LogLine("          --pP_defense");
            this.m_f_pSN_defense = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pSN_center")) {
            GameObject.LogLine("          --pP_center");
            this.m_f_pSN_center = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pSN_attack")) {
            GameObject.LogLine("          --pP_attack");
            this.m_f_pSN_attack = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pD")) {
            float f_pD = paramKey.GetFParam(0);
            this.m_f_pD_defense = f_pD;
            this.m_f_pD_center = f_pD;
            this.m_f_pD_attack = f_pD;
         }

         if (paramKey.Equals("pD_defense")) {
            GameObject.LogLine("          --pP_defense");
            this.m_f_pD_defense = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pD_center")) {
            GameObject.LogLine("          --pP_center");
            this.m_f_pD_center = paramKey.GetFParam(0);
         }

         if (paramKey.Equals("pD_attack")) {
            GameObject.LogLine("          --pP_attack");
            this.m_f_pD_attack = paramKey.GetFParam(0);
         }
      }
   }

   boolean SelectionConfirm() {
      return true;
   }

   void Desc() {
   }

   boolean GoalTest(AIFootBaller cFBaller) {
      return false;
   }

   void ActionAfterReached(AIFootBaller cFBaller) {
   }

   boolean IsFight() {
      return this.m_bFight;
   }

   public boolean IsChanceToReach(AIFootBaller cFBaller) {
      return true;
   }

   void delete() {
      if (this.m_cAction != null) {
         this.m_cAction.delete();
      }

      this.m_cAction = null;
   }

   public void PrepareFactors(AIFootBaller cFBaller) {
      this.m_fD = cFBaller.m_cStrategy.GetOppGateDistance(cFBaller) / GameField.GetDiagonalLength();
      this.m_fS = cFBaller.m_cDecContext.m_cSituation.GetValue();
   }

   boolean CanBeBreak() {
      return this.m_bCanBreak;
   }

   public boolean TheSameGoal(AIFootBaller cFBaller) {
      return true;
   }
}
