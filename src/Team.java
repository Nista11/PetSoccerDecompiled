public class Team {
   String m_sName = null;
   int m_nSide = -1;
   Strategy m_cStrategy = null;
   FootBaller m_cActiveFootBaller = null;
   FootBaller m_cFocusFBaller = null;
   java.util.Vector m_vFootBallers = null;
   boolean m_bUserControled = false;
   int m_nAnimalType = -1;
   TeamController m_cTeamController;
   int m_nSuperFillCount = 0;
   boolean m_bSuperAvailable = true;
   boolean m_bSuperDoing = false;
   boolean m_bSuperFeint = false;
   boolean m_bSuperSpeed = false;
   AIFootBaller m_cSuperFB = null;
   float m_fSuperFeintTimeLeft = 0.0F;
   float m_fSuperSpeedTimeLeft = 0.0F;
   int m_nSuperType = 1;
   FootBaller m_cGoalKeeper = null;
   SoccerModule m_cModule = null;
   Team m_cPrevBallPossesor = null;
   UIWindow m_cHudArrow = null;
   float m_fBallSeizeTime = 0.0F;
   float m_fBallPossessionTime = 0.0F;
   float m_fEntirePossesionTime = 0.0F;
   float m_fEntireUpgradeTime = 3.0F;
   float m_fEntireStartTime = 0.0F;
   int m_nSuperCounter = 0;
   int m_nShootCounter = 0;

   void SetName(String sName) {
      this.m_sName = sName;
   }

   void SetGoalKeeper(FootBaller cFBaller) {
      this.m_cGoalKeeper = cFBaller;
   }

   void AddFootBaller(FootBaller cFootBaller) {
      cFootBaller.SetTeam(this);
      this.m_vFootBallers.addElement(cFootBaller);
   }

   FootBaller GetFootBaller(int nInd) {
      return nInd >= this.m_vFootBallers.size() ? null : (FootBaller)this.m_vFootBallers.elementAt(nInd);
   }

   void ResetSuper() {
      this.m_nSuperFillCount = 0;
      this.m_bSuperAvailable = false;
      this.m_nSuperType = this.GetRandomSuper();
      int nTeam = this.m_nSide;
      SoccerModule.GetHud().LightSuperLetters(this.m_nSuperFillCount, this.m_nSuperType, nTeam);
      this.m_fBallPossessionTime = 0.0F;
   }

   int GetRandomSuper() {
      float fRnd = GameObject.RandomFloat(100.0F);
      int nSuperType = 0;
      byte var3;
      if (fRnd >= 75.0F) {
         var3 = 0;
      } else if (fRnd >= 50.0F) {
         var3 = 1;
      } else if (fRnd >= 25.0F) {
         var3 = 2;
      } else {
         var3 = 3;
      }

      return var3;
   }

   void GiveSuper() {
      if (CoreLogic.GetPlayer().m_bSupersOn) {
         this.m_nSuperFillCount = 5;
         int nTeam = this.m_nSide;
         SoccerModule.GetHud().LightSuperLetters(this.m_nSuperFillCount, this.m_nSuperType, nTeam);
         this.m_bSuperAvailable = true;
      }
   }

   void GiveSuper(int nSuper) {
      if (CoreLogic.GetPlayer().m_bSupersOn) {
         this.m_nSuperFillCount = 5;
         int nTeam = this.m_nSide;
         this.m_nSuperType = nSuper;
         SoccerModule.GetHud().LightSuperLetters(this.m_nSuperFillCount, nSuper, nTeam);
         this.m_bSuperAvailable = true;
      }
   }

   void IncreaseSuperCounter() {
      this.m_nSuperCounter++;
   }

   public void Update() {
      if (!this.m_bSuperDoing) {
         if (!AIMatch.IsMatchState(0)) {
            if (this.m_nSide == 0) {
               this.m_cPrevBallPossesor = SoccerModule.m_cMatch.m_teams[1];
            } else {
               this.m_cPrevBallPossesor = SoccerModule.m_cMatch.m_teams[0];
            }
         } else if (this.m_cPrevBallPossesor != this.GetPossesor() && this.GetPossesor() != null) {
            this.m_cPrevBallPossesor = this.GetPossesor();
            if (this.m_cPrevBallPossesor == this) {
               this.m_fBallSeizeTime = SoccerModule.m_Mod.m_Clock.GetMatchTimeF();
               this.m_fEntireStartTime = this.m_fBallSeizeTime;
            }
         } else if (this.m_cPrevBallPossesor == this) {
            float fBallPossessionTime = SoccerModule.m_Mod.m_Clock.GetMatchTimeF() - this.m_fBallSeizeTime;
            if (fBallPossessionTime > this.m_cStrategy.m_fSuperUpgradeTime) {
               this.m_fBallSeizeTime = SoccerModule.m_Mod.m_Clock.GetMatchTimeF();
               this.IncreaseSuperFillCount();
            }

            fBallPossessionTime = SoccerModule.m_Mod.m_Clock.GetMatchTimeF() - this.m_fEntireStartTime;
            if (fBallPossessionTime < this.m_fEntireUpgradeTime && !this.m_bSuperDoing) {
               this.m_fEntireStartTime = SoccerModule.m_Mod.m_Clock.GetMatchTimeF();
               this.m_fEntirePossesionTime += fBallPossessionTime;
            }
         }
      }
   }

   void SetParams(SoccerModule cModule) {
      this.m_cModule = cModule;
   }

   void SetSuperDoing() {
      this.m_bSuperDoing = true;
   }

   FootBaller GetGoalKeeper() {
      return this.m_cGoalKeeper;
   }

   void IncreaseSuperFillCount() {
      if (!SoccerModule.m_cMatch.m_bGoldGoal && CoreLogic.GetPlayer().m_bSupersOn) {
         if (this.m_nSuperFillCount < 5) {
            this.m_nSuperFillCount++;
            int nTeam = this.m_nSide;
            SoccerModule.GetHud().LightSuperLetters(this.m_nSuperFillCount, this.m_nSuperType, nTeam);
         }

         if (this.m_nSuperFillCount == 5) {
            this.m_bSuperAvailable = true;
         }
      }
   }

   void SetSuperSpeed(AIFootBaller cFBaller) {
      SoccerModule.GetHud().FlashSuperIcon(this.m_nSide);
      this.m_fSuperSpeedTimeLeft = this.m_cStrategy.m_fSuperSpeedTime;
      this.m_cSuperFB = cFBaller;
      this.m_bSuperSpeed = true;
      cFBaller.SetSuperSpeed();
   }

   boolean IsSuperSpeed() {
      return this.m_bSuperSpeed;
   }

   void SetSuperFeint(AIFootBaller cFBaller) {
      SoccerModule.GetHud().FlashSuperIcon(this.m_nSide);
      this.m_fSuperFeintTimeLeft = this.m_cStrategy.m_fSuperFeintTime;
      this.m_bSuperFeint = true;
      this.m_cSuperFB = cFBaller;
      cFBaller.SetSuperFeint();
   }

   boolean IsSuperFeint() {
      return this.m_bSuperFeint;
   }

   void SetSide(int nSide) {
      this.m_nSide = nSide;
   }

   boolean IsPossesor() {
      return SoccerModule.m_cMatch.m_cBallPossesor == this;
   }

   AIFootBaller GetActiveFB() {
      return (AIFootBaller)this.m_cActiveFootBaller;
   }

   int GetShootCount() {
      return this.m_nShootCounter;
   }

   TeamController GetTeamController() {
      return this.m_cTeamController;
   }

   void SetUserControl(boolean bControled, KbSettings cKbSettings) {
      if (SoccerGame.m_bDebug) {
         GameObject.CrashLog("SetUserControl " + bControled + " set " + cKbSettings);
      }

      this.m_bUserControled = bControled;
      TeamController cController = null;
      if (cKbSettings != null) {
         cController = (TeamController)this.m_cModule.CreateObject("TeamController");
         cController.Init((AITeam)this, cKbSettings);
         this.SetTeamController(cController);
         this.UpdateKeyCodes();
      } else {
         cController = (TeamController)this.m_cModule.CreateObject("TeamController");
         this.SetTeamController(cController);
      }

      for (int i = 0; i < this.m_vFootBallers.size(); i++) {
         FootBaller fb = (FootBaller)this.m_vFootBallers.elementAt(i);
         if (fb != null) {
            fb.RegisterKeyRequest();
         }
      }
   }

   int GetSuperCounter() {
      return this.m_nSuperCounter;
   }

   void ResetSuperCounter() {
      this.m_nSuperCounter = 0;
   }

   void IncreaseShootCounter() {
      this.m_nShootCounter++;
   }

   void RemoveAllFootBallers() {
      int nSize = this.m_vFootBallers.size();

      for (int i = 0; i < nSize; i++) {
         FootBaller cFootBaller = (FootBaller)this.m_vFootBallers.elementAt(i);
         if (cFootBaller.m_cTeam == this) {
            cFootBaller.m_cTeam = null;
         }
      }

      this.m_vFootBallers.removeAllElements();
   }

   void SetFocus(FootBaller cFBaller, boolean bDelay) {
      if (this.m_cFocusFBaller == null || this.m_cFocusFBaller != cFBaller) {
         if ((cFBaller == null || !bDelay) && this.m_cFocusFBaller != null) {
            this.m_cFocusFBaller.SetInputFocus(false, true);
            this.m_cFocusFBaller = cFBaller;
         }

         if (cFBaller != null && this.m_bUserControled && !((AIFootBaller)cFBaller).IsGoalKeeper()) {
            if (bDelay) {
               cFBaller.DisableCallMethod("DelayFocus");
               cFBaller.CallMethodIn("DelayFocus", this.m_cStrategy.m_fFocusInteria);
            } else {
               this.m_cFocusFBaller = cFBaller;
               this.m_cFocusFBaller.SetInputFocus(true, true);
            }
         }
      }
   }

   void ClearActiveAndFocus() {
      int nSize = this.m_vFootBallers.size();

      for (int i = 0; i < nSize; i++) {
         AIFootBaller cFBaller = (AIFootBaller)this.m_vFootBallers.elementAt(i);
         cFBaller.DisableCallMethod("DelayFocus");
      }

      this.SetActive(null);
      if (this.m_bUserControled) {
         this.SetFocus(null, false);
      }
   }

   String GetDirDesc() {
      int nTempKey = this.m_cTeamController._KEY_STATES;
      int var7;
      boolean bLeft = (var7 = nTempKey & 8) != 0;
      nTempKey = this.m_cTeamController._KEY_STATES;
      int var9;
      boolean bRight = (var9 = nTempKey & 2) != 0;
      nTempKey = this.m_cTeamController._KEY_STATES;
      int var11;
      boolean bUp = (var11 = nTempKey & 1) != 0;
      nTempKey = this.m_cTeamController._KEY_STATES;
      int var13;
      boolean bDown = (var13 = nTempKey & 4) != 0;
      nTempKey = this.m_cTeamController._KEY_STATES;
      String sStr = "";
      if (bLeft) {
         sStr = sStr + " L ";
      }

      if (bRight) {
         sStr = sStr + " R ";
      }

      if (bUp) {
         sStr = sStr + " U ";
      }

      if (bDown) {
         sStr = sStr + " D ";
      }

      return sStr;
   }

   public String toString() {
      return this.m_sName;
   }

   Team() {
      this.m_vFootBallers = new java.util.Vector();
   }

   void RemoveFootBaller(FootBaller cFootBaller) {
      if (cFootBaller.m_cTeam == this) {
         cFootBaller.m_cTeam = null;
      }

      this.m_vFootBallers.removeElement(cFootBaller);
   }

   void SetTeamController(TeamController cController) {
      this.m_cTeamController = cController;
   }

   void ResetSuperDoing() {
      this.m_bSuperDoing = false;
      this.m_bSuperFeint = false;
      this.m_bSuperSpeed = false;
      this.m_cSuperFB = null;
      this.m_fBallSeizeTime = SoccerModule.m_Mod.m_Clock.GetMatchTimeF();
      this.m_fEntireStartTime = this.m_fBallSeizeTime;
   }

   Team GetPossesor() {
      return SoccerModule.m_cMatch.m_cBallPossesor;
   }

   void ResetShootCounter() {
      this.m_nShootCounter = 0;
   }

   float GetEntirePossesion() {
      return this.m_fEntirePossesionTime;
   }

   void ResetEntirePossesion() {
      this.m_fEntirePossesionTime = 0.0F;
   }

   void UpdateKeyCodes() {
      if (this.m_cTeamController != null) {
         GameObject.LogLine(this + " Zaladowalem control");
         int nSide = this.m_nSide;
         if (CoreLogic.m_bChampionships && !Match.m_cMatchData.IsPlayerHost()) {
            nSide = this.m_nSide == 0 ? 1 : 0;
         }

         if (nSide == 0) {
            this.m_cTeamController.SetLeftKey(SoccerGame.GetKb0().GetLeft());
            this.m_cTeamController.SetRightKey(SoccerGame.GetKb0().GetRight());
            this.m_cTeamController.SetUpKey(SoccerGame.GetKb0().GetUp());
            this.m_cTeamController.SetDownKey(SoccerGame.GetKb0().GetDown());
            this.m_cTeamController.SetKeyCode(0, SoccerGame.GetKb0().GetPass());
            this.m_cTeamController.SetKeyCode(1, SoccerGame.GetKb0().GetShot());
            this.m_cTeamController.SetKeyCode(2, SoccerGame.GetKb0().GetHead());
            this.m_cTeamController.SetKeyCode(4, SoccerGame.GetKb0().GetSuper());
         } else {
            this.m_cTeamController.SetLeftKey(SoccerGame.GetKb1().GetLeft());
            this.m_cTeamController.SetRightKey(SoccerGame.GetKb1().GetRight());
            this.m_cTeamController.SetUpKey(SoccerGame.GetKb1().GetUp());
            this.m_cTeamController.SetDownKey(SoccerGame.GetKb1().GetDown());
            this.m_cTeamController.SetKeyCode(0, SoccerGame.GetKb1().GetPass());
            this.m_cTeamController.SetKeyCode(1, SoccerGame.GetKb1().GetShot());
            this.m_cTeamController.SetKeyCode(2, SoccerGame.GetKb1().GetHead());
            this.m_cTeamController.SetKeyCode(4, SoccerGame.GetKb1().GetSuper());
         }
      }
   }

   int GetFootBallerCount() {
      return this.m_vFootBallers.size();
   }

   FootBaller GetFBClosestToPoint(Vector vPoint) {
      FootBaller fb = null;
      FootBaller cFbMin = null;
      float fMinDist = 0.0F;

      for (int i = 0; i < this.GetFootBallerCount(); i++) {
         fb = this.GetFootBaller(i);
         if (fb.GetZone() != 3 && fb.GetZone() != 4 && fb.GetZoneVertical() != 6 && fb.GetZoneVertical() != 5) {
            if (cFbMin == null) {
               cFbMin = fb;
               fMinDist = cFbMin.GetPosition().Distance(vPoint);
            } else {
               float fCurDist = fb.GetPosition().Distance(vPoint);
               if (fCurDist < fMinDist) {
                  cFbMin = fb;
                  fMinDist = fCurDist;
               }
            }
         }
      }

      return cFbMin;
   }

   void ResetSuperSpeed() {
      SoccerModule.GetHud().FlashSuperIconEnd(this.m_nSide);
      if (this.m_cSuperFB != null) {
         this.m_cSuperFB.ResetSuperSpeed();
      }

      this.m_fSuperSpeedTimeLeft = 0.0F;
      this.ResetSuperDoing();
   }

   void ExchangeSuperSpeed(AIFootBaller cFBaller) {
      if (this.m_bSuperSpeed && cFBaller != null) {
         if (this.m_cSuperFB != null) {
            this.m_cSuperFB.ResetSuperSpeed();
         }

         this.m_cSuperFB = cFBaller;
         this.m_cSuperFB.SetSuperSpeed();
      }
   }

   void ResetSuperFeint() {
      SoccerModule.GetHud().FlashSuperIconEnd(this.m_nSide);
      if (this.m_cSuperFB != null) {
         this.m_cSuperFB.ResetSuperFeint();
      }

      this.m_fSuperFeintTimeLeft = 0.0F;
      this.ResetSuperDoing();
   }

   void ExchangeSuperFeint(AIFootBaller cFBaller) {
      if (this.m_bSuperFeint && cFBaller != null) {
         if (this.m_cSuperFB != null) {
            this.m_cSuperFB.ResetSuperFeint();
         }

         this.m_cSuperFB = cFBaller;
         this.m_cSuperFB.SetSuperFeint();
      }
   }

   public void delete() {
      if (this.m_cStrategy != null) {
         this.m_cStrategy.delete();
      }

      this.m_cStrategy = null;
      this.m_cActiveFootBaller = null;
      this.m_cFocusFBaller = null;
      this.m_vFootBallers.removeAllElements();
      this.m_vFootBallers = null;
      this.m_cTeamController = null;
      this.m_cSuperFB = null;
      this.m_cGoalKeeper = null;
      this.m_cModule = null;
      this.m_cPrevBallPossesor = null;
      this.m_cHudArrow = null;
   }

   FootBaller SetActive(FootBaller cFBaller) {
      if (this.m_cActiveFootBaller != null && cFBaller != null && cFBaller != null && this.m_cActiveFootBaller != cFBaller) {
      }

      this.m_cActiveFootBaller = cFBaller;
      if (cFBaller != null && SoccerGame.m_bDebug) {
      }

      return this.m_cActiveFootBaller;
   }
}
