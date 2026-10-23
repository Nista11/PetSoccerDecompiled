public class InputAction {
   static final int _INPUT_JOY_1 = 0;
   static final int _INPUT_JOY_2 = 1;
   static final int _INPUT_KEY = 3;
   static int _ACTIONS_NUM = 6;
   static final int _ACTION_PASS = 0;
   static final int _ACTION_SHOT = 1;
   static final int _ACTION_FEINT = 2;
   static final int _ACTION_TURN = 3;
   static final int _ACTION_SUPER = 4;
   static final int _ACTION_SPECIAL_BALL = 5;
   static int _PLUS = 1;
   static int _MINUS = -1;
   int m_iDeviceType = -1;
   int m_iActionType = -1;
   TeamController m_controller = null;

   InputAction(int iDeviceType, int iActionType, TeamController controller) {
      this.m_iDeviceType = iDeviceType;
      this.m_iActionType = iActionType;
      this.m_controller = controller;
   }

   void Translate(int iDevice, int iID, boolean bState) {
   }

   void Translate(int iDeviceType, int iAxis, float fValue) {
   }

   void delete() {
      this.m_controller = null;
   }
}
