public class DecisionProcess {
   AISystem m_cAISystem = null;
   Strategy m_cStrategy = null;
   AIFootBaller m_cAIFootBaller = null;
   java.util.Vector m_vPossibleGoals = null;
   float m_fEntireZ = 0.0F;
   Goal m_cNewGoal = null;
   static int PROFILE_Proces = 0;
   static int PROFILE_Run = 0;
   static int PROFILE_Identify = 0;
   static int PROFILE_Estimate = 0;
   static int PROFILE_PerformAction = 0;

   void PerfomAction() {
      Action cAction = ActionFactory.CreateAction(this.m_cAIFootBaller.m_cDecContext.m_cGoal.m_cAction.getClass().getName());
      cAction.m_cAIFootBaller = this.m_cAIFootBaller;
      cAction.m_bAtomic = this.m_cAIFootBaller.m_cDecContext.m_cGoal.m_cAction.m_bAtomic;
      cAction.m_sName = this.m_cAIFootBaller.m_cDecContext.m_cGoal.m_cAction.m_sName;
      this.m_cAIFootBaller.m_cDecContext.m_cGoal.m_cAction = cAction;
      this.m_cAIFootBaller.m_cDecContext.m_cGoal.InitTest(this.m_cAIFootBaller);
      cAction.Enter();
   }

   void AddGoal(Goal cPatternGoal) {
      Goal cGoal = GoalFactory.CreateGoal(cPatternGoal);
      this.m_vPossibleGoals.addElement(cGoal);
   }

   DecisionProcess(AIFootBaller cAIFootBaller, AISystem cAI) {
      this.m_cAISystem = cAI;
      this.m_cStrategy = cAI.m_cStrategy;
      this.m_cAIFootBaller = cAIFootBaller;
      this.m_vPossibleGoals = new java.util.Vector();
      if (PROFILE_Proces == 0) {
         PROFILE_Identify = SoccerGame.GetSoccerModule().ProfileAdd("DecProcess", "Identify");
         PROFILE_Estimate = SoccerGame.GetSoccerModule().ProfileAdd("DecProcess", "Estimate");
         PROFILE_PerformAction = SoccerGame.GetSoccerModule().ProfileAdd("DecProcess", "PerformAction");
      }

      SoccerGame.IncDecProc();
   }

