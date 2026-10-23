public class ActionFactory {
   static Action CreateAction(String sClassName) {
      if (sClassName.equals("Action")) {
         return new Action();
      }

      if (sClassName.equals("ActionRestoreDistance")) {
         return new ActionRestoreDistance();
      }

      if (sClassName.equals("StopAction")) {
         return new StopAction();
      }

      if (sClassName.equals("ActionValidPos")) {
         return new ActionValidPos();
      }

      if (sClassName.equals("ActionGoToBall")) {
         return new ActionGoToBall();
      }

      if (sClassName.equals("ActionBackInside")) {
         return new ActionBackInside();
      }

      if (sClassName.equals("ActionLooking")) {
         return new ActionLooking();
      }

      if (sClassName.equals("ActionPass")) {
         return new ActionPass();
      }

      if (sClassName.equals("ActionForward")) {
         return new ActionForward();
      }

      if (sClassName.equals("ActionShot")) {
         return new ActionShot();
      }

      if (sClassName.equals("ActionGoToOpponent")) {
         return new ActionGoToOpponent();
      }

      if (sClassName.equals("ActionTakeBall")) {
         return new ActionTakeBall();
      }

      if (sClassName.equals("ActionReactBallTaken")) {
         return new ActionReactBallTaken();
      }

      if (sClassName.equals("ActionGoToFeint")) {
         return new ActionGoToFeint();
      }

      if (sClassName.equals("ActionFeint")) {
         return new ActionFeint();
      }

      if (sClassName.equals("ActionEndFeint")) {
         return new ActionEndFeint();
      }

      if (sClassName.equals("ActionReact")) {
         return new ActionReact();
      }

      if (sClassName.equals("ActionGoToBest")) {
         return new ActionGoToBest();
      }

      if (sClassName.equals("ActionDefence")) {
         return new ActionDefence();
      }

      if (sClassName.equals("ActionReceiveBall")) {
         return new ActionReceiveBall();
      }

      if (sClassName.equals("ActionAvoidCrowd")) {
         return new ActionAvoidCrowd();
      }

      if (sClassName.equals("ActionStabilization")) {
         return new ActionStabilization();
      }

      if (sClassName.equals("ActionAvoidCollision")) {
         return new ActionAvoidCollision();
      }

      if (sClassName.equals("ActionGoToPos")) {
         return new ActionGoToPos();
      }

      if (sClassName.equals("ActionSpecialBall")) {
         return new ActionSpecialBall();
      }

      if (sClassName.equals("ActionReceiveBallReferee")) {
         return new ActionReceiveBallReferee();
      }

      if (sClassName.equals("ActionSignReferee")) {
         return new ActionSignReferee();
      }

      if (sClassName.equals("ActionFreeTime")) {
         return new ActionFreeTime();
      }

      if (sClassName.equals("ActionKick")) {
         return new ActionKick();
      }

      if (sClassName.equals("ActionBend")) {
         return new ActionBend();
      }

      GameObject.LogLine("I can not create the class: " + sClassName);
      return null;
   }
}
