public class UIMenuButton extends UIButton {
   String m_sRole = null;

   void SetFocus(boolean bActive) {
      super.SetFocus(bActive);
   }

   UIMenu GetMenu() {
      return super.m_cSupervisor instanceof UIMenu ? (UIMenu)super.m_cSupervisor : null;
   }

   boolean Load(ParseKeyword key) {
      return super.Load(key);
   }

   void Copy(UIWindow cWndDest, UIWindow cWndSrc) {
      UIMenuButton cDest = (UIMenuButton)cWndDest;
      UIMenuButton cSrc = (UIMenuButton)cWndSrc;
      super.Copy(cDest, cSrc);
   }

   void OnCreate() {
      super.OnCreate();
      super.m_bCanFocus = true;
      super.m_bParentPositionig = true;
      this.m_sRole = "Standard";
   }
}
