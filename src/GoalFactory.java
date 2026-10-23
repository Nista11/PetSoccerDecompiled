public class GoalFactory {
   static Goal CreateGoal(String sClassName) {
      if (sClassName.equals("Goal")) {
         return new Goal();
      }

      if (sClassName.equals("GoalRestoreDistance")) {
         return new GoalRestoreDistance();
      }

      if (sClassName.equals("GoalStop")) {
         return new GoalStop();
      }

      if (sClassName.equals("GoalValidPos")) {
         return new GoalValidPos();
      }

      if (sClassName.equals("GoalGoToBall")) {
         return new GoalGoToBall();
      }

      if (sClassName.equals("GoalBackInside")) {
         return new GoalBackInside();
      }

      if (sClassName.equals("GoalLooking")) {
         return new GoalLooking();
      }

      if (sClassName.equals("GoalPass")) {
         return new GoalPass();
      }

      if (sClassName.equals("GoalForward")) {
         return new GoalForward();
      }

      if (sClassName.equals("GoalShot")) {
         return new GoalShot();
      }

      if (sClassName.equals("GoalGoToOpponent")) {
         return new GoalGoToOpponent();
      }

      if (sClassName.equals("GoalTakeBall")) {
         return new GoalTakeBall();
      }

      if (sClassName.equals("GoalReactBallTaken")) {
         return new GoalReactBallTaken();
      }

      if (sClassName.equals("GoalGoToFeint")) {
         return new GoalGoToFeint();
      }

      if (sClassName.equals("GoalFeint")) {
         return new GoalFeint();
      }

      if (sClassName.equals("GoalEndFeint")) {
         return new GoalEndFeint();
      }

      if (sClassName.equals("GoalReact")) {
         return new GoalReact();
      }

      if (sClassName.equals("GoalGoToBest")) {
         return new GoalGoToBest();
      }

      if (sClassName.equals("GoalDefence")) {
         return new GoalDefence();
      }

      if (sClassName.equals("GoalReceiveBall")) {
         return new GoalReceiveBall();
      }

      if (sClassName.equals("GoalAvoidCrowd")) {
         return new GoalAvoidCrowd();
      }

      if (sClassName.equals("GoalStabilization")) {
         return new GoalStabilization();
      }

      if (sClassName.equals("GoalAvoidCollision")) {
         return new GoalAvoidCollision();
      }

      if (sClassName.equals("GoalGoToPos")) {
         return new GoalGoToPos();
      }

      if (sClassName.equals("GoalGoToSpecialBall")) {
         return new GoalGoToSpecialBall();
      }

      if (sClassName.equals("GoalSpecialBall")) {
         return new GoalSpecialBall();
      }

      if (sClassName.equals("GoalReceiveBallReferee")) {
         return new GoalReceiveBallReferee();
      }

      if (sClassName.equals("GoalSignReferee")) {
         return new GoalSignReferee();
      }

      if (sClassName.equals("GoalFreeTime")) {
         return new GoalFreeTime();
      }

      if (sClassName.equals("GoalKick")) {
         return new GoalKick();
      }

      if (sClassName.equals("GoalBend")) {
         return new GoalBend();
      }

      GameObject.LogLine("I can not create the class: " + sClassName);
      return null;
   }

   static Goal CreateGoal(Goal cGoal) {
      Goal cNewGoal = CreateGoal(cGoal.getClass().getName());
      if (cNewGoal != null) {
         cNewGoal.m_nId = cGoal.m_nId;
         cNewGoal.m_fP = cGoal.m_fP;
         cNewGoal.m_fB = cGoal.m_fB;
         cNewGoal.m_fS = cGoal.m_fS;
         cNewGoal.m_fSN = cGoal.m_fSN;
         cNewGoal.m_fD = cGoal.m_fD;
         cNewGoal.m_f_pP_defense = cGoal.m_f_pP_defense;
         cNewGoal.m_f_pP_center = cGoal.m_f_pP_center;
         cNewGoal.m_f_pP_attack = cGoal.m_f_pP_attack;
         cNewGoal.m_f_pB_defense = cGoal.m_f_pB_defense;
         cNewGoal.m_f_pB_center = cGoal.m_f_pB_center;
         cNewGoal.m_f_pB_attack = cGoal.m_f_pB_attack;
         cNewGoal.m_f_pS_defense = cGoal.m_f_pS_defense;
         cNewGoal.m_f_pS_center = cGoal.m_f_pS_center;
         cNewGoal.m_f_pS_attack = cGoal.m_f_pS_attack;
         cNewGoal.m_f_pSN_defense = cGoal.m_f_pSN_defense;
         cNewGoal.m_f_pSN_center = cGoal.m_f_pSN_center;
         cNewGoal.m_f_pSN_attack = cGoal.m_f_pSN_attack;
         cNewGoal.m_f_pD_defense = cGoal.m_f_pD_defense;
         cNewGoal.m_f_pD_center = cGoal.m_f_pD_center;
         cNewGoal.m_f_pD_attack = cGoal.m_f_pD_attack;
         cNewGoal.m_cAction = cGoal.m_cAction;
      }

      return cNewGoal;
   }
}
