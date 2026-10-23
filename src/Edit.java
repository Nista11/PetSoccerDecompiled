class Edit extends Button {
   static final int EDIT_OK = 1;
   static final int EDIT_CANCEL = 2;
   boolean bLCtrl = false;
   boolean bRCtrl = false;
   boolean bLAlt = false;
   boolean bRAlt = false;
   boolean bLShift = false;
   boolean bRShift = false;
   String sOldText = "";
   String sPassText = "";
   int nCharsLimit = -1;
   boolean m_bSetUpper = false;
   boolean m_bIsPassword = false;

   void SetText(String sNewText) {
      this.sOldText = new String(sNewText);
      super.SetText(sNewText);
      this.UpdateText();
   }

   void OnKeyEnter() {
      this.SetCheck(false);
      super.nIDExtra = 1;
      this.CallOnButton(this);
   }

   void SetCheck(boolean bCheck) {
      if (super.nBtnState != 2048) {
         if (bCheck) {
            if (super.nCheckedTex != 0) {
               this.SetTexture(super.nCheckedTex, super.rCheckedTex);
            }

            super.nBtnState = 512;
            this.ProcessKb(true);
            this.UpdateText();
         } else {
            if (super.nUncheckedTex != 0) {
               this.SetTexture(super.nUncheckedTex, super.rUncheckedTex);
            }

            super.nBtnState = 256;
            this.UpdateText();
            this.ProcessKb(false);
         }
      }
   }

   void OnKeyPressed(int nKey, char nAsci) {
      switch (nKey) {
         case 29:
            this.bLCtrl = true;
            break;
         case 42:
            this.bLShift = true;
            break;
         case 54:
            this.bRShift = true;
            break;
         case 56:
            this.bLAlt = true;
            break;
         case 157:
            this.bRCtrl = true;
            break;
         case 184:
            this.bRAlt = true;
      }
   }

   void OnKeyReleased(int nKey, char nAsci) {
      String sChr = "";
      char chr = ' ';
      switch (nKey) {
         case 1:
            this.OnKeyEscape();
            break;
         case 14:
            this.OnKeyBackspace();
            break;
         case 28:
            this.OnKeyEnter();
            break;
         case 29:
            this.bLCtrl = false;
            break;
         case 42:
            this.bLShift = false;
            break;
         case 54:
            this.bRShift = false;
            break;
         case 56:
            this.bLAlt = false;
            break;
         case 157:
            this.bRCtrl = false;
            break;
         case 184:
            this.bRAlt = false;
            break;
         default:
            chr = nAsci;
            sChr = sChr + chr;
            if (!this.bLAlt && !this.bRAlt && !this.bRCtrl && !this.bLCtrl && this.CheckExtent(super.sText + chr)) {
               super.sText = super.sText + sChr;
            }

            if (this.m_bSetUpper) {
               super.sText = super.sText.toUpperCase();
            }
      }

      this.UpdateText();
   }

   void OnKeyBackspace() {
      int nSLen = super.sText.length();
      if (nSLen > 0) {
         super.sText = super.sText.substring(0, nSLen - 1);
      }

      this.SetCheck(true);
   }

   boolean CheckExtent(String sText) {
      if (this.nCharsLimit != -1) {
         return sText.length() <= this.nCharsLimit;
      }

      String sTest = new String(sText) + "   ";
      Vector vText = this.GetTextExtent(sTest);
      return !(vText.fX >= this.GetSize().fX);
   }

   void UpdateText() {
      String sTextToDisplay = null;
      if (this.m_bIsPassword) {
         int nCharsToGenerate = super.sText.length() - this.sPassText.length();

         while (nCharsToGenerate-- > 0) {
            this.sPassText = this.sPassText + '*';
         }

         sTextToDisplay = this.sPassText.substring(0, super.sText.length());
      } else {
         sTextToDisplay = super.sText;
      }

      this.SetTextPosFlags(ESpriteText.VERT_MIDDLE);
      if (this.GetCheck()) {
         this.DisplayText("  " + sTextToDisplay + "|");
      } else {
         this.DisplayText("  " + sTextToDisplay);
      }
   }

   void OnKeyEscape() {
      super.sText = this.sOldText;
      this.UpdateText();
      super.nIDExtra = 2;
      this.SetCheck(false);
      this.CallOnButton(this);
   }
}
