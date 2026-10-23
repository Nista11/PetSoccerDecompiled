public class InputAnalog extends InputAction {
   InputAnalog(int iDeviceType, int iActionType, TeamController controller) {
      super(iDeviceType, iActionType, controller);
   }

   void Translate(int iDeviceType, int iAxis, float fValue) {
      if (super.m_iDeviceType == iDeviceType) {
         AITeam cTeam = super.m_controller.m_cTeam;
         if (cTeam != null) {
            AIFootBaller cFocusFB = (AIFootBaller)cTeam.m_cFocusFBaller;
            switch (iAxis) {
               case 0:
                  if (fValue < -0.1F) {
                     super.m_controller._KEY_STATES |= 8;
                  } else if (fValue > 0.1F) {
                     super.m_controller._KEY_STATES |= 2;
                  } else {
                     super.m_controller._KEY_STATES &= -3;
                     super.m_controller._KEY_STATES &= -9;
                  }
                  break;
               case 1:
                  if (fValue > 0.1F) {
                     super.m_controller._KEY_STATES |= 4;
                  } else if (fValue < -0.1F) {
                     super.m_controller._KEY_STATES |= 1;
                  } else {
                     super.m_controller._KEY_STATES &= -5;
                     super.m_controller._KEY_STATES &= -2;
                  }
            }

            switch (super.m_iActionType) {
               case 3:
                  if (cFocusFB != null) {
                     cFocusFB.UpdateMovement();
                  }
               case 4:
               default:
                  break;
               case 5:
                  SelectionDest cSelDest = SoccerModule.m_cMatch.cSpecialBallSel;
                  if (cSelDest != null && cSelDest.IsActive() && cSelDest.m_cTeam == cTeam) {
                     cSelDest.UpdateMovement();
                  }
            }
         }
      }
   }
}
