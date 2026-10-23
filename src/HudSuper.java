public class HudSuper extends UIWindow {
   static final int _LETTERS_COUNT = 5;
   int m_nLettersLit = 0;
   UIButton[] tLetters = new UIButton[5];
   UIButton cIcon = null;
   float m_fFlashShow = 0.15F;
   float m_fFlashHide = 0.1F;

   void ShowSuperIcon(int nType) {
      UITexture cTex = null;
      switch (nType) {
         case 0:
            cTex = this.cIcon.m_cNormalTexture;
            break;
         case 1:
            cTex = this.cIcon.m_cDisabledTex;
            break;
         case 2:
            cTex = this.cIcon.m_cCheckedTex;
            break;
         case 3:
            cTex = this.cIcon.m_cFocusTexture;
      }

      this.cIcon.SetTexture(cTex);
      this.cIcon.Show();
   }

   void ShowSuperIcon() {
      this.cIcon.Show();
   }

   void FlashSuper() {
      this.ShowSuperIcon();
      this.DisableCallMethod("HideSuperIcon");
      this.CallMethodIn("HideSuperIcon", this.m_fFlashShow);
      this.DisableCallMethod("FlashSuper");
      this.CallMethodIn("FlashSuper", this.m_fFlashShow + this.m_fFlashHide);
   }

   void HideSuperIcon() {
      this.cIcon.Hide();
   }

   void EndFlashSuper() {
      this.DisableCallMethod("HideSuperIcon");
      this.DisableCallMethod("FlashSuper");
      this.HideSuperIcon();
   }

   void LightLetters(int nNumber, int nSuperType, boolean bGreen) {
      this.m_nLettersLit = nNumber;
      if (nNumber <= 5) {
         for (int i = 0; i < 5; i++) {
            if (i < nNumber) {
               if (bGreen) {
                  this.tLetters[i].SetTexture(this.tLetters[i].m_cCheckedTex);
               } else {
                  this.tLetters[i].SetTexture(this.tLetters[i].m_cFocusTexture);
               }
            } else {
               this.tLetters[i].SetTexture(this.tLetters[i].m_cNormalTexture);
            }
         }

         if (nNumber == 5) {
            this.ShowSuperIcon(nSuperType);
         }
      }
   }

   void Init() {
      this.tLetters[0] = (UIButton)this.GetElem("ID_SUPER_S");
      this.tLetters[1] = (UIButton)this.GetElem("ID_SUPER_U");
      this.tLetters[2] = (UIButton)this.GetElem("ID_SUPER_P");
      this.tLetters[3] = (UIButton)this.GetElem("ID_SUPER_E");
      this.tLetters[4] = (UIButton)this.GetElem("ID_SUPER_R");

      for (int i = 0; i < 5; i++) {
         if (this.tLetters[i] == null) {
            GameObject.CrashLog("[Error] brak litery w SUPER\n");
         }
      }

      this.cIcon = (UIButton)this.GetElem("ID_SUPER_ICON");
      if (this.cIcon == null) {
         GameObject.CrashLog("[Error] brak ID_SUPER_ICON\n");
      }

      this.cIcon.Hide();
   }

   public void delete() {
      for (int i = 0; i < this.tLetters.length; i++) {
         this.tLetters[i] = null;
      }

      this.cIcon = null;
      super.delete();
   }
}