   void GoalsIdentify() {
      int nSize = this.m_cAISystem.m_vGoals.size();

      for (int i = 0; i < nSize; i++) {
         Goal cPatternGoal = (Goal)this.m_cAISystem.m_vGoals.elementAt(i);
         boolean bPossible = true;
         switch (cPatternGoal.m_nId) {
            case 0:
               bPossible = false;
               break;
            case 1:
            case 15:
            case 24:
            default:
               bPossible = false;
               break;
            case 2:
               if (!this.m_cAIFootBaller.HasEvent(1)) {
                  bPossible = false;
               }
               break;
            case 3:
               if (!this.m_cAIFootBaller.HasEvent(2)) {
                  bPossible = false;
               }
               break;
            case 4:
               if (!this.m_cAIFootBaller.HasEvent(3)) {
                  bPossible = false;
               }
               break;
            case 5:
               if (!this.m_cAIFootBaller.HasEvent(1) || this.m_cAIFootBaller.IsGoalKeeper() || this.m_cAIFootBaller.IsReferee()) {
                  bPossible = false;
               } else if (!this.m_cAIFootBaller.IsReferee()) {
                  if (this.m_cAIFootBaller.m_cTeam.IsPossesor() && this.m_cAIFootBaller.m_nType == 0) {
                     bPossible = false;
                  }

                  if (!this.m_cAIFootBaller.m_cTeam.IsPossesor() && this.m_cAIFootBaller.m_nType == 1) {
                     bPossible = false;
                  }

                  if (!SoccerModule.m_cMatch.IsBallPossesor()) {
                     bPossible = false;
                  }
               }
               break;
            case 6:
               if (!this.m_cAIFootBaller.HasEvent(8)
                  && !this.m_cAIFootBaller.HasEvent(4)
                  && (!this.m_cAIFootBaller.HasEvent(0) || this.m_cAIFootBaller.IsUserControled())) {
                  bPossible = false;
               }

               if (!this.m_cAIFootBaller.HasBall()) {
                  bPossible = false;
               }
               break;
            case 7:
               if (!this.m_cAIFootBaller.HasEvent(4) || this.m_cAIFootBaller.IsGoalKeeper()) {
                  bPossible = false;
               }
               break;
            case 8:
               if (!this.m_cAIFootBaller.HasEvent(9)) {
                  bPossible = false;
               }

               if (this.m_cAIFootBaller.HasEvent(4) && this.m_cAIFootBaller.m_cDecContext.m_cSituation.m_fOpportunity > this.m_cStrategy.m_fShotOpportunity) {
                  bPossible = true;
               }
               break;
            case 9:
               if (!this.m_cAIFootBaller.HasEvent(5)) {
                  bPossible = false;
               }
               break;
            case 10:
               if (this.m_cAIFootBaller.m_cDecContext.m_cEvent.m_nId != 6) {
                  bPossible = false;
               } else {
                  if (this.m_cAIFootBaller.HasBall()) {
                     bPossible = false;
                  }

                  AIFootBaller cOpponent = (AIFootBaller)this.m_cAIFootBaller.m_cDecContext.m_cObject;
                  if (cOpponent != null && cOpponent.IsSuperFeint() && !cOpponent.m_cStrategy.IsForwardToPos(cOpponent, this.m_cAIFootBaller.GetPosition())) {
                     bPossible = false;
                  }

                  if (cOpponent != null && !this.m_cAIFootBaller.m_cStrategy.CanTakeBall(this.m_cAIFootBaller, cOpponent)) {
                     bPossible = false;
                  }
               }
               break;
            case 11:
               if (this.m_cAIFootBaller.m_cDecContext.m_cEvent.m_nId != 7) {
                  bPossible = false;
               }
               break;
            case 12:
               if (!this.m_cAIFootBaller.HasBall()) {
                  bPossible = false;
               }

               if (!this.m_cAIFootBaller.HasEvent(0)) {
                  bPossible = false;
               } else if (!this.m_cAIFootBaller.IsSuperFeint()) {
                  if (!this.m_cAIFootBaller
                        .m_cStrategy
                        .IsForwardToPos(this.m_cAIFootBaller, ((AIFootBaller)this.m_cAIFootBaller.m_cDecContext.m_cObject).GetPosition())
                     || ((AIFootBaller)this.m_cAIFootBaller.m_cDecContext.m_cObject).IsGoalKeeper()) {
                     bPossible = false;
                  }

                  if (this.m_cAIFootBaller.HasGoal(14) && this.m_cAIFootBaller.GoalUnreached()) {
                     bPossible = false;
                  }
               }
               break;
            case 13:
               if (!this.m_cAIFootBaller.HasEvent(6)) {
                  bPossible = false;
               } else if (this.m_cAIFootBaller.IsDoingFeint((AIFootBaller)this.m_cAIFootBaller.m_cDecContext.m_cObject)) {
                  bPossible = true;
               } else {
                  if (this.m_cAIFootBaller.IsUserControled() && !this.m_cAIFootBaller.HasFocus() && this.m_cAIFootBaller.IsDoingFeint()) {
                     this.m_cAIFootBaller.ChangeActivity("Stanie");
                     this.m_cAIFootBaller.m_cTeam.SetFocus(this.m_cAIFootBaller, false);
                     this.m_cAIFootBaller.UpdateMovement();
                     this.m_cAIFootBaller.ResetFeint();
                     this.m_cAIFootBaller.ResetFight();
                  }

                  bPossible = false;
               }
               break;
            case 14:
               if (!this.m_cAIFootBaller.HasEvent(10)) {
                  bPossible = false;
               }
               break;
            case 16:
               if (!this.m_cAIFootBaller.HasEvent(12)) {
                  bPossible = false;
               }
               break;
            case 17:
               if (!this.m_cAIFootBaller.HasEvent(13)) {
                  bPossible = false;
               }
               break;
            case 18:
               if (!this.m_cAIFootBaller.HasEvent(14)) {
                  bPossible = false;
               }

               if (this.m_cAIFootBaller.IsReferee()) {
                  bPossible = false;
               }
               break;
            case 19:
               if (!this.m_cAIFootBaller.HasEvent(15)) {
                  bPossible = false;
               }
               break;
            case 20:
               if (!this.m_cAIFootBaller.HasEvent(16)) {
                  bPossible = false;
               }
               break;
            case 21:
               if (!this.m_cAIFootBaller.HasEvent(17)) {
                  bPossible = false;
               }
               break;
            case 22:
               if (!this.m_cAIFootBaller.HasEvent(18)) {
                  bPossible = false;
               }
               break;
            case 23:
               if (!this.m_cAIFootBaller.HasEvent(19)) {
                  bPossible = false;
               }
               break;
            case 25:
               if (!this.m_cAIFootBaller.HasEvent(20)) {
                  bPossible = false;
               }
               break;
            case 26:
               if (!this.m_cAIFootBaller.HasEvent(21)) {
                  bPossible = false;
               }
               break;
            case 27:
               if (!this.m_cAIFootBaller.HasEvent(22)) {
                  bPossible = false;
               }
               break;
            case 28:
               if (!this.m_cAIFootBaller.HasEvent(23)) {
                  bPossible = false;
               }
         }

         if (bPossible) {
            this.AddGoal(cPatternGoal);
         }
      }
   }

