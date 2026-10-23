public class AISystem {
   Strategy m_cStrategy = null;
   java.util.Vector m_vEvents = null;
   java.util.Vector m_vGoals = null;
   String m_sFileName = null;
   static int PROFILE_Proces = 0;
   static int PROFILE_Run = 0;

   boolean CheckEvent(AIFootBaller cAIFootBaller, int nEventInd) {
      if (cAIFootBaller.HasEvent(nEventInd)) {
         if (!cAIFootBaller.m_cDecContext.m_cEvent.TheSameEvent(cAIFootBaller)) {
            if (Condition(cAIFootBaller)) {
               GameObject.LogLine(cAIFootBaller + " the same event in event ");
            }

            return false;
         }

         if (cAIFootBaller.GetGoal() != null && cAIFootBaller.GoalUnreached() && !cAIFootBaller.m_cDecContext.m_cGoal.TheSameEvent(cAIFootBaller)) {
            if (Condition(cAIFootBaller)) {
               GameObject.LogLine(cAIFootBaller + " the same event in goal ");
            }

            return false;
         }
      }

      switch (nEventInd) {
         case 0:
            if (!cAIFootBaller.m_cStrategy.m_bAIThink && !cAIFootBaller.IsUserControled()) {
               return false;
            } else {
               if (cAIFootBaller.HasBall() && cAIFootBaller.IsDoingFeint()) {
                  return false;
               }

               return true;
            }
         case 1:
            if (cAIFootBaller.IsGoalKeeper() && cAIFootBaller.HasSpecialGoal()) {
               return false;
            } else if (cAIFootBaller.IsReferee()) {
               return true;
            } else if (cAIFootBaller.HasFocus()) {
               return false;
            } else if (cAIFootBaller.IsActive()) {
               return false;
            } else if (cAIFootBaller.IsGoalKeeper() && cAIFootBaller.HasBall()) {
               return false;
            } else if (cAIFootBaller.IsGoalKeeper() && (cAIFootBaller.HasGoal(3) || cAIFootBaller.HasGoal(9)) && cAIFootBaller.GoalUnreached()) {
               return false;
            } else {
               if (cAIFootBaller.HasGoal(0) && cAIFootBaller.GoalUnreached()) {
                  FootBaller cFBSec = (FootBaller)cAIFootBaller.m_cDecContext.m_cObject;
                  if (Math.abs(cFBSec.GetPosition().fZ - cAIFootBaller.GetPosition().fZ) > this.m_cStrategy.m_fMinDistFBallers) {
                     return true;
                  }

                  if (cFBSec.GetDistanceTo(cAIFootBaller.m_vValidPos) < this.m_cStrategy.m_fRestoreDistance) {
                     return false;
                  }
               }

               if (cAIFootBaller.HasGoal(4) && cAIFootBaller.GoalUnreached()) {
                  return false;
               } else {
                  int nZone = GameField.GetZoneForPoint(cAIFootBaller.m_vValidPos, -1);
                  if (nZone != 3
                     && nZone != 4
                     && GameField.GetZoneForPointVertical(cAIFootBaller.m_vValidPos) != 6
                     && GameField.GetZoneForPointVertical(cAIFootBaller.m_vValidPos) != 5) {
                     if (cAIFootBaller.HasGoal(5) && cAIFootBaller.GoalUnreached() && SoccerModule.m_cMatch.IsBallPossesor()) {
                        return false;
                     }

                     if (cAIFootBaller.IsKickMark()) {
                        return false;
                     }

                     if (cAIFootBaller.HasGoal(16) && cAIFootBaller.m_cTeam.IsPossesor() && !cAIFootBaller.GoalUnreached()) {
                        return false;
                     }

                     return true;
                  }

                  return false;
               }
            }
         case 2:
            if (!cAIFootBaller.m_cStrategy.m_bAIThink && !cAIFootBaller.IsUserControled()) {
               return false;
            } else if (cAIFootBaller.HasFocus()) {
               return false;
            } else if (GameField.m_cBall.IsOutside() && AIMatch.IsMatchState(0)) {
               return false;
            } else {
               if (!cAIFootBaller.IsActive() && !cAIFootBaller.IsHelpBallAttacker() && !cAIFootBaller.IsGoalKeeper() && !SoccerModule.m_cMatch.IsWaiting()) {
                  return false;
               }

               return true;
            }
         case 3:
            return true;
         case 4:
            if (!cAIFootBaller.m_cStrategy.m_bAIThink) {
               return false;
            } else if (cAIFootBaller.IsGoalKeeper()) {
               return true;
            } else {
               if (cAIFootBaller.HasBall()) {
                  return true;
               }

               return false;
            }
         case 5:
            if (!cAIFootBaller.m_cStrategy.m_bAIThink && !cAIFootBaller.IsUserControled()) {
               return false;
            } else {
               AIFootBaller cBallOwner = GameField.m_cBall.m_cCurOwner;
               if (cBallOwner != null && cBallOwner.Busy()) {
                  return false;
               }

               return true;
            }
         case 6:
            if (cAIFootBaller.IsKickMark()) {
               if (Condition(cAIFootBaller)) {
                  GameObject.LogLine(cAIFootBaller + " active but kickmark ");
               }

               return false;
            }

            return true;
         case 7:
            return true;
         case 8:
            if (!cAIFootBaller.m_cStrategy.m_bAIThink) {
               return false;
            } else {
               if (!cAIFootBaller.HasBall()) {
                  return false;
               }

               return true;
            }
         case 9:
            if (!cAIFootBaller.HasBall()) {
               return false;
            }

            return true;
         case 10:
            return true;
         case 11:
         default:
            return false;
         case 12:
            if (!cAIFootBaller.m_cStrategy.m_bAIThink) {
               return false;
            } else if (cAIFootBaller.HasBall() && !cAIFootBaller.IsUserControled() || !cAIFootBaller.IsActive()) {
               return true;
            }
         case 13:
            if (cAIFootBaller.IsGoalKeeper() && !cAIFootBaller.HasSpecialGoal()) {
               return true;
            }

            return false;
         case 14:
            return true;
         case 15:
            if (cAIFootBaller.IsGoalKeeper()) {
               return true;
            }

            return false;
         case 16:
            return true;
         case 17:
            return true;
         case 18:
            return true;
         case 19:
            return true;
         case 20:
            if (cAIFootBaller.IsReferee()) {
               return true;
            }

            return false;
         case 21:
            return true;
         case 22:
            return true;
         case 23:
            return true;
      }
   }

   void AddGoal(Goal cGoal) {
      this.m_vGoals.addElement(cGoal);
   }

   Goal GetGoal(int nInd) {
      return (Goal)this.m_vGoals.elementAt(nInd);
   }

   AISystem() {
      this.m_vEvents = new java.util.Vector();
      this.m_vGoals = new java.util.Vector();
      this.m_cStrategy = new Strategy();
   }

   void AddEvent(Event cEv) {
      this.m_vEvents.addElement(cEv);
   }

   Event GetEvent(int nInd) {
      return (Event)this.m_vEvents.elementAt(nInd);
   }

   void Load() {
      if (this.m_sFileName == null) {
         GameObject.CrashLog("You haven't fixed a script file name !\n");
      } else {
         ParseKeyword root = GameObject.ParseFile(this.m_sFileName);
         if (root == null) {
            GameObject.CrashLog("No file !\n");
            GameObject.LogLine("No file !\n");
         } else {
            GameObject.LogLine(" root !=null ");

            for (ParseKeyword key = root; key != null; key = key.GetNext()) {
               if (key.Equals("AI")) {
                  GameObject.LogLine(" MAM AI ");

                  for (ParseKeyword paramKey = key.GetChild(); paramKey != null; paramKey = paramKey.GetNext()) {
                     if (paramKey.Equals("Event")) {
                        GameObject.LogLine(" Event --- ");
                        String sEventClassName = paramKey.GetSParam(2);
                        Event cEvent = null;
                        cEvent = EventFactory.CreateEvent(sEventClassName);
                        if (cEvent != null) {
                           cEvent.m_nId = paramKey.GetIParam(0);
                           int nImportance = paramKey.GetIParam(1);
                           if (nImportance == 0) {
                              cEvent.m_nImportance = 0;
                           }

                           if (nImportance == 1) {
                              cEvent.m_nImportance = 1;
                           }

                           this.AddEvent(cEvent);
                        }
                     }

                     if (paramKey.Equals("Goal")) {
                        GameObject.LogLine(" Goal --- ");
                        int nGoalId = paramKey.GetIParam(0);
                        String sGoalClassName = paramKey.GetSParam(1);
                        Goal cGoal = null;
                        cGoal = GoalFactory.CreateGoal(sGoalClassName);
                        if (cGoal != null) {
                           cGoal.m_nId = nGoalId;
                           cGoal.Load(paramKey);
                           this.AddGoal(cGoal);
                        }
                     }
                  }
               }

               this.m_cStrategy.Load(key);
            }
         }
      }
   }

   void ShowParams() {
      GameObject.LogLine("");
      GameObject.LogLine("PARAMETRY AI ================");
      GameObject.LogLine("ZDARZENIA");

      for (int i = 0; i < this.m_vEvents.size(); i++) {
         Event cEv = (Event)this.m_vEvents.elementAt(i);
         cEv.Desc();
      }

      GameObject.LogLine("CELE");

      for (int i = 0; i < this.m_vGoals.size(); i++) {
         Goal cGoal = (Goal)this.m_vGoals.elementAt(i);
         GameObject.LogLine("  Goal " + cGoal.m_nId);
         if (cGoal.m_cAction != null) {
            GameObject.LogLine("   - action: " + cGoal.m_cAction.m_sName + ", atomic: " + cGoal.m_cAction.m_bAtomic);
         }

         GameObject.LogLine("    pP_defense: " + cGoal.m_f_pP_defense);
         GameObject.LogLine("    pP_center: " + cGoal.m_f_pP_center);
         GameObject.LogLine("    pP_attack: " + cGoal.m_f_pP_attack);
         GameObject.LogLine("    pB_defense: " + cGoal.m_f_pB_defense);
         GameObject.LogLine("    pB_center: " + cGoal.m_f_pB_center);
         GameObject.LogLine("    pB_attack: " + cGoal.m_f_pB_attack);
         GameObject.LogLine("    pS_defense: " + cGoal.m_f_pS_defense);
         GameObject.LogLine("    pS_center: " + cGoal.m_f_pS_center);
         GameObject.LogLine("    pS_attack: " + cGoal.m_f_pS_attack);
         GameObject.LogLine("    pSN_defense: " + cGoal.m_f_pSN_defense);
         GameObject.LogLine("    pSN_center: " + cGoal.m_f_pSN_center);
         GameObject.LogLine("    pSN_attack: " + cGoal.m_f_pSN_attack);
         GameObject.LogLine("    pD_defense: " + cGoal.m_f_pD_defense);
         GameObject.LogLine("    pD_center: " + cGoal.m_f_pD_center);
         GameObject.LogLine("    pD_attack: " + cGoal.m_f_pD_attack);
      }

      GameObject.LogLine("STRATEGIA");
      GameObject.LogLine("pS: " + this.m_cStrategy.m_f_pS);
      GameObject.LogLine("pSw: " + this.m_cStrategy.m_f_pSw);
      GameObject.LogLine("pSp: " + this.m_cStrategy.m_f_pSp);
      GameObject.LogLine("pS_gk: " + this.m_cStrategy.m_f_pS_gk);
      GameObject.LogLine("pSw_gk: " + this.m_cStrategy.m_f_pSw_gk);
      GameObject.LogLine("pSp_gk: " + this.m_cStrategy.m_f_pSp_gk);
      GameObject.LogLine("GateDistRadius: " + this.m_cStrategy.m_fGateDistRadius);
      GameObject.LogLine("FreedomBackwardDec: " + this.m_cStrategy.m_fFreedomBackwardInc);
      GameObject.LogLine("ShotOpportunity: " + this.m_cStrategy.m_fShotOpportunity);
      GameObject.LogLine("ForwardToOppAngle: " + this.m_cStrategy.m_fForwardToOppAngle);
      GameObject.LogLine("FeintDist: " + this.m_cStrategy.m_fFeintDist);
   }

   void SetFileName(String sFileName) {
      this.m_sFileName = sFileName;
   }

   static boolean Condition(FootBaller cFBaller) {
      AIFootBaller cAI = (AIFootBaller)cFBaller;
      return false;
   }

   public void RequestEvent(AIFootBaller cAIFootBaller, int nEventInd, Object m_cObject) {
      if (PROFILE_Proces == 0) {
         PROFILE_Proces = SoccerGame.GetSoccerModule().ProfileAdd("AISystem", "Proces");
         PROFILE_Run = SoccerGame.GetSoccerModule().ProfileAdd("AISystem", "Run");
      }

      if (cAIFootBaller.m_bActiveAI) {
         if (Condition(cAIFootBaller)) {
            GameObject.LogLine("EVENT " + nEventInd + " " + cAIFootBaller);
         }

         if (!cAIFootBaller.IsIdle() && (!cAIFootBaller.m_bDecisionProcess || nEventInd == 22) && !cAIFootBaller.IsDefence()) {
            if (!cAIFootBaller.CanGoalBreak()) {
               if (Condition(cAIFootBaller)) {
                  GameObject.LogLine(cAIFootBaller + " can't goal break " + cAIFootBaller.GetGoal());
               }

               if (nEventInd != 2 || !cAIFootBaller.HasGoal(21)) {
                  return;
               }

               if (cAIFootBaller.m_cCollObject != null
                  && this.m_cStrategy
                     .IsBetweenPos(cAIFootBaller.m_cCollObject.GetPositionVectorVolatile(), cAIFootBaller.GetPositionVectorVolatile(), (Vector)m_cObject)) {
                  return;
               }
            }

            if (this.CheckEvent(cAIFootBaller, nEventInd)) {
               if (Condition(cAIFootBaller)) {
                  GameObject.LogLine("EVENT checked " + nEventInd + "  " + cAIFootBaller);
               }

               SoccerGame.GetSoccerModule().ProfileBegin(PROFILE_Proces);
               cAIFootBaller.m_cDecContext.m_cEvent = EventFactory.CreateEvent(this.GetEvent(nEventInd));
               cAIFootBaller.m_cDecContext.m_cEvent.Init();
               cAIFootBaller.m_cDecContext.m_cObject = m_cObject;
               if (cAIFootBaller.m_cDecContext.m_cEvent.m_bSingleUpdate) {
                  cAIFootBaller.m_bHasSingleUpdate = true;
               }

               DecisionProcess cDecProcess = new DecisionProcess(cAIFootBaller, this);
               cAIFootBaller.m_bDecisionProcess = true;
               SoccerGame.GetSoccerModule().ProfileBegin(PROFILE_Run);
               cDecProcess.Run();
               SoccerGame.GetSoccerModule().ProfileEnd(PROFILE_Run);
               cAIFootBaller.m_bDecisionProcess = false;
               SoccerGame.GetSoccerModule().ProfileEnd(PROFILE_Proces);
            }
         } else {
            if (Condition(cAIFootBaller)) {
               GameObject.LogLine(" idle: " + cAIFootBaller.IsIdle() + "  decision: " + cAIFootBaller.m_bDecisionProcess);
            }
         }
      }
   }

   void RemoveEvent(Event cEv) {
      this.m_vEvents.removeElement(cEv);
   }

   void RemoveGoal(Goal cGoal) {
      this.m_vGoals.removeElement(cGoal);
   }

   void RemoveAllGoals() {
      this.m_vGoals.removeAllElements();
   }

   void RemoveAllEvents() {
      this.m_vEvents.removeAllElements();
   }

   void UpdateKeyCodes() {
      AIMatch cMatch = SoccerModule.m_cMatch;
      if (cMatch != null) {
         AITeam cTeamLeft = (AITeam)cMatch.m_teams[0];
         if (cTeamLeft != null) {
            cTeamLeft.UpdateKeyCodes();
         }

         AITeam cTeamRight = (AITeam)cMatch.m_teams[1];
         if (cTeamRight != null) {
            cTeamRight.UpdateKeyCodes();
         }
      }
   }

   void ShowContexts() {
   }

   public void delete() {
      for (int i = 0; i < this.m_vEvents.size(); i++) {
         ((Event)this.m_vEvents.elementAt(i)).delete();
      }

      this.m_vEvents.removeAllElements();

      for (int i = 0; i < this.m_vGoals.size(); i++) {
         ((Goal)this.m_vGoals.elementAt(i)).delete();
      }

      this.m_vGoals.removeAllElements();
      if (this.m_cStrategy != null) {
         this.m_cStrategy.delete();
      }

      this.m_cStrategy = null;
   }

   void RefreshParams() {
      if (SoccerModule.m_cMatch != null && SoccerModule.m_cMatch.m_bInited) {
         SoccerModule.m_cMatch.RestartGame(-1);
      }

      this.RemoveAllEvents();
      this.RemoveAllGoals();
      this.Load();
      GameObject.LogLine("AI params REFRESHED");
   }
}
