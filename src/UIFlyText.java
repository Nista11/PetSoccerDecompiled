public class UIFlyText extends UIStatic {
   static final int _TOP_TO_BOTTOM = 0;
   static final int _BOTTOM_TO_TOP = 1;
   static final int _LEFT_TO_RIGHT = 2;
   static final int _RIGHT_TO_LEFT = 3;
   static final int _VERTICAL_SWING = 4;
   static final int _HORIZONTAL_SWING = 5;
   static final int _SWING_LEFT = 0;
   static final int _SWING_RIGHT = 1;
   static final int _SWING_TOP = 0;
   static final int _SWING_BOTTOM = 1;
   int m_nFlyTextMode = 3;
   boolean m_bFlyWrap = true;
   float m_fFlyWrapTime = 1.0F;
   float m_fFlyTextTime = 3.0F;
   boolean m_bFlying = false;
   int m_nSwingMode = -1;

   public void OnEffectPosEnd() {
      if (this.m_nFlyTextMode != 4 && this.m_nFlyTextMode != 5) {
         this.Hide();
      }

      if (this.m_bFlyWrap && this.m_bFlying) {
         this.CallMethodIn("NextFly", this.m_fFlyWrapTime);
      }
   }

   public void NextFly() {
      if (this.m_nFlyTextMode == 4) {
         this.m_nSwingMode = this.m_nSwingMode == 0 ? 1 : 0;
      }

      if (this.m_nFlyTextMode == 5) {
         this.m_nSwingMode = this.m_nSwingMode == 0 ? 1 : 0;
      }

      this.Fly();
   }

   void Fly() {
      GameObject.LogLine(" FlyText in Fly() " + super.m_sText);
      this.m_bFlying = true;
      Vector vStartPos = null;
      Vector vEndPos = null;
      Vector vParentPos = super.m_wndParent.GetLogicPos();
      Vector vParentSize = super.m_wndParent.GetLogicSize();
      Vector vMySize = this.GetLogicSize();
      if (this.m_nFlyTextMode == 4 && this.m_nSwingMode == -1) {
         this.m_nSwingMode = 0;
      }

      if (this.m_nFlyTextMode == 5 && this.m_nSwingMode == -1) {
         this.m_nSwingMode = 0;
      }

      switch (this.m_nFlyTextMode) {
         case 0:
            vStartPos = new Vector(0.5F - vMySize.fX / 2.0F, 0.0F, 0.0F);
            vEndPos = new Vector(0.5F - vMySize.fX / 2.0F, 1.0F - vMySize.fY, 1.0F);
            break;
         case 1:
            vStartPos = new Vector(0.5F - vMySize.fX / 2.0F, 1.0F - vMySize.fY, 0.0F);
            vEndPos = new Vector(0.5F - vMySize.fX / 2.0F, 0.0F, 0.0F);
            break;
         case 2:
            vStartPos = new Vector(0.0F, 0.5F - vMySize.fY / 2.0F, 0.0F);
            vEndPos = new Vector(1.0F - vMySize.fX, 0.5F - vMySize.fY / 2.0F, 0.0F);
            break;
         case 3:
            vStartPos = new Vector(1.0F - vMySize.fX, 0.5F - vMySize.fY / 2.0F, 0.0F);
            vEndPos = new Vector(0.0F, 0.5F - vMySize.fY / 2.0F, 1.0F);
            break;
         case 4:
            if (this.m_nSwingMode == 0) {
               vStartPos = new Vector(0.5F - vMySize.fX / 2.0F, 1.0F - vMySize.fY, 0.0F);
               vEndPos = new Vector(0.5F - vMySize.fX / 2.0F, 0.0F, 0.0F);
            } else {
               vStartPos = new Vector(0.5F - vMySize.fX / 2.0F, 0.0F, 0.0F);
               vEndPos = new Vector(0.5F - vMySize.fX / 2.0F, 1.0F - vMySize.fY, 1.0F);
            }
            break;
         case 5:
            if (this.m_nSwingMode == 0) {
               vStartPos = new Vector(0.0F, 0.5F - vMySize.fY / 2.0F, 0.0F);
               vEndPos = new Vector(1.0F - vMySize.fX, 0.5F - vMySize.fY / 2.0F, 0.0F);
            } else {
               vStartPos = new Vector(1.0F - vMySize.fX, 0.5F - vMySize.fY / 2.0F, 0.0F);
               vEndPos = new Vector(0.0F, 0.5F - vMySize.fY / 2.0F, 1.0F);
            }
      }

      this.SetLogicPos(vStartPos);
      this.OnSizeAndPos();
      this.Show();
      this.SetEffectDestPos(vEndPos, this.m_fFlyTextTime);
   }

   void OnCreate() {
      super.OnCreate();
      super.m_bParentPositionig = true;
      super.m_bParentSizingX = true;
      super.m_bParentSizingY = true;
      super.m_sFontId = "MSSansSerif10";
      this.ActivateOnModule();
   }

   void StopFly() {
      this.m_bFlying = false;
      this.Hide();
      this.DisableCallMethod("NextFly");
   }
}