   void Run() {
      SoccerGame.GetSoccerModule().ProfileBegin(PROFILE_Identify);
      this.GoalsIdentify();
      SoccerGame.GetSoccerModule().ProfileEnd(PROFILE_Identify);
      if (this.m_vPossibleGoals.size() != 0) {
         if (AISystem.Condition(this.m_cAIFootBaller)) {
            GameObject.Log(this.m_cAIFootBaller + " Dec: " + this.m_cAIFootBaller.m_cDecContext.m_cEvent.m_nId);
         }

         this.GoalsEfficacyEstimate(this.m_cAIFootBaller);
         SoccerGame.GetSoccerModule().ProfileBegin(PROFILE_Estimate);
         this.ProbabilityEstimate();
         SoccerGame.GetSoccerModule().ProfileEnd(PROFILE_Estimate);
         if (this.m_fEntireZ != 0.0F) {
            this.SelectGoal();
            if (this.m_cAIFootBaller.HasEvent(8) && this.m_cNewGoal.m_nId != 6) {
               SoccerGame.game.GetCommentator().CommentPassChanceReject();
            }

            if (this.m_cNewGoal != null && this.m_cNewGoal.SelectionConfirm()) {
               this.m_cAIFootBaller.m_cDecContext.m_cGoal = this.m_cNewGoal;
               SoccerGame.GetSoccerModule().ProfileBegin(PROFILE_PerformAction);
               this.PerfomAction();
               SoccerGame.GetSoccerModule().ProfileEnd(PROFILE_PerformAction);
            }
         }
      }
   }

   void GoalsEfficacyEstimate(AIFootBaller cFBaller) {
      int nSize = this.m_vPossibleGoals.size();

      for (int i = 0; i < nSize; i++) {
         Goal cGoal = (Goal)this.m_vPossibleGoals.elementAt(i);
         cGoal.PrepareFactors(cFBaller);
         cGoal.CalculateZ(cFBaller);
      }
   }

   void ProbabilityEstimate() {
      this.m_fEntireZ = 0.0F;
      int nSize = this.m_vPossibleGoals.size();

      for (int i = 0; i < nSize; i++) {
         Goal cGoal = (Goal)this.m_vPossibleGoals.elementAt(i);
         this.m_fEntireZ = this.m_fEntireZ + cGoal.m_fZ;
      }

      if (this.m_fEntireZ != 0.0F) {
         for (int i = 0; i < nSize; i++) {
            Goal cGoal = (Goal)this.m_vPossibleGoals.elementAt(i);
            cGoal.m_fProbability = cGoal.m_fZ / this.m_fEntireZ;
            if (AISystem.Condition(this.m_cAIFootBaller)) {
               GameObject.Log("[ Goal " + cGoal.m_nId + " : " + cGoal.m_fZ + " ]");
            }
         }
      }
   }

   void ShowGoals() {
      int nSize = this.m_vPossibleGoals.size();

      for (int i = 0; i < nSize; i++) {
         Goal cGoal = (Goal)this.m_vPossibleGoals.elementAt(i);
      }
   }

   void RemoveAllGoals() {
      this.m_vPossibleGoals.removeAllElements();
   }

   void delete() {
      if (this.m_cAISystem != null) {
         this.m_cAISystem.delete();
      }

      this.m_cAISystem = null;
      if (this.m_cStrategy != null) {
         this.m_cStrategy.delete();
      }

      this.m_cStrategy = null;
      this.m_cAIFootBaller = null;
      this.RemoveAllGoals();
      if (this.m_cNewGoal != null) {
         this.m_cNewGoal.delete();
      }

      this.m_cNewGoal = null;
   }

   void SelectGoal() {
      float fRnd = GameObject.RandomFloat(this.m_fEntireZ);
      float fSum = 0.0F;
      Goal nSelGoal = null;
      int nSize = this.m_vPossibleGoals.size();

      for (int i = 0; i < nSize; i++) {
         Goal cGoal = (Goal)this.m_vPossibleGoals.elementAt(i);
         fSum += cGoal.m_fZ;
         if (fRnd <= fSum) {
            nSelGoal = cGoal;
            break;
         }
      }

      nSelGoal.Desc();
      if (AISystem.Condition(this.m_cAIFootBaller)) {
         GameObject.Log(" -> Selection: Goal " + nSelGoal.m_nId);
         GameObject.LogLine("");
      }

      this.m_cNewGoal = nSelGoal;
   }
}
