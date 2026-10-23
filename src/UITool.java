public class UITool {
   static String PatternName(String sClassName) {
      if (sClassName.equals("UIMenu")) {
         return "Menu";
      } else if (sClassName.equals("UIMenuButton")) {
         return "MenuButton";
      } else if (sClassName.equals("UIButton")) {
         return "Button";
      } else if (sClassName.equals("UIControlObject")) {
         return "ControlObject";
      } else if (sClassName.equals("UIStatic")) {
         return "Static";
      } else {
         return sClassName.equals("UIWindow") ? "Window" : null;
      }
   }

   static String GetBaseClass(UIWindow cWnd) {
      if (cWnd instanceof UIMenu) {
         return "UIMenu";
      } else if (cWnd instanceof UIMenuButton) {
         return "UIMenuButton";
      } else if (cWnd instanceof UIButton) {
         return "UIButton";
      } else if (cWnd instanceof UIControlObject) {
         return "UIControlObject";
      } else if (cWnd instanceof UIStatic) {
         return "UIStatic";
      } else {
         return cWnd instanceof UIWindow ? "UIWindow" : null;
      }
   }

   static boolean RegisteredPattern(String sType) {
      return sType.equals("Window") || sType.equals("Static") || sType.equals("Button") || sType.equals("MenuButton") || sType.equals("Menu");
   }

   static boolean IsPattern(UIWindow cWnd) {
      return cWnd.m_sId.equals("Window")
         || cWnd.m_sId.equals("Static")
         || cWnd.m_sId.equals("ControlObject")
         || cWnd.m_sId.equals("Button")
         || cWnd.m_sId.equals("Edit")
         || cWnd.m_sId.equals("MenuButton")
         || cWnd.m_sId.equals("Menu");
   }
}
