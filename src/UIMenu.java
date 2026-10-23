public class UIMenu extends UIControlObject {
   UIMenuButton m_cInitBtn = null;

   boolean CanFocus(UIWindow wnd) {
      if (!super.m_bActive) {
         return false;
      } else {
         return !(wnd instanceof UIMenuButton) || !((UIMenuButton)wnd).m_sRole.equals("Standard") ? false : !((UIButton)wnd).m_bDisabled;
      }
   }

   boolean Load(ParseKeyword wndKey) {
      for (ParseKeyword paramKey = wndKey.GetChild(); paramKey != null; paramKey = paramKey.GetNext()) {
         if (paramKey.Equals("MenuButton")) {
            this.LoadOption(paramKey);
         }
      }

      super.Load(wndKey);
      return true;
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      if (super.m_bActive) {
         super.OnUICommand(cSender, nCommand);
         if (nCommand == 0 && super.m_cCurrMember != null) {
            this.Command(super.m_cCurrMember, 5);
         }

         if (nCommand == 1 && super.m_cCurrMember != null) {
            this.Command(super.m_cCurrMember, 6);
         }

         if (nCommand == 2) {
            this.Command(cSender, 5);
         }
      }
   }

   void OnCreate() {
      super.OnCreate();
   }

   UIMenuButton LoadOption(ParseKeyword key) {
      String sClassName = key.GetSParam(0);
      UIMenuButton btn = (UIMenuButton)this.CreateUIObject(sClassName);
      btn.m_sClassName = sClassName;
      btn.m_sId = key.GetSParam(1);
      btn.m_sText = key.GetSParam(2);
      btn.m_sRole = key.GetSParam(3);
      btn.m_sDefType = key.GetSParam(4);
      btn.m_cSupervisor = this;
      if (btn.m_sId.equals("Standard")) {
         if (btn.m_sDefType.equals("Regular")) {
            UIButton cPattBtn = (UIButton)super.m_cSupervisor.GetPattern("Button");
            if (cPattBtn != null) {
               cPattBtn.Copy(btn, cPattBtn);
               btn.Load(key);
               this.AddPattern(btn);
            }
         }

         if (btn.m_sDefType.equals("Specific") && btn.Load(key)) {
            this.AddPattern(btn);
         }
      } else if (btn.m_sId.equals("Info")) {
         if (btn.m_sDefType.equals("Regular")) {
            UIButton cPattBtn = (UIButton)super.m_cSupervisor.GetPattern("Button");
            if (cPattBtn != null) {
               cPattBtn.Copy(btn, cPattBtn);
               btn.Load(key);
               this.AddPattern(btn);
            }
         }

         if (btn.m_sDefType.equals("Specific")) {
            btn.Load(key);
            this.AddPattern(btn);
         }
      } else {
         if (btn.m_sDefType.equals("Regular")) {
            if (btn.m_sRole.equals("Standard")) {
               UIButton cPattBtn = (UIMenuButton)this.GetPattern("Standard");
               if (cPattBtn == null) {
                  cPattBtn = (UIButton)super.m_cSupervisor.GetPattern("Button");
               }

               if (cPattBtn != null) {
                  cPattBtn.Copy(btn, cPattBtn);
                  btn.Load(key);
                  this.AddChild(btn);
               }
            }

            if (btn.m_sRole.equals("Info")) {
               UIButton cPattBtn = (UIButton)this.GetPattern("Info");
               if (cPattBtn == null) {
                  cPattBtn = (UIButton)this.GetPattern("Standard");
                  if (cPattBtn == null) {
                     cPattBtn = (UIButton)super.m_cSupervisor.GetPattern("Button");
                  }
               }

               if (cPattBtn != null) {
                  cPattBtn.Copy(btn, cPattBtn);
                  btn.Load(key);
                  btn.m_bDisabled = true;
                  this.AddChild(btn);
               }
            }

            if (btn.m_sRole.equals("Init")) {
               UIButton cPattBtn = (UIButton)this.GetPattern("Standard");
               if (cPattBtn == null) {
                  cPattBtn = (UIButton)super.m_cSupervisor.GetPattern("Button");
               }

               if (cPattBtn != null) {
                  cPattBtn.Copy(btn, cPattBtn);
                  btn.Load(key);
                  this.m_cInitBtn = btn;
                  this.AddChild(btn);
               }
            }
         }

         if (btn.m_sDefType.equals("Specific") && btn.Load(key)) {
            if (btn.m_sRole.equals("Init")) {
               this.m_cInitBtn = btn;
            } else if (btn.m_sRole.equals("Info")) {
               btn.m_bDisabled = true;
            }

            this.AddChild(btn);
         }
      }

      return btn;
   }
}
