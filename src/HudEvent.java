public class HudEvent extends UIStatic {
   static final int _EVENT_GOAL = 0;
   static final int _EVENT_OUT = 1;
   static final int _EVENT_CORNER = 2;
   UITexture[] tTextures = new UITexture[3];
   float m_fFlashTime = -1.0F;
   float m_fFlashShow = 0.5F;
   float m_fFlashHide = 0.25F;
   float m_fFlashStartTime = -1.0F;

   void ShowEvent(int nEvent) {
      switch (nEvent) {
         case 0:
            this.m_fFlashTime = 2.0F;
            break;
         case 1:
            this.m_fFlashTime = 1.0F;
            break;
         case 2:
            this.m_fFlashTime = 1.0F;
      }

      this.SetTexture(this.tTextures[nEvent]);
      this.CallMethodIn("Flash", 0.0F);
   }

   void InitTextures() {
      String sTexName = "data/menu/P_Menu2.png";
      UITexture cGoal = new UITexture(this);
      cGoal.m_sFileName = sTexName;
      cGoal.SetRect(256.0F, 512.0F, 0.0F, 1.0F, 255.0F, 187.0F);
      this.tTextures[0] = cGoal;
      cGoal.m_nId = this.AddTexture(cGoal.m_sFileName);
      UITexture cOut = new UITexture(this);
      cOut.m_sFileName = sTexName;
      cOut.SetRect(256.0F, 512.0F, 0.0F, 190.0F, 255.0F, 376.0F);
      this.tTextures[1] = cOut;
      cOut.m_nId = this.AddTexture(cGoal.m_sFileName);
      UITexture cCorner = new UITexture(this);
      cCorner.m_sFileName = sTexName;
      cCorner.SetRect(256.0F, 512.0F, 0.0F, 324.0F, 255.0F, 510.0F);
      this.tTextures[2] = cCorner;
      cCorner.m_nId = this.AddTexture(cGoal.m_sFileName);
   }

   void Flash() {
      if (this.m_fFlashStartTime == -1.0F) {
         this.m_fFlashStartTime = this.GetTime();
      }

      if (this.GetTime() > this.m_fFlashStartTime + this.m_fFlashTime) {
         this.Hide();
         this.m_fFlashStartTime = -1.0F;
      } else {
         this.Show();
         this.DisableCallMethod("Hide");
         this.CallMethodIn("Hide", this.m_fFlashShow);
         this.DisableCallMethod("Flash");
         this.CallMethodIn("Flash", this.m_fFlashShow + this.m_fFlashHide);
      }
   }

   void EndFlash() {
      this.DisableCallMethod("Hide");
      this.DisableCallMethod("Show");
      this.Hide();
      this.SetText("");
   }

   void Init() {
      this.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_BOTTOM);
      this.Hide();
      this.InitTextures();
   }

   public void delete() {
      for (int i = 0; i < 3; i++) {
         if (this.tTextures[i] != null) {
            this.ReleaseTexture(this.tTextures[i].m_nId);
            this.tTextures[i].m_nId = 0;
            this.tTextures[i] = null;
         }
      }

      super.delete();
   }
}
