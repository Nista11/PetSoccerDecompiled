public class UIProgressSkills extends UIControlObject {
   int m_nValue = 0;
   java.util.Vector m_vDots = new java.util.Vector();
   UIControlObject m_cDot0 = null;
   UIControlObject m_cPattern = null;
   int m_nRange = 0;
   float m_fSeparator = 0.0F;

   void OnKeyPressed(int nkey, char c) {
      switch (nkey) {
         case 2:
            this.SetValue(0);
            break;
         case 3:
            this.SetValue(1);
            break;
         case 4:
            this.SetValue(2);
            break;
         case 5:
            this.SetValue(3);
            break;
         case 6:
            this.SetValue(4);
            break;
         case 7:
            this.SetValue(5);
            break;
         case 8:
            this.SetRange(5);
      }
   }

   void SetRange(int nRange) {
      UIControlObject dot = null;
      this.m_cDot0.m_vLogicSize.fX = (1.0F - this.m_fSeparator * (nRange - 1.0F) / this.GetSize().fX) / nRange;
      this.m_nRange = nRange;
      this.m_cDot0.OnSizeAndPos();

      for (int i = this.m_vDots.size() - 1; i > 0; i--) {
         if (SoccerGame.m_bDebug) {
            GameObject.CrashLog("removing " + i + " dot\n");
         }

         dot = (UIControlObject)this.m_vDots.elementAt(i);
         if (dot != null) {
            dot.Remove();
            dot.delete();
            dot = null;
         }

         this.m_vDots.removeElementAt(i);
      }

      for (int i = 1; i < nRange; i++) {
         dot = (UIControlObject)this.CreateObject("UIControlObject");
         dot.Copy(dot, this.m_cPattern);
         dot.m_cSupervisor = this;
         dot.SetVisible(true);
         dot.m_vLogicPos.fX = 1.0F + this.m_fSeparator / this.m_cDot0.GetSize().fX;
         ((UIControlObject)this.m_vDots.elementAt(this.m_vDots.size() - 1)).AddElement(dot);
         this.m_vDots.addElement(dot);
         this.Reload();
         dot.Reload();
         dot.Show();
      }
   }

   void SetValue(int nValue) {
      UIControlObject dot = null;

      for (int i = 0; i < this.m_nRange; i++) {
         dot = (UIControlObject)this.m_vDots.elementAt(i);
         if (i < nValue) {
            dot.SetTexture(dot.m_cFocusTexture);
         } else {
            dot.SetTexture(dot.m_cNormalTexture);
         }
      }
   }

   public void OnInit() {
      super.OnInit();
      this.m_cDot0 = (UIControlObject)this.GetElem("ID_DOT_0");
      this.m_cPattern = (UIControlObject)this.CreateObject("UIControlObject");
      this.m_cPattern.Copy(this.m_cPattern, this.m_cDot0);
      this.m_cPattern.m_bParentSizingX = true;
      this.m_cPattern.m_bParentSizingY = true;
      this.m_cPattern.m_vLogicSize.fY = 1.0F;
      this.m_cPattern.m_vLogicSize.fX = 1.0F;
      this.m_cPattern.m_bParentPositionig = true;
      this.m_cPattern.m_bParentCenteringY = true;
      this.m_cPattern.m_vLogicPos = new Vector(1.0F, 0.0F, 0.0F);
      this.m_cPattern.SetVisible(false);
      this.m_vDots.addElement(this.m_cDot0);
      this.OnSizeAndPos();
      this.SetRange(5);
   }
}
