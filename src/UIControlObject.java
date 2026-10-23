public class UIControlObject extends UIStatic {
   boolean m_bProcessCommand = true;
   boolean m_bProcessNotify = true;
   boolean m_bCanFocus = false;
   boolean m_bFocus = false;
   UITexture m_cFocusTexture = null;
   float m_fFocusTextureAlpha = 1.0F;
   float m_fFocusTextAlpha = 1.0F;
   Vector m_vHighLigthTxtColor = null;
   java.util.Vector m_vPatterns = null;
   String m_sFocusSound = null;
   boolean m_bPlayFocusSound = false;
   java.util.Vector m_vMembers = null;
   int m_nFocusSelectorUp = 200;
   int m_nFocusSelectorDown = 208;
   UIControlObject m_cCurrMember = null;
   boolean m_bWrap = true;
   boolean m_bSearchingOldFocus = false;

   void SetFocusTextureAlpha(float fTextureAlpha) {
      this.m_fFocusTextureAlpha = fTextureAlpha;
   }

   void SetFocusTextAlpha(float fTextAlpha) {
      this.m_fFocusTextAlpha = fTextAlpha;
   }

   void SetActive(boolean bActive) {
      super.SetActive(bActive);
   }

   void AddPattern(UIWindow cWnd) {
      cWnd.m_bActive = false;
      this.m_vPatterns.addElement(cWnd);
      this.GetModule().AddSprite(cWnd);
      cWnd.ActivateOnModule();
      cWnd.OnInit();
   }

   UIWindow GetPattern(String sType) {
      UIWindow cWnd = null;

      for (int i = 0; i < this.m_vPatterns.size(); i++) {
         cWnd = (UIWindow)this.m_vPatterns.elementAt(i);
         if (cWnd.m_sId.equals(sType)) {
            return cWnd;
         }
      }

      return null;
   }

   boolean Load(ParseKeyword key) {
      for (ParseKeyword paramKey = key.GetChild(); paramKey != null; paramKey = paramKey.GetNext()) {
         if (paramKey.Equals("Command")) {
            if (paramKey.GetIParam(0) == 1) {
               this.m_bProcessCommand = true;
            } else {
               this.m_bProcessCommand = false;
            }
         }

         if (paramKey.Equals("Notify")) {
            if (paramKey.GetIParam(0) == 1) {
               this.m_bProcessNotify = true;
            } else {
               this.m_bProcessNotify = false;
            }
         }

         if (paramKey.Equals("CanFocus")) {
            if (paramKey.GetIParam(0) == 1) {
               this.m_bCanFocus = true;
               this.ProcessKb(true);
            } else {
               this.m_bCanFocus = false;
            }
         }

         if (paramKey.Equals("TextureHightlight")) {
            this.m_cFocusTexture = new UITexture(this);
            this.m_cFocusTexture.m_sFileName = paramKey.GetSParam(0);
            this.m_cFocusTexture.m_rRect = null;
            this.LoadTexture(this.m_cFocusTexture);
         }

         if (paramKey.Equals("TextureFocusAlpha")) {
            this.SetFocusTextureAlpha(paramKey.GetFParam(0));
         }

         if (paramKey.Equals("TextFocusAlpha")) {
            this.SetFocusTextAlpha(paramKey.GetFParam(0));
         }

         if (paramKey.Equals("TextureHightlightRect")) {
            this.m_cFocusTexture = new UITexture(this);
            this.m_cFocusTexture.m_sFileName = paramKey.GetSParam(0);
            this.m_cFocusTexture
               .SetRect(
                  paramKey.GetFParam(1), paramKey.GetFParam(2), paramKey.GetFParam(3), paramKey.GetFParam(4), paramKey.GetFParam(5), paramKey.GetFParam(6)
               );
            this.LoadTexture(this.m_cFocusTexture);
         }

         if (paramKey.Equals("TextHighLightColor")) {
            float r = paramKey.GetFParam(0);
            float g = paramKey.GetFParam(1);
            float b = paramKey.GetFParam(2);
            this.m_vHighLigthTxtColor = new Vector(r, g, b);
         }

         if (paramKey.Equals("SelKeyUp")) {
            this.m_nFocusSelectorUp = paramKey.GetIParam(0);
         }

         if (paramKey.Equals("SelKeyDown")) {
            this.m_nFocusSelectorDown = paramKey.GetIParam(0);
         }

         if (paramKey.Equals("FocusSound")) {
            this.m_sFocusSound = paramKey.GetSParam(0);
         }
      }

      super.Load(key);
      return true;
   }

   void OnKeyReleased(int nKey, char nAsci) {
      if (super.m_bActive) {
         if (super.m_bEditState) {
            super.OnKeyReleased(nKey, nAsci);
         } else if (this.m_bFocus) {
            UIControlObject cCtlToFocus = null;
            if (this.m_nFocusSelectorUp != -1 && nKey == this.m_nFocusSelectorUp) {
               int nOldFocus = this.FindFocus();
               cCtlToFocus = this.GetPrev(nOldFocus);
               if (cCtlToFocus != null) {
                  cCtlToFocus.m_bPlayFocusSound = true;
                  cCtlToFocus.SetFocus(true);
               }
            }

            if (this.m_nFocusSelectorDown != -1 && nKey == this.m_nFocusSelectorDown) {
               int var5 = this.FindFocus();
               cCtlToFocus = this.GetNext(var5);
               if (cCtlToFocus != null) {
                  cCtlToFocus.m_bPlayFocusSound = true;
                  cCtlToFocus.SetFocus(true);
               }
            }
         }
      }
   }

   UIWindow GetMemberByName(String sId) {
      int nSize = this.m_vMembers.size();

      for (int i = 0; i < nSize; i++) {
         UIWindow wnd = (UIWindow)this.m_vMembers.elementAt(i);
         if (wnd.m_sId.equals(sId)) {
            return wnd;
         }
      }

      return null;
   }

   void Notify(UIWindow cSender, int nEvent) {
      if (super.m_bActive) {
         if (this.m_bProcessNotify) {
            super.m_cSupervisor.CallOnUINotify(cSender, nEvent);
         }
      }
   }

   void OnUINotify(UIWindow cSender, int nEvent) {
      if (super.m_bActive) {
         if (cSender != this) {
            if (nEvent == 0) {
               if (this.m_cCurrMember != cSender) {
                  if (this.m_cCurrMember != null) {
                     this.m_cCurrMember.SetFocus(false);
                  }

                  this.m_cCurrMember = (UIControlObject)cSender;
                  if (!this.m_bFocus) {
                     this.SetFocus(true);
                  }
               } else if (!this.m_bFocus) {
                  this.SetFocus(true);
               }
            }
         }
      }
   }

   void Remove() {
      while (this.m_vPatterns.size() > 0) {
         UIWindow wnd = (UIWindow)this.m_vPatterns.elementAt(0);
         wnd.Remove();
         this.RemovePattern(wnd);
         wnd.GetModule().RemoveSprite(wnd);
         wnd.delete();
         Object var2 = null;
      }

      this.m_vMembers.removeAllElements();
      super.Remove();
   }

   void Copy(UIWindow cWndDest, UIWindow cWndSrc) {
      UIControlObject cDest = (UIControlObject)cWndDest;
      UIControlObject cSrc = (UIControlObject)cWndSrc;
      super.Copy(cDest, cSrc);
      this.m_bProcessCommand = cSrc.m_bProcessCommand;
      cDest.m_bProcessNotify = cSrc.m_bProcessNotify;
      cDest.m_bCanFocus = cSrc.m_bCanFocus;
      cDest.m_bFocus = cSrc.m_bFocus;
      cDest.m_nFocusSelectorUp = cSrc.m_nFocusSelectorUp;
      cDest.m_nFocusSelectorDown = cSrc.m_nFocusSelectorDown;
      cDest.m_bWrap = cSrc.m_bWrap;
      if (cSrc.m_cFocusTexture != null) {
         cDest.m_cFocusTexture = new UITexture(this);
         cDest.m_cFocusTexture.CopyTexture(cSrc.m_cFocusTexture);
      } else {
         cDest.m_cFocusTexture = null;
      }

      cDest.SetFocusTextureAlpha(cSrc.m_fFocusTextureAlpha);
      cDest.SetFocusTextAlpha(cSrc.m_fFocusTextAlpha);
      cDest.m_sFocusSound = cSrc.m_sFocusSound;
      if (cSrc.m_vHighLigthTxtColor != null) {
         cDest.m_vHighLigthTxtColor = new Vector(cSrc.m_vHighLigthTxtColor);
      } else {
         cDest.m_vHighLigthTxtColor = null;
      }

      int cnt = cSrc.m_vPatterns.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow cSrcChild = (UIWindow)cSrc.m_vPatterns.elementAt(i);
         UIWindow cWndNew = (UIWindow)this.CreateObject(cSrcChild.m_sClassName);
         cWndNew.m_sClassName = cSrcChild.m_sClassName;
         cWndNew.m_sId = cSrcChild.m_sId;
         cSrcChild.Copy(cWndNew, cSrcChild);
         cDest.AddPattern(cWndNew);
      }
   }

   public void OnInit() {
      super.OnInit();
   }

   void AddElement(UIWindow cWnd) {
      this.AddChild(cWnd);
      cWnd.m_cSupervisor = this;
      if (super.m_bEditStateOnInit) {
         cWnd.m_bEditStateOnInit = true;
      }

      if (super.m_currCursor != null) {
         cWnd.m_currCursor = super.m_currCursor;
         cWnd.m_sCursorTex = super.m_sCursorTex;
      }

      cWnd.AddToInterface(this.m_vMembers);
      cWnd.OnInit();
   }

   void DismissDataUpdate() {
      super.DismissDataUpdate();
      int cnt = this.m_vPatterns.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vPatterns.elementAt(i);
         wnd.DismissDataUpdate();
      }
   }

   UIWindow GetMember(int nInd) {
      return nInd < this.m_vMembers.size() && nInd >= 0 ? (UIWindow)this.m_vMembers.elementAt(nInd) : null;
   }

   public void OnFocusControl() {
      if (this.m_bFocus) {
         if (super.m_cSupervisor != null && super.m_cSupervisor != this) {
            this.Notify(this, 0);
         }

         if (this.m_cCurrMember == null) {
            UIControlObject ctl = this.GetNext(-1);
            if (ctl != null) {
               ctl.SetFocus(true);
            }
         } else if (!this.m_cCurrMember.m_bFocus) {
            this.m_cCurrMember.SetFocus(true);
         }
      }

      if (!this.m_bFocus && this.m_cCurrMember != null) {
         this.m_cCurrMember.SetFocus(false);
      }
   }

   UIControlObject GetPrev(int nInd) {
      if (this.m_vMembers.size() == 0) {
         return null;
      }

      int nStart;
      if (nInd == -1) {
         nStart = 0;
      } else {
         nStart = nInd;
      }

      for (int nPoint = nStart - 1; nPoint >= 0 || this.m_bWrap; nPoint--) {
         if (nPoint < 0) {
            nPoint = this.m_vMembers.size() - 1;
         }

         if (nPoint == nStart) {
            break;
         }

         UIWindow wnd = (UIWindow)this.m_vMembers.elementAt(nPoint);
         if (this.CanFocus(wnd)) {
            return (UIControlObject)wnd;
         }
      }

      return null;
   }

   boolean SearchAndRemove(UIWindow cWndToDel) {
      boolean bDeleted = super.SearchAndRemove(cWndToDel);
      if (bDeleted) {
         return true;
      }

      while (this.m_vPatterns.size() > 0) {
         UIWindow wnd = (UIWindow)this.m_vPatterns.elementAt(0);
         if (cWndToDel == wnd) {
            wnd.Remove();
            this.RemovePattern(wnd);
            wnd.GetModule().RemoveSprite(wnd);
            wnd.delete();
            UIWindow var6 = null;
            UIWindow var4 = null;
            return true;
         }

         bDeleted = wnd.SearchAndRemove(cWndToDel);
         if (bDeleted) {
            return true;
         }
      }

      return false;
   }

   void SetFocus(boolean bActive) {
      if (super.m_bActive) {
         boolean bOldFocus = this.m_bFocus;
         if (bActive && !bOldFocus) {
            this.m_bFocus = true;
            this.UpdateFocus();
         }

         if (!bActive && bOldFocus) {
            this.m_bFocus = false;
            this.UpdateFocus();
         }
      }
   }

   boolean CanFocus(UIWindow wnd) {
      if (!super.m_bActive) {
         return false;
      } else if (!(wnd instanceof UIControlObject) || !((UIControlObject)wnd).m_bCanFocus) {
         return false;
      } else {
         return wnd instanceof UIButton ? !((UIButton)wnd).m_bDisabled : true;
      }
   }

   public void Reload() {
      super.Reload();
      this.UpdateFocus();
   }

   public void OnFocusSound() {
      if (this.m_bFocus && this.m_sFocusSound != null && this.m_bPlayFocusSound) {
         this.PlaySound(this.m_sFocusSound);
      }
   }

   void Command(UIWindow cSender, int nCommand) {
      if (super.m_bActive) {
         if (this.m_bProcessCommand && super.m_cSupervisor != null && super.m_cSupervisor != this) {
            super.m_cSupervisor.CallOnUICommand(cSender, nCommand);
         }
      }
   }

   void OnUICommand(UIWindow cSender, int nCommand) {
      if (super.m_bActive) {
         this.Command(cSender, nCommand);
      }
   }

   void ReleaseTexture(UITexture cTex) {
      if (cTex == this.m_cFocusTexture) {
         this.m_cFocusTexture = null;
      }

      super.ReleaseTexture(cTex);
   }

   void RemovePattern(UIWindow cWnd) {
      this.m_vPatterns.removeElement(cWnd);
   }

   void UpdateFocus() {
      this.OnFocusDisplay();
      this.OnFocusSound();
      this.OnFocusControl();
   }

   void AddToInterface(java.util.Vector vElems) {
      vElems.addElement(this);
      int cnt = super.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)super.m_vChildWindows.elementAt(i);
         wnd.m_cSupervisor = this;
         if (super.m_bEditStateOnInit) {
            wnd.m_bEditStateOnInit = true;
         }

         if (super.m_currCursor != null) {
            wnd.m_currCursor = super.m_currCursor;
            wnd.m_sCursorTex = super.m_sCursorTex;
         }

         wnd.AddToInterface(this.m_vMembers);
      }

      this.ActivateOnModule();
      cnt = this.m_vPatterns.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow var5 = (UIWindow)this.m_vPatterns.elementAt(i);
         this.SetPatternParam(var5);
      }
   }

   public void OnFocusDisplay() {
      if (this.m_bFocus) {
         if (this.m_cFocusTexture != null) {
            this.SetTexture(this.m_cFocusTexture);
         }

         this.SetTextAlpha(this.m_fFocusTextAlpha);
         if (this.m_vHighLigthTxtColor != null) {
            this.SetTextColor(this.m_vHighLigthTxtColor.fX, this.m_vHighLigthTxtColor.fY, this.m_vHighLigthTxtColor.fZ, super.m_fCurTextAlpha);
         }

         this.SetAlpha(this.m_fFocusTextureAlpha);
      }

      if (!this.m_bFocus) {
         this.SetTextAlpha(super.m_fTextAlpha);
         this.SetTextColor(super.m_vTextColor.fX, super.m_vTextColor.fY, super.m_vTextColor.fZ, super.m_fCurTextAlpha);
         this.OnTextureChange();
         this.SetAlpha(super.m_fTextureAlpha);
      }
   }

   int FindFocus() {
      if (this.m_cCurrMember == null) {
         return -1;
      }

      int nSize = this.m_vMembers.size();

      for (int j = 0; j < nSize; j++) {
         UIWindow wnd = (UIWindow)this.m_vMembers.elementAt(j);
         if (wnd == this.m_cCurrMember) {
            return j;
         }
      }

      return -1;
   }

   public void ReleaseTextures() {
      super.ReleaseTextures();
      this.ReleaseTexture(this.m_cFocusTexture);
   }

   void OnCreate() {
      this.m_vMembers = new java.util.Vector();
      this.m_vPatterns = new java.util.Vector();
      super.OnCreate();
   }

   boolean AreDataUpdated() {
      if (super.AreDataUpdated()) {
         return true;
      }

      int cnt = this.m_vPatterns.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vPatterns.elementAt(i);
         if (wnd.AreDataUpdated()) {
            return true;
         }
      }

      return false;
   }

   void SetPatternParam(UIWindow cPattWnd) {
      if (super.m_currCursor != null) {
         cPattWnd.m_currCursor = super.m_currCursor;
         cPattWnd.m_sCursorTex = super.m_sCursorTex;
      }

      this.FixMemberEditParams(cPattWnd);
      cPattWnd.SetMembersEditState();
   }

   UIControlObject GetNext(int nInd) {
      if (this.m_vMembers.size() == 0) {
         return null;
      }

      boolean bFirstRound = false;
      int nStart;
      int nPoint;
      if (nInd == -1) {
         nStart = 0;
         nPoint = 0;
         bFirstRound = true;
      } else {
         nStart = nInd;
         nPoint = nStart + 1;
      }

      while (nPoint < this.m_vMembers.size() || this.m_bWrap) {
         if (nPoint >= this.m_vMembers.size()) {
            nPoint = 0;
         }

         if (nPoint == nStart && !bFirstRound) {
            break;
         }

         if (bFirstRound) {
            bFirstRound = false;
         }

         UIWindow wnd = (UIWindow)this.m_vMembers.elementAt(nPoint);
         if (this.CanFocus(wnd)) {
            return (UIControlObject)wnd;
         }

         GameObject.LogLine(this + " GetNext nPoint:" + ++nPoint + " nStart: " + nStart);
      }

      return null;
   }

   public void OnFrame() {
      if (super.m_bInited) {
         super.OnFrame();
      }
   }
}
