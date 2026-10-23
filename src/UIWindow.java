public class UIWindow extends Sprite {
   static int _FRAME_ELEMS = 0;
   static final int _RIGHT = 0;
   static final int _CENTER = 1;
   static final int _LEFT = 2;
   static final int _BOTTOM_RIGHT = 3;
   static final int _BOTTOM = 4;
   static final int _BOTTOM_LEFT = 5;
   static final int _TOP = 6;
   static final int _TOP_LEFT = 7;
   static final int _TOP_RIGHT = 8;
   Sprite[] m_FrameSprites = null;
   UITexture m_cCurTexture = null;
   Vector m_vFrameCornerSize = null;
   float m_fTextureAlpha = 1.0F;
   boolean m_bLogging = false;
   Object m_cData = null;
   int m_i = 0;
   String m_sId;
   String m_sDefType = "Specific";
   String m_sClassName = null;
   UIWindow m_wndParent = null;
   java.util.Vector m_vChildWindows = new java.util.Vector();
   UIControlObject m_cSupervisor = null;
   boolean m_bProcessingMouse = false;
   boolean m_bProcessingKb = false;
   boolean m_bProcessingJoy = false;
   boolean m_bVisible = true;
   UITexture m_cNormalTexture = null;
   String m_sCursorTex = null;
   UICursor m_currCursor = null;
   boolean m_bCursorVisible = true;
   boolean m_bRenderBlocking = false;
   Vector m_vLogicPos = null;
   Vector m_vLogicSize = null;
   Vector m_vParentPos = null;
   Vector m_vParentSize = null;
   boolean m_bParentPositionig = false;
   boolean m_bParentCenteringX = false;
   boolean m_bParentCenteringY = false;
   boolean m_bParentSizingX = false;
   boolean m_bParentSizingY = false;
   static float m_fDimX;
   static float m_fDimY;
   boolean m_bActive = true;
   boolean m_bInited = false;
   boolean m_bEditStateOnInit = false;
   boolean m_bEditState = false;
   Sprite m_cEditBorder = null;
   int m_nEditTexture = -1;
   String m_sEditTexName = null;
   float m_fEditBorderWidth = 2.0F;
   float m_fEditBorderSens = 3.0F;
   boolean m_bInitBorder = false;
   String m_sCursorOutsideEditTex = null;
   String m_sCursorSizeTex = null;
   String m_sCursorMoveTex = null;
   int m_nEditMode = 0;
   String m_sOldCursorTex = null;
   String m_cOldStateName = null;
   int m_nResizeEdge = -1;
   String m_sEditCursorTex = null;
   boolean m_bWasDataUpdate = false;
   Vector m_vEffectDestPos = null;
   boolean m_bEffectPos = false;
   float m_fEffectPosTime = 0.0F;
   float m_fEffectPosTolerance = 0.1F;
   Vector m_vEffectPosDiff = null;
   float m_fEffectPosSpeed = 0.0F;
   boolean m_bEffectFirstPos = false;
   Vector m_vEffectDestSize = null;
   boolean m_bEffectSize = false;
   float m_fEffectSizeTime = 0.0F;
   float m_fEffectSizeTolerance = 0.08F;
   Vector m_vEffectSizeDiff = null;
   float m_fEffectSizeSpeed = 0.0F;
   boolean m_bEffectFirstSize = false;
   int m_nReferPoint = 7;
   float m_fEffectDestAlpha = 0.0F;
   boolean m_bEffectAlpha = false;
   float m_fEffectAlphaTime = 0.0F;
   float m_fEffectAlphaTolerance = 0.05F;
   float m_fEffectAlphaSpeed = 0.0F;
   boolean m_bEffectFirstAlpha = false;
   float m_fEffectDestAngle = 0.0F;
   boolean m_bEffectAngle = false;
   float m_fEffectAngleTime = 0.0F;
   float m_fEffectAngleTolerance = 5.0F;
   float m_fEffectAngleSpeed = 0.0F;
   boolean m_bEffectFirstAngle = false;
   float m_fLastEffectTime = 0.0F;
   float m_fEffectGrain = 0.03F;
   float m_fRollShowTime = 1.0F;
   int m_nRollShowMode = 3;
   float m_fRollShowChildTime = 0.1F;
   int m_fRollShowChildCount = -1;
   int m_nRollHideMode = -1;
   boolean m_bRollingState = false;
   boolean m_bUnrollingState = false;
   boolean m_bAlphaHidingState = false;
   boolean m_bRolling = true;
   boolean m_bUnrolling = true;
   float m_fEffectAlphaShowTime = -1.0F;
   float m_fEffectAlphaHideTime = -1.0F;
   float m_fEffectHideAlphaAfter = 0.0F;
   Vector m_vRollEndPos = null;
   Vector m_vRollEndSize = null;
   String g_sCursor = null;
   boolean m_bReloadingTexture = false;

   boolean HitTest(Vector hitpoint) {
      Vector p = this.GetPos();
      Vector s = this.GetSize();
      return p != null && s != null ? hitpoint.fX >= p.fX && hitpoint.fX <= p.fX + s.fX && hitpoint.fY >= p.fY && hitpoint.fY <= p.fY + s.fY : false;
   }

   void SetMembersEditState() {
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         this.FixMemberEditParams(wnd);
         wnd.SetMembersEditState();
      }
   }

   UIWindow SetModal() {
      return null;
   }

   void OnKeyReleased(int nKey, char nAsci) {
      if (this.m_bActive) {
         ;
      }
   }

   boolean LoadPatternableElem(ParseKeyword paramKey, UIWindow cWnd, String sClass) {
      if (this.m_bLogging) {
         GameObject.LogLine("Jestem w loadpatternable " + cWnd);
      }

      if (cWnd.m_sDefType.equals("Regular")) {
         UIWindow pattWnd = this.m_cSupervisor.GetPattern(sClass);
         if (pattWnd != null) {
            cWnd.Copy(cWnd, pattWnd);
            cWnd.Load(paramKey);
            return true;
         }
      }

      if (cWnd.m_sDefType.equals("Specific")) {
         if (this.m_bLogging) {
            GameObject.LogLine("bede ladowal  specifica " + cWnd);
         }

         if (cWnd.Load(paramKey)) {
            if (this.m_bLogging) {
               GameObject.LogLine("Zaladowalem specifica " + cWnd);
            }

            return true;
         }

         GameObject.LogLine("Nie moge zaladowac specifca " + cWnd);
      }

      return false;
   }

   void OnButtonHighlight(Button btnSender) {
   }

   boolean IsCursorInUIWindow() {
      if (!this.CanProcessMouse()) {
         return false;
      }

      Vector vPos = this.GetPos();
      Vector vSize = this.GetSize();
      Vector vMousePos = this.GetMousePos();
      return vMousePos.fX >= vPos.fX && vMousePos.fX <= vPos.fX + vSize.fX && vMousePos.fZ >= vPos.fY && vMousePos.fZ <= vPos.fY + vSize.fY;
   }

   public void OnInit() {
      if (this.m_bLogging) {
         GameObject.LogLine("OnInit: " + this.m_sId);
      }

      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         wnd.OnInit();
      }

      if (this.m_bEditStateOnInit) {
         this.SetEditState();
      }

      this.m_bInited = true;
      this.SetVisible(this.m_bVisible);
   }

   void SetVisible(boolean bVisible) {
      this.m_bVisible = bVisible;
      if (bVisible) {
         this.Show();
      } else {
         this.Hide();
      }
   }

   void AddMember(UIWindow wnd) {
      if (this instanceof UIControlObject) {
         wnd.m_cSupervisor = (UIControlObject)this;
      } else {
         wnd.m_cSupervisor = this.m_cSupervisor;
      }

      if (this.m_currCursor != null) {
         wnd.m_currCursor = this.m_currCursor;
         wnd.m_sCursorTex = this.m_sCursorTex;
      }
   }

   boolean CanProcessMouse() {
      return this.m_bActive;
   }

   void SetProcessMouse(boolean bProcess) {
      super.ProcessMouse(bProcess);
      this.m_bProcessingMouse = bProcess;
   }

   public native void CallOnUIButtonDoubleClick(UIButton var1);

   void OnButtonDoubleClick(Button btnSender) {
   }

   String GetPosString() {
      return this.GetPos().toString();
   }

   Vector CalculatePos() {
      Vector vNewPos = new Vector(0.0F, 0.0F, 0.0F);
      m_fDimX = GameObject.GetScreenWidth();
      m_fDimY = GameObject.GetScreenHeight();
      if (!this.m_bParentPositionig) {
         vNewPos.fX = this.m_vLogicPos.fX * m_fDimX;
         vNewPos.fY = this.m_vLogicPos.fY * m_fDimY;
         vNewPos.fZ = 0.0F;
      } else {
         this.UpdateParentPos();
         vNewPos.fX = this.GetRealByParentX();
         vNewPos.fY = this.GetRealByParentY();
         vNewPos.fZ = 0.0F;
      }

      return vNewPos;
   }

   void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
      if (this.m_bActive) {
         ;
      }
   }

   void SetEffectDestAlpha(float fEffectDestAlpha, float fTime) {
      this.m_fEffectDestAlpha = fEffectDestAlpha;
      this.m_bEffectAlpha = true;
      this.m_bEffectFirstAlpha = true;
      this.m_fEffectAlphaTime = fTime;
      float fDiff = fEffectDestAlpha - this.m_fTextureAlpha;
      this.m_fEffectAlphaSpeed = fDiff / fTime;
      this.OnEffectAlphaStart();
   }

   void CheckEffectPos() {
      float fDiff = this.m_vEffectDestPos.Distance(this.GetLogicPos());
      GameObject.LogLine(" chaeck POS: fDiff: " + fDiff + " tolerance " + this.m_fEffectPosTolerance);
      if (fDiff < this.m_fEffectPosTolerance) {
         this.SetLogicPos(this.m_vEffectDestPos);
         this.OnSizeAndPos();
         this.m_bEffectPos = false;
         this.OnEffectPosEnd();
      }
   }

   void OnEffectAlpha(float fTimeDiff) {
      GameObject.LogLine(this + " OnEffectAlpha() " + this.GetModule().GetTime());
      if (this.m_bEffectFirstAlpha) {
         this.m_bEffectFirstAlpha = false;
      } else {
         float fS = fTimeDiff * this.m_fEffectAlphaSpeed;
         GameObject.LogLine(" ALPHA: fS: " + fS);
         float fAlpha = this.m_fTextureAlpha + fS;
         GameObject.LogLine(" ALPHA: new Alpha : " + fAlpha);
         this.SetTextureAlpha(fAlpha);
      }
   }

   public void MoveTopWithChildren() {
      this.MoveTop();
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         wnd.MoveTopWithChildren();
      }
   }

   public void Reload() {
      this.OnTextureChange();
      this.OnSizeAndPos();
      this.OnFrame();
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         wnd.Reload();
      }
   }

   void SetEffectSizeParam(float fTolerance, int nReferPoint) {
      this.m_fEffectSizeTolerance = fTolerance;
      this.m_nReferPoint = nReferPoint;
   }

   void SetEffectUnrolling(boolean bSet) {
      this.m_bUnrolling = bSet;
   }

   void SetEffectShowParam(int nRollShowMode, float fRollShowTime, float fRollShowChildTime, float fEffectAlphaShowTime) {
      this.m_fRollShowTime = fRollShowTime;
      this.m_nRollShowMode = nRollShowMode;
      this.m_fRollShowChildTime = fRollShowChildTime;
      this.m_fEffectAlphaShowTime = fEffectAlphaShowTime;
   }

   public native void CallOnUINotify(UIWindow var1, int var2);

   float GetLogicSizeY() {
      return this.m_vLogicSize.fY;
   }

   float GetRealByParentY() {
      float fY;
      if (this.m_bParentCenteringY) {
         float fMyHalf = this.GetRealSize().fY / 2.0F;
         float fParentHalf = this.m_vParentSize.fY / 2.0F;
         fY = this.m_vParentPos.fY + fParentHalf - fMyHalf;
      } else {
         fY = this.m_vParentPos.fY + this.m_vParentSize.fY * this.m_vLogicPos.fY;
      }

      return fY;
   }

   void ShowEditBorder() {
      if (this.m_bInitBorder) {
         this.m_cEditBorder.Show();
      }
   }

   public void ReleaseTextures() {
      this.ReleaseTexture(this.m_cNormalTexture);
   }

   void SetPosition(Vector vPos) {
      this.SetRealPos(vPos);
   }

   int GetResolution() {
      switch (GameObject.GetScreenWidth()) {
         case 640:
            return 0;
         case 800:
            return 1;
         case 1024:
            return 2;
         default:
            return 0;
      }
   }

   Vector GetLogicSize() {
      return this.m_vLogicSize;
   }

   public void SetSize(Vector vSize) {
      this.SetRealSize(vSize);
      if (this.m_FrameSprites != null) {
         this.UpdateFrameSizes();
         this.UpdateFrameTextures();
      }
   }

   void SetEffectDestSize(Vector vEffectDestSize, float fTime, int nReferPoint) {
      this.SetEffectDestSize(vEffectDestSize, fTime, nReferPoint, true);
   }

   void SetEffectDestSize(Vector vEffectDestSize, float fTime, int nReferPoint, boolean bKeepPos) {
      this.m_vEffectDestSize = vEffectDestSize;
      this.m_bEffectSize = true;
      this.m_bEffectFirstSize = true;
      this.m_fEffectSizeTime = fTime;
      this.m_vEffectSizeDiff = new Vector(vEffectDestSize);
      this.m_vEffectSizeDiff.Sub(this.GetLogicSize());
      this.m_fEffectSizeSpeed = this.m_vEffectSizeDiff.Len() / fTime;
      this.m_vEffectSizeDiff.Normalize();
      this.m_nReferPoint = nReferPoint;
      if (bKeepPos) {
         Vector vOldSize = this.GetRealSize();
         this.SetLogicSize(new Vector(vEffectDestSize));
         this.FittPosToSize(vOldSize, true);
         this.SetRealSize(vOldSize);
      }

      this.OnEffectSizeStart();
   }

   void OnEffectSize(float fTimeDiff) {
      GameObject.LogLine(this + " OnEffectSize() " + this.GetModule().GetTime());
      if (this.m_bEffectFirstSize) {
         this.m_bEffectFirstSize = false;
      } else {
         float fS = fTimeDiff * this.m_fEffectSizeSpeed;
         Vector vMove = new Vector(this.m_vEffectSizeDiff);
         vMove.Mul(fS);
         Vector vLogicSize = new Vector(this.m_vLogicSize);
         vLogicSize.Add(vMove);
         Vector vOldSize = this.GetRealSize();
         this.SetLogicSize(vLogicSize);
         this.FittPosToSize(vOldSize, false);
         this.OnSizeAndPos();
      }
   }

   void MarkDataUpdated() {
      this.m_bWasDataUpdate = true;
   }

   float GetLogicPosY() {
      return this.m_vLogicPos.fY;
   }

   float GetRealX() {
      return this.m_bParentPositionig ? this.m_vParentSize.fX * this.m_vLogicPos.fX + this.m_vParentPos.fX : m_fDimX * this.m_vLogicPos.fX;
   }

   void SetCursor(String sTex) {
      if (this.m_currCursor != null) {
         if (sTex == null) {
            Tools.CrashLogWarning("Setting null cursor texture for " + this + " \n");
         } else {
            this.m_currCursor.SetCursorTex(sTex);
         }
      }
   }

   public void ReloadSizeAndPos() {
      this.OnSizeAndPos();
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         wnd.ReloadSizeAndPos();
      }
   }

   Vector GetLogicPos() {
      return this.m_vLogicPos;
   }

   void SetProcessJoy(boolean bProcess) {
      super.ProcessJoy(bProcess);
      this.m_bProcessingJoy = bProcess;
   }

   public void OnEffectPosEnd() {
   }

   void SetEffectsParam(float fGrain) {
      this.m_fEffectGrain = fGrain;
   }

   public void TestAction1() {
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         wnd.TestAction1();
      }
   }

   UIWindow CreateUIObject(String sClassName) {
      UIWindow cNewWnd = (UIWindow)this.CreateObject(sClassName);
      cNewWnd.m_sClassName = sClassName;
      return cNewWnd;
   }

   void RenderBlock(boolean bBlock) {
      this.m_bRenderBlocking = bBlock;
      if (this.m_bRenderBlocking) {
         GameObject.BlockGameRendering();
      } else {
         GameObject.UnblockGameRendering();
      }
   }

   void ReleaseTexture(UITexture cTex) {
      if (cTex == this.m_cNormalTexture) {
         this.m_cNormalTexture = null;
      }

      if (cTex != null) {
         if (cTex.m_nId != 0) {
            this.ReleaseTexture(cTex.m_nId);
         }

         UITexture var2 = null;
      }
   }

   void SetTexture(UITexture cTexture) {
      this.m_cCurTexture = cTexture;
      if (cTexture != null) {
         if (cTexture.m_nId != 0) {
            if (this.m_FrameSprites != null) {
               this.UpdateFrameTextures();
            } else {
               Rect cRect = cTexture.GetLogicRect();
               if (cRect == null) {
                  cRect = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
               }

               if (!this.SetTexture(cTexture.m_nId, cRect) && !this.m_bReloadingTexture) {
                  Tools.CrashLogWarning("Unable to set texture " + cTexture.m_sFileName + " [id " + cTexture.m_nId + "], reloading...");
                  this.m_bReloadingTexture = true;
                  this.LoadTexture(cTexture);
                  this.SetTexture(cTexture);
                  return;
               }
            }
         } else {
            GameObject.LogLine("UIWindow: SetTexture: id==0");
         }

         this.m_bReloadingTexture = false;
      } else {
         this.SetNoTexture();
      }
   }

   void SetProcessKb(boolean bProcess) {
      super.ProcessKb(bProcess);
      this.m_bProcessingKb = bProcess;
   }

   float GetTextureAlpha() {
      return this.m_fTextureAlpha;
   }

   public void ProcessMouse(boolean bProcess) {
      super.ProcessMouse(bProcess);
   }

   void SetRealPos(Vector vPos) {
      if (this.m_bParentPositionig) {
         float fFromParentBeginX = vPos.fX - this.m_vParentPos.fX;
         float fFromParentBeginY = vPos.fY - this.m_vParentPos.fY;
         this.m_vLogicPos.fX = fFromParentBeginX / this.m_vParentSize.fX;
         this.m_vLogicPos.fY = fFromParentBeginY / this.m_vParentSize.fY;
      } else {
         this.m_vLogicPos.fX = vPos.fX / m_fDimX;
         this.m_vLogicPos.fY = vPos.fY / m_fDimY;
      }

      super.SetPos(vPos);
   }

   public void SetRelativePos(Vector vPos) {
      super.SetRelativePos(vPos);
      if (this.m_FrameSprites != null) {
         this.UpdateFrameSizes();
         this.UpdateFrameTextures();
      }
   }

   void CheckEffectAlpha() {
      float fDiff = Math.abs(this.m_fTextureAlpha - this.m_fEffectDestAlpha);
      GameObject.LogLine(" chaeck Alpha: fDiff: " + fDiff + " tolerance " + this.m_fEffectAlphaTolerance);
      if (fDiff < this.m_fEffectAlphaTolerance) {
         this.SetTextureAlpha(this.m_fTextureAlpha);
         this.m_bEffectAlpha = false;
         this.OnEffectAlphaEnd();
      }
   }

   void OnCreate() {
      this.m_vLogicPos = new Vector(0.1F, 0.1F, 0.0F);
      this.m_vLogicSize = new Vector(0.2F, 0.2F, 0.0F);
      this.m_vParentPos = new Vector(0.0F, 0.0F, 0.0F);
      this.m_vParentSize = new Vector(1.0F, 1.0F, 1.0F);
      m_fDimX = GameObject.GetScreenWidth();
      m_fDimY = GameObject.GetScreenHeight();
   }

   void ExitEditState() {
      if (this.m_cOldStateName != null) {
         this.SetState(this.m_cOldStateName);
         this.m_cOldStateName = null;
      }

      this.SetState("NoEditState");
   }

   public void OnEffectSizeEnd() {
   }

   public void TestAction2() {
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         wnd.TestAction2();
      }
   }

   void SetEffectDestAngle(float fEffectDestAngle, float fTime) {
      this.m_fEffectDestAngle = fEffectDestAngle;
      this.m_bEffectAngle = true;
      this.m_bEffectFirstAngle = true;
      this.m_fEffectAngleTime = fTime;
      float fDiff = fEffectDestAngle - this.GetRotation();
      this.m_fEffectAngleSpeed = fDiff / fTime;
      this.OnEffectAngleStart();
   }

   public void OnFrame() {
      if (this.m_bInited) {
         this.UpdateEffect();
      }
   }

   void SetActive(boolean bActive) {
      this.m_bActive = bActive;
      if (!this.m_bEditState) {
         int cnt = this.m_vChildWindows.size();

         for (int i = 0; i < cnt; i++) {
            UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
            wnd.SetActive(bActive);
         }
      }
   }

   void OnEffectAngle(float fTimeDiff) {
      GameObject.LogLine(this + " OnEffectAngle() " + this.GetModule().GetTime());
      if (this.m_bEffectFirstAngle) {
         this.m_bEffectFirstAngle = false;
      } else {
         float fS = fTimeDiff * this.m_fEffectAngleSpeed;
         float fAngle = this.GetRotation() + fS;
         this.SetRotation(fAngle);
      }
   }

   public void OnEffectSizeStart() {
   }

   void RemoveFrameSprites() {
      if (this.m_FrameSprites != null) {
         Sprite cSprite = null;

         for (int i = 0; i < this.m_FrameSprites.length; i++) {
            cSprite = this.m_FrameSprites[i];
            this.RemoveSprite(cSprite);
            cSprite.delete();
            cSprite = null;
         }

         this.m_FrameSprites = null;
      }
   }

   public void OnTextureChange() {
      if (this.m_cNormalTexture != null) {
         if (this.m_cNormalTexture.m_nId != 0) {
            this.SetTexture(this.m_cNormalTexture);
         }
      } else {
         this.SetNoTexture();
      }
   }

   void FixMemberEditParams(UIWindow wnd) {
      wnd.m_fEditBorderWidth = this.m_fEditBorderWidth;
      wnd.m_fEditBorderSens = this.m_fEditBorderSens;
      wnd.m_sCursorOutsideEditTex = this.m_sCursorOutsideEditTex;
      wnd.m_sCursorSizeTex = this.m_sCursorSizeTex;
      wnd.m_sCursorMoveTex = this.m_sCursorMoveTex;
      if (this.m_sEditTexName != null && wnd.m_sEditTexName == null) {
         wnd.CreateEditBorder(this.m_sEditTexName);
      }
   }

   void OnButtonRB(Button btnSender) {
   }

   void Copy(UIWindow cDest, UIWindow cSrc) {
      cDest.SetProcessMouse(cSrc.m_bProcessingMouse);
      cDest.SetProcessKb(cSrc.m_bProcessingKb);
      cDest.SetProcessJoy(cSrc.m_bProcessingJoy);
      cDest.m_bVisible = cSrc.m_bVisible;
      if (cSrc.m_vFrameCornerSize != null) {
         cDest.m_vFrameCornerSize = new Vector(cSrc.m_vFrameCornerSize);
         if (cSrc.m_FrameSprites != null) {
            cDest.CreateFrameSprites();
         }
      }

      if (cSrc.m_cNormalTexture != null) {
         cDest.m_cNormalTexture = new UITexture(cDest);
         cDest.m_cNormalTexture.CopyTexture(cSrc.m_cNormalTexture);
         cDest.SetTexture(this.m_cNormalTexture);
      } else {
         cDest.m_cNormalTexture = null;
      }

      cDest.SetTextureAlpha(cSrc.m_fTextureAlpha);
      if (cSrc.m_sEditTexName != null) {
         cDest.CreateEditBorder(cSrc.m_sEditTexName);
      }

      if (cSrc.m_sCursorOutsideEditTex != null) {
         cDest.m_sCursorOutsideEditTex = cSrc.m_sCursorOutsideEditTex;
      }

      if (cSrc.m_sCursorSizeTex != null) {
         cDest.m_sCursorSizeTex = cSrc.m_sCursorSizeTex;
      }

      if (cSrc.m_sCursorMoveTex != null) {
         cDest.m_sCursorMoveTex = cSrc.m_sCursorMoveTex;
      }

      cDest.m_fEditBorderWidth = cSrc.m_fEditBorderWidth;
      cDest.m_fEditBorderSens = cSrc.m_fEditBorderSens;
      cDest.m_vLogicPos = new Vector(cSrc.m_vLogicPos);
      cDest.m_vLogicSize = new Vector(cSrc.m_vLogicSize);
      cDest.m_bParentPositionig = cSrc.m_bParentPositionig;
      cDest.m_bParentCenteringX = cSrc.m_bParentCenteringX;
      cDest.m_bParentCenteringY = cSrc.m_bParentCenteringY;
      cDest.m_bParentSizingX = cSrc.m_bParentSizingX;
      cDest.m_bParentSizingY = cSrc.m_bParentSizingY;
      int cnt = cSrc.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow cSrcChild = (UIWindow)cSrc.m_vChildWindows.elementAt(i);
         UIWindow cWndNew = (UIWindow)this.CreateObject(cSrcChild.m_sClassName);
         cWndNew.m_sClassName = cSrcChild.m_sClassName;
         cWndNew.m_sId = cSrcChild.m_sId;
         cSrcChild.Copy(cWndNew, cSrcChild);
         cDest.AddChild(cWndNew);
      }
   }

   void ShowEditParams() {
      GameObject.CrashLog(
         "\n  Wnd: "
            + this
            + "\n "
            + " -- "
            + this
            + " m_fEditBorderWidth "
            + this.m_fEditBorderWidth
            + "\n "
            + " -- "
            + this
            + " m_fEditBorderSens "
            + this.m_fEditBorderSens
            + "\n "
            + " -- "
            + this
            + " m_sCursorSizeTex "
            + this.m_sCursorSizeTex
            + "\n "
            + " -- "
            + this
            + " m_sCursorMoveTex "
            + this.m_sCursorMoveTex
            + "\n "
            + " -- "
            + this
            + " m_sEditTexName "
            + this.m_sEditTexName
            + "\n "
            + " -- "
            + this
            + " m_nEditTexture "
            + this.m_nEditTexture
            + "\n "
            + " -- "
            + this
            + " m_cEditBorder "
            + this.m_cEditBorder
            + "\n "
      );
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         wnd.ShowEditParams();
      }
   }

   void SetAlphaForAll(float fAlpha) {
      this.SetAlpha(fAlpha);
      UIWindow wnd = null;
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         if (wnd != null) {
            wnd.SetAlphaForAll(fAlpha);
         }
      }
   }

   void CreateEditBorder(String sEditTexFileName) {
      if (this.m_cEditBorder == null || !this.m_sEditTexName.equals(sEditTexFileName)) {
         if (this.m_cEditBorder != null) {
            this.DestroyEditBorder();
         }

         if (sEditTexFileName != null) {
            this.m_cEditBorder = (Sprite)this.CreateObject("Sprite");
            this.m_nEditTexture = this.m_cEditBorder.AddTexture(sEditTexFileName, true, true);
            this.m_sEditTexName = sEditTexFileName;
         }
      }
   }

   public void SetNoTexture() {
      this.m_cCurTexture = null;
      super.SetNoTexture();
      if (this.m_FrameSprites != null) {
         for (int i = 0; i < _FRAME_ELEMS; i++) {
            this.m_FrameSprites[i].SetNoTexture();
         }
      }
   }

   void AddChild(UIWindow wndNew) {
      if (wndNew.m_wndParent != null) {
         wndNew.m_wndParent.RemoveChild(wndNew);
      }

      this.m_vChildWindows.addElement(wndNew);
      super.AddChild(wndNew);
      wndNew.CreateFrameSprites();
      wndNew.m_wndParent = this;
   }

   void UpdateFrameElemTexture(int nID) {
      Sprite sprite = this.m_FrameSprites[nID];
      Vector vSize = this.GetSize();
      Rect cRect = new Rect();
      if (this.m_cCurTexture != null) {
         Rect cTRect = this.m_cCurTexture.m_rRect;
         if (cTRect == null) {
            cTRect = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
         }

         boolean bDownsizeX = false;
         boolean bDownsizeY = false;
         float nTexturePartWidth = this.m_cCurTexture.m_rRect.fRight - this.m_cCurTexture.m_rRect.fLeft;
         float nTexturePartHeight = this.m_cCurTexture.m_rRect.fBottom - this.m_cCurTexture.m_rRect.fTop;
         if (vSize.fX < nTexturePartWidth) {
            bDownsizeX = true;
         }

         if (vSize.fY < nTexturePartHeight) {
            bDownsizeY = true;
         }

         float fXMul = 1.0F / this.m_cCurTexture.m_fWidth;
         float fYMul = 1.0F / this.m_cCurTexture.m_fHeight;
         int nFrameWidth = (int)this.m_vFrameCornerSize.fX;
         int nFrameHeight = (int)this.m_vFrameCornerSize.fY;
         switch (nID) {
            case 0:
               cRect.fLeft = (cTRect.fRight - nFrameWidth) * fXMul;
               cRect.fRight = cTRect.fRight * fXMul;
               cRect.fTop = (cTRect.fTop + nFrameHeight) * fYMul;
               if (bDownsizeY) {
                  cRect.fBottom = (cTRect.fTop + vSize.fY - nFrameHeight * 2.0F) * fYMul;
               } else {
                  cRect.fBottom = (cTRect.fBottom - nFrameHeight) * fYMul;
               }

               if (!sprite.SetTexture(this.m_cCurTexture.m_nId, cRect) && !this.m_bReloadingTexture) {
                  Tools.CrashLogWarning("Unable to set texture " + this.m_cCurTexture.m_sFileName + " [id " + this.m_cCurTexture.m_nId + "], reloading...");
                  this.m_bReloadingTexture = true;
                  this.LoadTexture(this.m_cCurTexture);
                  this.SetTexture(this.m_cCurTexture);
                  return;
               }
               break;
            case 1:
               cRect.fLeft = (cTRect.fLeft + nFrameWidth) * fXMul;
               cRect.fTop = (cTRect.fTop + nFrameHeight) * fYMul;
               cRect.fRight = (cTRect.fRight - nFrameWidth) * fXMul;
               cRect.fBottom = (cTRect.fBottom - nFrameHeight) * fYMul;
               if (!sprite.SetTexture(this.m_cCurTexture.m_nId, cRect) && !this.m_bReloadingTexture) {
                  Tools.CrashLogWarning("Unable to set texture " + this.m_cCurTexture.m_sFileName + " [id " + this.m_cCurTexture.m_nId + "], reloading...");
                  this.m_bReloadingTexture = true;
                  this.LoadTexture(this.m_cCurTexture);
                  this.SetTexture(this.m_cCurTexture);
                  return;
               }
               break;
            case 2:
               cRect.fLeft = cTRect.fLeft * fXMul;
               cRect.fRight = (cTRect.fLeft + nFrameWidth) * fXMul;
               cRect.fTop = (cTRect.fTop + nFrameHeight) * fYMul;
               if (bDownsizeY) {
                  cRect.fBottom = (cTRect.fTop + vSize.fY - nFrameHeight * 2.0F) * fYMul;
               } else {
                  cRect.fBottom = (cTRect.fBottom - nFrameHeight) * fYMul;
               }

               if (!sprite.SetTexture(this.m_cCurTexture.m_nId, cRect) && !this.m_bReloadingTexture) {
                  Tools.CrashLogWarning("Unable to set texture " + this.m_cCurTexture.m_sFileName + " [id " + this.m_cCurTexture.m_nId + "], reloading...");
                  this.m_bReloadingTexture = true;
                  this.LoadTexture(this.m_cCurTexture);
                  this.SetTexture(this.m_cCurTexture);
                  return;
               }
               break;
            case 3:
               cRect.fLeft = (cTRect.fRight - nFrameWidth) * fXMul;
               cRect.fTop = (cTRect.fBottom - nFrameHeight) * fYMul;
               cRect.fRight = cTRect.fRight * fXMul;
               cRect.fBottom = cTRect.fBottom * fYMul;
               if (!sprite.SetTexture(this.m_cCurTexture.m_nId, cRect) && !this.m_bReloadingTexture) {
                  Tools.CrashLogWarning("Unable to set texture " + this.m_cCurTexture.m_sFileName + " [id " + this.m_cCurTexture.m_nId + "], reloading...");
                  this.m_bReloadingTexture = true;
                  this.LoadTexture(this.m_cCurTexture);
                  this.SetTexture(this.m_cCurTexture);
                  return;
               }
               break;
            case 4:
               cRect.fLeft = (cTRect.fLeft + nFrameWidth) * fXMul;
               if (bDownsizeX) {
                  cRect.fRight = (cTRect.fLeft + vSize.fX - nFrameWidth * 2.0F) * fXMul;
               } else {
                  cRect.fRight = (cTRect.fRight - nFrameWidth) * fXMul;
               }

               cRect.fTop = (cTRect.fBottom - nFrameHeight) * fYMul;
               cRect.fBottom = cTRect.fBottom * fYMul;
               if (!sprite.SetTexture(this.m_cCurTexture.m_nId, cRect) && !this.m_bReloadingTexture) {
                  Tools.CrashLogWarning("Unable to set texture " + this.m_cCurTexture.m_sFileName + " [id " + this.m_cCurTexture.m_nId + "], reloading...");
                  this.m_bReloadingTexture = true;
                  this.LoadTexture(this.m_cCurTexture);
                  this.SetTexture(this.m_cCurTexture);
                  return;
               }
               break;
            case 5:
               cRect.fLeft = cTRect.fLeft * fXMul;
               cRect.fTop = (cTRect.fBottom - nFrameHeight) * fYMul;
               cRect.fRight = (cTRect.fLeft + nFrameWidth) * fXMul;
               cRect.fBottom = cTRect.fBottom * fYMul;
               if (!sprite.SetTexture(this.m_cCurTexture.m_nId, cRect) && !this.m_bReloadingTexture) {
                  Tools.CrashLogWarning("Unable to set texture " + this.m_cCurTexture.m_sFileName + " [id " + this.m_cCurTexture.m_nId + "], reloading...");
                  this.m_bReloadingTexture = true;
                  this.LoadTexture(this.m_cCurTexture);
                  this.SetTexture(this.m_cCurTexture);
                  return;
               }
               break;
            case 6:
               cRect.fLeft = (cTRect.fLeft + nFrameWidth) * fXMul;
               if (bDownsizeX) {
                  cRect.fRight = (cTRect.fLeft + vSize.fX - nFrameWidth * 2.0F) * fXMul;
               } else {
                  cRect.fRight = (cTRect.fRight - nFrameWidth) * fXMul;
               }

               cRect.fTop = cTRect.fTop * fYMul;
               cRect.fBottom = (cTRect.fTop + nFrameHeight) * fYMul;
               if (!sprite.SetTexture(this.m_cCurTexture.m_nId, cRect) && !this.m_bReloadingTexture) {
                  Tools.CrashLogWarning("Unable to set texture " + this.m_cCurTexture.m_sFileName + " [id " + this.m_cCurTexture.m_nId + "], reloading...");
                  this.m_bReloadingTexture = true;
                  this.LoadTexture(this.m_cCurTexture);
                  this.SetTexture(this.m_cCurTexture);
                  return;
               }
               break;
            case 7:
               cRect.fLeft = cTRect.fLeft * fXMul;
               cRect.fTop = cTRect.fTop * fYMul;
               cRect.fRight = (cTRect.fLeft + nFrameWidth) * fXMul;
               cRect.fBottom = (cTRect.fTop + nFrameHeight) * fYMul;
               if (!sprite.SetTexture(this.m_cCurTexture.m_nId, cRect) && !this.m_bReloadingTexture) {
                  Tools.CrashLogWarning("Unable to set texture " + this.m_cCurTexture.m_sFileName + " [id " + this.m_cCurTexture.m_nId + "], reloading...");
                  this.m_bReloadingTexture = true;
                  this.LoadTexture(this.m_cCurTexture);
                  this.SetTexture(this.m_cCurTexture);
                  return;
               }
               break;
            case 8:
               cRect.fLeft = (cTRect.fRight - nFrameWidth) * fXMul;
               cRect.fTop = cTRect.fTop * fYMul;
               cRect.fRight = cTRect.fRight * fXMul;
               cRect.fBottom = (cTRect.fTop + nFrameHeight) * fYMul;
               if (!sprite.SetTexture(this.m_cCurTexture.m_nId, cRect) && !this.m_bReloadingTexture) {
                  Tools.CrashLogWarning("Unable to set texture " + this.m_cCurTexture.m_sFileName + " [id " + this.m_cCurTexture.m_nId + "], reloading...");
                  this.m_bReloadingTexture = true;
                  this.LoadTexture(this.m_cCurTexture);
                  this.SetTexture(this.m_cCurTexture);
                  return;
               }
         }
      }
   }

   public void MoveTop() {
      super.MoveTop();
      if (this.m_FrameSprites != null) {
         for (int i = 0; i < _FRAME_ELEMS; i++) {
            this.m_FrameSprites[i].MoveTop();
         }
      }
   }

   void UpdateFrameTextures() {
      Sprite sprite = null;

      for (int i = 0; i < _FRAME_ELEMS; i++) {
         this.UpdateFrameElemTexture(i);
      }
   }

   Vector CalculateSize() {
      m_fDimX = GameObject.GetScreenWidth();
      m_fDimY = GameObject.GetScreenHeight();
      Vector vNewSize = new Vector(this.m_vLogicSize.fX * m_fDimX, this.m_vLogicSize.fY * m_fDimY, 0.0F);
      if (this.m_bParentSizingX) {
         this.UpdateParentPos();
         vNewSize.fX = this.m_vLogicSize.fX * this.m_vParentSize.fX;
      }

      if (this.m_bParentSizingY) {
         this.UpdateParentPos();
         vNewSize.fY = this.m_vLogicSize.fY * this.m_vParentSize.fY;
      }

      return vNewSize;
   }

   void SetLogicSize(Vector vSize) {
      this.m_vLogicSize = vSize;
      this.OnSizeAndPos();
   }

   void CheckEffectSize() {
      float fDiff = this.m_vEffectDestSize.Distance(this.GetLogicSize());
      GameObject.LogLine(this + " CheckEffectSize() fDiff: " + fDiff + " tolerance " + this.m_fEffectPosTolerance);
      if (fDiff < this.m_fEffectPosTolerance) {
         Vector vOldSize = this.GetRealSize();
         this.SetLogicSize(this.m_vEffectDestSize);
         this.FittPosToSize(vOldSize, false);
         this.OnSizeAndPos();
         if (this.m_bUnrollingState) {
            this.m_bUnrollingState = false;
            this.ShowEffectChilds();
         }

         if (this.m_bRollingState) {
            this.SetLogicPos(this.m_vRollEndPos);
            this.SetLogicSize(this.m_vRollEndSize);
            this.OnSizeAndPos();
            this.m_bRollingState = false;
            this.Hide();
         }

         this.m_bEffectSize = false;
         this.OnEffectSizeEnd();
      }
   }

   public void ShowEffectChilds() {
      this.m_fRollShowChildCount = 0;
      this.CallMethodIn("ShowEffectNextChild", 0.0F);
   }

   boolean LoadIncluded(String sFileName) {
      ParseKeyword root = GameObject.ParseFile(sFileName);
      if (root == null) {
         GameObject.CrashLog("No file !\n");
         return false;
      }

      for (ParseKeyword key = root; key != null; key = key.GetNext()) {
         if (key.Equals("Included")) {
            this.Load(key);
            return true;
         }
      }

      return false;
   }

   void SetCursorForMembers(String sCurTex) {
      this.m_sCursorTex = sCurTex;
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         wnd.SetCursorForMembers(sCurTex);
      }
   }

   void SetLogicPos(Vector vPos) {
      this.m_vLogicPos = vPos;
      this.OnSizeAndPos();
   }

   boolean SearchAndRemove(UIWindow cWndToDel) {
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         if (cWndToDel == wnd) {
            wnd.ReleaseTextures();
            wnd.Remove();
            this.RemoveChild(wnd);
            wnd.delete();
            UIWindow var7 = null;
            UIWindow var6 = null;
            return true;
         }

         boolean bDeleted = wnd.SearchAndRemove(cWndToDel);
         if (bDeleted) {
            return true;
         }
      }

      return false;
   }

   void RemoveChild(UIWindow wnd) {
      wnd.DetachFromParent();
      this.m_vChildWindows.removeElement(wnd);
   }

   public void MoveTopChild(UIWindow cWndToTop) {
      int nInd = -1;
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow cWnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         if (cWnd == cWndToTop) {
            nInd = i;
            break;
         }
      }

      if (nInd > 0) {
         this.m_vChildWindows.removeElementAt(nInd);
         this.m_vChildWindows.insertElementAt(cWndToTop, 0);
      }
   }

   void ConfirmSizeAndPos() {
      if (this.m_bParentPositionig) {
         this.UpdateParentPos();
      }

      float fX = 0.0F;
      float fY = 0.0F;
      float fZ = 0.0F;
      if (this.m_bParentCenteringX) {
         fX = this.GetRealX();
      } else {
         fX = this.GetPos().fX;
      }

      if (this.m_bParentCenteringY) {
         fY = this.GetRealY();
      } else {
         fY = this.GetPos().fY;
      }

      fZ = this.GetPos().fZ;
      this.SetRealPos(new Vector(fX, fY, fZ));
      this.SetRealSize(this.GetSize());
   }

   public void ShowEffectNextChild() {
      if (this.m_fRollShowChildCount < this.m_vChildWindows.size()) {
         ((UIWindow)this.m_vChildWindows.elementAt(this.m_fRollShowChildCount)).ShowWithEffect();
         this.m_fRollShowChildCount++;
         this.CallMethodIn("ShowEffectNextChild", this.m_fRollShowChildTime);
      }
   }

   Object GetData() {
      return this.m_cData;
   }

   public String toString() {
      return this.m_sId != null ? new String(this.m_sId) + " [" + super.toString() + "]" : "<noname> [" + super.toString() + "]";
   }

   public void SetEditState() {
      if (super.CurrentState != null) {
         this.m_cOldStateName = super.CurrentState.getClass().getName();
      }

      this.SetState("EditState");
   }

   boolean IsEditState() {
      return this.m_bEditState;
   }

   void OnMouseLeave(float fMouseX, float fMouseY) {
      if (this.m_bActive) {
         ;
      }
   }

   public void OnEffectPosStart() {
   }

   public void OnEffectAlphaStart() {
   }

   public void OnEffectAngleStart() {
   }

   void CreateFrameSprites() {
      if (this.m_vFrameCornerSize != null && this.m_FrameSprites == null && (this.m_vFrameCornerSize.fX != 0.0F || this.m_vFrameCornerSize.fY != 0.0F)) {
         this.SetNoTexture();
         _FRAME_ELEMS = 12;
         this.m_FrameSprites = new Sprite[_FRAME_ELEMS];
         Sprite sprite = null;

         for (int i = 0; i < _FRAME_ELEMS; i++) {
            sprite = (Sprite)this.CreateObject("Sprite");
            this.m_FrameSprites[i] = sprite;
            this.AddChild(sprite);
            sprite.Show();
         }
      }
   }

   void UpdateFrameSprites() {
      if (this.m_FrameSprites != null) {
         if (this.m_vFrameCornerSize == null) {
            this.RemoveFrameSprites();
            return;
         }

         if (this.m_vFrameCornerSize.Len() == 0.0F) {
            this.RemoveFrameSprites();
            return;
         }

         this.UpdateFrameSizes();
         this.UpdateFrameTextures();
      } else {
         this.CreateFrameSprites();
      }
   }

   void UpdateGSObjectName() {
      if (this.m_sId != null) {
         this.SetName(this.m_sId);
      }
   }

   void ClearModal() {
   }

   UIWindow GetElem(String sId) {
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         if (wnd.m_sId != null) {
            if (wnd.m_sId.equals(sId)) {
               return wnd;
            }

            UIWindow found = wnd.GetElem(sId);
            if (found != null) {
               return found;
            }
         }
      }

      return null;
   }

   public void HideWithEffect() {
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         wnd.Hide();
      }

      if (!this.m_bRolling && this.m_fEffectAlphaHideTime <= 0.0F) {
         this.Hide();
      } else {
         if (this.m_fEffectAlphaHideTime > 0.0F) {
            this.m_bAlphaHidingState = true;
            this.m_fEffectHideAlphaAfter = this.m_fTextureAlpha;
            this.SetEffectDestAlpha(0.0F, this.m_fEffectAlphaHideTime);
         }

         if (this.m_bRolling) {
            this.m_vRollEndPos = new Vector(this.GetLogicPos());
            this.m_vRollEndSize = new Vector(this.GetLogicSize());
            this.m_bRollingState = true;
            GameObject.LogLine("ShowEffect in time " + this.m_fRollShowTime);
            this.SetEffectDestSize(new Vector(0.0F, 0.0F, 0.0F), this.m_fRollShowTime, this.m_nRollShowMode, false);
         }
      }
   }

   public void TestAction() {
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         wnd.TestAction();
      }
   }

   float GetLogicSizeX() {
      return this.m_vLogicSize.fX;
   }

   float GetRealY() {
      return this.m_bParentPositionig ? this.m_vParentSize.fY * this.m_vLogicPos.fY + this.m_vParentPos.fY : m_fDimY * this.m_vLogicPos.fY;
   }

   boolean AreDataUpdated() {
      if (this.m_bWasDataUpdate) {
         return true;
      }

      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         if (wnd.AreDataUpdated()) {
            return true;
         }
      }

      return false;
   }

   void EditUpdated() {
      if (this.m_bEditState && this.IsVisible()) {
         this.DisplayEditBorder();
      }
   }

   void SetTextureAlpha(float fTextureAlpha) {
      this.m_fTextureAlpha = fTextureAlpha;
      this.SetAlpha(this.m_fTextureAlpha);
   }

   float GetRealByParentX() {
      float fX;
      if (this.m_bParentCenteringX) {
         float fMyHalf = this.GetRealSize().fX / 2.0F;
         float fParentHalf = this.m_vParentSize.fX / 2.0F;
         fX = this.m_vParentPos.fX + fParentHalf - fMyHalf;
      } else {
         fX = this.m_vParentPos.fX + this.m_vParentSize.fX * this.m_vLogicPos.fX;
      }

      return fX;
   }

   void ConfirmEdit() {
      if (this.m_bParentPositionig) {
         this.UpdateParentPos();
      }

      float fX = 0.0F;
      float fY = 0.0F;
      float fZ = 0.0F;
      if (this.m_bParentCenteringX) {
         fX = this.GetRealX();
      } else {
         fX = this.GetPos().fX;
      }

      if (this.m_bParentCenteringY) {
         fY = this.GetRealY();
      } else {
         fY = this.GetPos().fY;
      }

      fZ = this.GetPos().fZ;
      this.SetRealPos(new Vector(fX, fY, fZ));
      this.SetRealSize(this.GetSize());
      this.ReloadSizeAndPos();
      this.MarkDataUpdated();
   }

   public native void CallOnUICommand(UIWindow var1, int var2);

   boolean Load(ParseKeyword wndKey) {
      for (ParseKeyword paramKey = wndKey.GetChild(); paramKey != null; paramKey = paramKey.GetNext()) {
         if (paramKey.Equals("LoadIncluded")) {
            this.LoadIncluded(paramKey.GetSParam(0));
         }

         if (paramKey.Equals("Id")) {
            this.m_sId = paramKey.GetSParam(0);
         }

         if (paramKey.Equals("Window")) {
            if (this.m_bLogging) {
               GameObject.LogLine("WYKRYLEM: Window ---");
            }

            String sClassName = paramKey.GetSParam(0);
            UIWindow cWnd = this.CreateUIObject(sClassName);
            cWnd.m_sClassName = sClassName;
            if (this instanceof UIControlObject) {
               cWnd.m_cSupervisor = (UIControlObject)this;
            } else {
               cWnd.m_cSupervisor = this.m_cSupervisor;
            }

            cWnd.m_sId = paramKey.GetSParam(1);
            cWnd.m_sDefType = paramKey.GetSParam(2);
            if (this.LoadPatternableElem(paramKey, cWnd, "Window")) {
               if (cWnd.m_sId.equals("Window")) {
                  if (this instanceof UIControlObject) {
                     ((UIControlObject)this).AddPattern(cWnd);
                  } else {
                     this.m_cSupervisor.AddPattern(cWnd);
                  }
               } else {
                  this.AddChild(cWnd);
               }
            }
         }

         if (paramKey.Equals("Static")) {
            if (this.m_bLogging) {
               GameObject.LogLine("Key: Static ---");
            }

            String sClassName = paramKey.GetSParam(0);
            UIWindow cStatic = (UIStatic)this.CreateUIObject(sClassName);
            cStatic.m_sClassName = sClassName;
            if (this instanceof UIControlObject) {
               cStatic.m_cSupervisor = (UIControlObject)this;
            } else {
               cStatic.m_cSupervisor = this.m_cSupervisor;
            }

            cStatic.m_sId = paramKey.GetSParam(1);
            cStatic.m_sDefType = paramKey.GetSParam(2);
            if (this.LoadPatternableElem(paramKey, cStatic, "Static")) {
               if (cStatic.m_sId.equals("Static")) {
                  if (this instanceof UIControlObject) {
                     ((UIControlObject)this).AddPattern(cStatic);
                  } else {
                     this.m_cSupervisor.AddPattern(cStatic);
                  }
               } else {
                  this.AddChild(cStatic);
               }
            } else {
               GameObject.LogLine("Zjebany static");
            }
         }

         if (paramKey.Equals("ControlObject")) {
            if (this.m_bLogging) {
               GameObject.LogLine("WYKRYLEM: ControlObject ---");
            }

            String sClassName = paramKey.GetSParam(0);
            UIControlObject cCtl = (UIControlObject)this.CreateUIObject(sClassName);
            cCtl.m_sClassName = sClassName;
            if (this instanceof UIControlObject) {
               cCtl.m_cSupervisor = (UIControlObject)this;
            } else {
               cCtl.m_cSupervisor = this.m_cSupervisor;
            }

            cCtl.m_sId = paramKey.GetSParam(1);
            cCtl.m_sDefType = paramKey.GetSParam(2);
            if (this.LoadPatternableElem(paramKey, cCtl, "ControlObject")) {
               if (cCtl.m_sId.equals("ControlObject")) {
                  if (this instanceof UIControlObject) {
                     ((UIControlObject)this).AddPattern(cCtl);
                  } else {
                     this.m_cSupervisor.AddPattern(cCtl);
                  }
               } else {
                  this.AddChild(cCtl);
               }
            }
         }

         if (paramKey.Equals("Button")) {
            if (this.m_bLogging) {
               GameObject.LogLine("WYKRYLEM: Button ---");
            }

            String sClassName = paramKey.GetSParam(0);
            UIButton btn = (UIButton)this.CreateUIObject(sClassName);
            btn.m_sClassName = sClassName;
            if (this instanceof UIControlObject) {
               btn.m_cSupervisor = (UIControlObject)this;
            } else {
               btn.m_cSupervisor = this.m_cSupervisor;
            }

            btn.m_sId = paramKey.GetSParam(1);
            btn.m_sText = paramKey.GetSParam(2);
            btn.m_sDefType = paramKey.GetSParam(3);
            if (this.LoadPatternableElem(paramKey, btn, "Button")) {
               if (btn.m_sId.equals("Button")) {
                  if (this instanceof UIControlObject) {
                     ((UIControlObject)this).AddPattern(btn);
                  } else {
                     this.m_cSupervisor.AddPattern(btn);
                  }
               } else {
                  this.AddChild(btn);
               }
            }
         }

         if (paramKey.Equals("Menu")) {
            if (this.m_bLogging) {
               GameObject.LogLine("WYKRYLEM: Menu ---");
            }

            String sClassName = paramKey.GetSParam(0);
            UIMenu menu = (UIMenu)this.CreateUIObject(sClassName);
            menu.m_sClassName = sClassName;
            if (this instanceof UIControlObject) {
               menu.m_cSupervisor = (UIControlObject)this;
            } else {
               menu.m_cSupervisor = this.m_cSupervisor;
            }

            menu.m_sId = paramKey.GetSParam(1);
            menu.m_sDefType = paramKey.GetSParam(2);
            if (this.LoadPatternableElem(paramKey, menu, "Menu")) {
               if (menu.m_sId.equals("Menu")) {
                  this.m_cSupervisor.AddPattern(menu);
               } else {
                  this.AddChild(menu);
               }
            }
         }

         if (paramKey.Equals("Edit")) {
            if (this.m_bLogging) {
               GameObject.LogLine("WYKRYLEM: Edit ---");
            }

            String sClassName = paramKey.GetSParam(0);
            UIEdit cEdit = (UIEdit)this.CreateUIObject(sClassName);
            cEdit.m_sClassName = sClassName;
            if (this instanceof UIControlObject) {
               cEdit.m_cSupervisor = (UIControlObject)this;
            } else {
               cEdit.m_cSupervisor = this.m_cSupervisor;
            }

            cEdit.m_sId = paramKey.GetSParam(1);
            cEdit.m_sText = paramKey.GetSParam(2);
            cEdit.m_sDefType = paramKey.GetSParam(3);
            if (cEdit.m_sDefType.equals("Regular")) {
               UIButton pattWnd = (UIButton)this.m_cSupervisor.GetPattern("Edit");
               if (pattWnd == null) {
                  pattWnd = (UIButton)this.m_cSupervisor.GetPattern("Button");
               }

               if (pattWnd != null) {
                  pattWnd.Copy(cEdit, pattWnd);
                  cEdit.Load(paramKey);
                  if (cEdit.m_sId.equals("Edit")) {
                     if (this instanceof UIControlObject) {
                        ((UIControlObject)this).AddPattern(cEdit);
                     } else {
                        this.m_cSupervisor.AddPattern(cEdit);
                     }
                  } else {
                     this.AddChild(cEdit);
                  }
               }
            }

            if (cEdit.m_sDefType.equals("Specific")) {
               cEdit.Load(paramKey);
               if (cEdit.m_sId.equals("Edit")) {
                  this.m_cSupervisor.AddPattern(cEdit);
               } else {
                  this.AddChild(cEdit);
               }
            }
         }

         if (paramKey.Equals("LogicPos")) {
            float fV0 = paramKey.GetFParam(0);
            float fV1 = paramKey.GetFParam(1);
            Vector vPos = new Vector(fV0, fV1, 0.0F);
            this.SetLogicPos(vPos);
         }

         if (paramKey.Equals("LogicSize")) {
            float fV0 = paramKey.GetFParam(0);
            float fV1 = paramKey.GetFParam(1);
            Vector vSize = new Vector(fV0, fV1, 0.0F);
            this.SetLogicSize(vSize);
         }

         if (paramKey.Equals("Mouse")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.SetProcessMouse(true);
            } else {
               this.SetProcessMouse(false);
            }
         }

         if (paramKey.Equals("Keyboard")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.SetProcessKb(true);
            } else {
               this.SetProcessKb(false);
            }
         }

         if (paramKey.Equals("Joy")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.SetProcessJoy(true);
            } else {
               this.SetProcessJoy(false);
            }
         }

         if (paramKey.Equals("Texture")) {
            this.m_cNormalTexture = new UITexture(this);
            this.m_cNormalTexture.m_sFileName = paramKey.GetSParam(0);
            this.m_cNormalTexture.m_rRect = null;
            this.LoadTexture(this.m_cNormalTexture);
         }

         if (paramKey.Equals("TextureAlpha")) {
            this.SetTextureAlpha(paramKey.GetFParam(0));
         }

         if (paramKey.Equals("TextureRect")) {
            this.m_cNormalTexture = new UITexture(this);
            this.m_cNormalTexture.m_sFileName = paramKey.GetSParam(0);
            this.m_cNormalTexture
               .SetRect(
                  paramKey.GetFParam(1), paramKey.GetFParam(2), paramKey.GetFParam(3), paramKey.GetFParam(4), paramKey.GetFParam(5), paramKey.GetFParam(6)
               );
            this.LoadTexture(this.m_cNormalTexture);
         }

         if (paramKey.Equals("FrameCornerSize")) {
            this.m_vFrameCornerSize = new Vector(paramKey.GetIParam(0), paramKey.GetIParam(1), 0.0F);
         }

         if (paramKey.Equals("EditStateOnInit")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.m_bEditStateOnInit = true;
            } else {
               this.m_bEditStateOnInit = false;
            }
         }

         if (paramKey.Equals("Visible")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.m_bVisible = true;
            } else {
               this.m_bVisible = false;
            }
         }

         if (paramKey.Equals("Hidden")) {
            this.m_bVisible = false;
         }

         if (paramKey.Equals("ParentPositioning")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.m_bParentPositionig = true;
            }

            if (nVal == 0) {
               this.m_bParentPositionig = false;
            }
         }

         if (paramKey.Equals("ParentCenteringX")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.m_bParentCenteringX = true;
            }

            if (nVal == 0) {
               this.m_bParentCenteringX = false;
            }
         }

         if (paramKey.Equals("ParentCenteringY")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.m_bParentCenteringY = true;
            }

            if (nVal == 0) {
               this.m_bParentCenteringY = false;
            }
         }

         if (paramKey.Equals("ParentSizingX")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.m_bParentSizingX = true;
            }

            if (nVal == 0) {
               this.m_bParentSizingX = false;
            }
         }

         if (paramKey.Equals("ParentSizingY")) {
            int nVal = paramKey.GetIParam(0);
            if (nVal == 1) {
               this.m_bParentSizingY = true;
            }

            if (nVal == 0) {
               this.m_bParentSizingY = false;
            }
         }
      }

      if (this.m_FrameSprites == null && this.m_vFrameCornerSize != null) {
         this.CreateFrameSprites();
      }

      this.OnTextureChange();
      this.OnSizeAndPos();
      return true;
   }

   public void OnEffectAlphaEnd() {
      if (this.m_bAlphaHidingState) {
         this.Hide();
         this.SetTextureAlpha(this.m_fEffectHideAlphaAfter);
         this.m_bAlphaHidingState = false;
      }
   }

   void OnRBUp(float fMouseX, float fMouseY) {
   }

   void UpdateParentPos() {
      if (this.m_wndParent != null) {
         if (this.m_wndParent.m_bParentPositionig) {
            this.m_wndParent.UpdateParentPos();
            this.m_vParentPos = new Vector(this.m_wndParent.GetRealByParentX(), this.m_wndParent.GetRealByParentY(), 0.0F);
         } else {
            this.m_vParentPos = new Vector(this.m_wndParent.GetRealX(), this.m_wndParent.GetRealY(), 0.0F);
         }

         this.m_vParentSize = new Vector(this.m_wndParent.GetRealSize().fX, this.m_wndParent.GetRealSize().fY, 0.0F);
      } else {
         this.m_vParentPos = new Vector(0.0F, 0.0F, 0.0F);
         this.m_vParentSize = new Vector(m_fDimX, m_fDimY, 0.0F);
      }
   }

   public void SetPos(Vector vPos) {
      this.SetRealPos(vPos);
      if (this.m_FrameSprites != null) {
         this.UpdateFrameSizes();
         this.UpdateFrameTextures();
      }
   }

   void Remove() {
      int cnt = this.m_vChildWindows.size();

      while (this.m_vChildWindows.size() > 0) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(0);
         this.RemoveChild(wnd);
         wnd.ReleaseTextures();
         wnd.Remove();
         wnd.DetachFromParent();
         wnd.delete();
         UIWindow var4 = null;
      }

      this.DestroyEditBorder();
      this.m_cSupervisor = null;
      this.m_wndParent = null;
      if (this.m_FrameSprites != null) {
         for (int i = 0; i < this.m_FrameSprites.length; i++) {
            this.m_FrameSprites[i] = null;
         }

         this.m_FrameSprites = null;
      }
   }

   String GetSizeString() {
      return this.GetSize().toString();
   }

   void SetEditMouseProcess() {
      GameObject.CrashLog("SetMouse for " + this + " \n ");
      if (this.m_wndParent != null) {
         this.m_wndParent.SetEditMouseProcess();
      }

      this.ProcessMouse(true);
   }

   void SetEffectDestPos(Vector vEffectDestPos, float fTime) {
      GameObject.LogLine(" SetEffectDestPos() ");
      this.m_vEffectDestPos = vEffectDestPos;
      this.m_bEffectPos = true;
      this.m_bEffectFirstPos = true;
      this.m_fEffectPosTime = fTime;
      this.m_vEffectPosDiff = new Vector(vEffectDestPos);
      this.m_vEffectPosDiff.Sub(this.GetLogicPos());
      this.m_fEffectPosSpeed = this.m_vEffectPosDiff.Len() / fTime;
      this.m_vEffectPosDiff.Normalize();
      this.OnEffectPosStart();
   }

   void OnEffectPos(float fTimeDiff) {
      GameObject.LogLine(this + " OnEffectPos() " + this.GetModule().GetTime());
      if (this.m_bEffectFirstPos) {
         this.m_bEffectFirstPos = false;
      } else {
         float fS = fTimeDiff * this.m_fEffectPosSpeed;
         Vector vMove = new Vector(this.m_vEffectPosDiff);
         vMove.Mul(fS);
         Vector vLogicPos = new Vector(this.m_vLogicPos);
         vLogicPos.Add(vMove);
         this.SetLogicPos(vLogicPos);
         this.OnSizeAndPos();
      }
   }

   public void OnEffectAngleEnd() {
   }

   void SetEffectRolling(boolean bSet) {
      this.m_bRolling = bSet;
   }

   void DismissDataUpdate() {
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         wnd.DismissDataUpdate();
      }

      this.m_bWasDataUpdate = false;
   }

   void SetEffectPosParam(float fTolerance) {
      this.m_fEffectPosTolerance = fTolerance;
   }

   void SetEffectAlphaParam(float fTolerance) {
      this.m_fEffectAlphaTolerance = fTolerance;
   }

   public void Hide() {
      this.m_bVisible = false;
      if (!this.m_bEditState && !this.IsAnyChildEdited()) {
         this.ProcessMouse(false);
      }

      this.ProcessKb(false);
      this.ProcessJoy(false);
      if (this.m_cEditBorder != null && this.m_bEditState) {
         this.HideEditBorder();
      }

      super.Hide();
   }

   void SetEffectAngleParam(float fTolerance) {
      this.m_fEffectAngleTolerance = fTolerance;
   }

   void SetEffectHideParam(int nRollHideMode, float fEffectAlphaHideTime) {
      this.m_nRollHideMode = nRollHideMode;
      this.m_fEffectAlphaHideTime = fEffectAlphaHideTime;
   }

   float GetLogicPosX() {
      return this.m_vLogicPos.fX;
   }

   void OnMouseEnter(float fMouseX, float fMouseY) {
      if (this.m_bActive) {
         ;
      }
   }

   void InitBorder() {
      if (!this.m_bInitBorder) {
         this.m_bInitBorder = true;
         if (this.m_wndParent != null) {
            this.m_wndParent.AddChild(this.m_cEditBorder);
         } else if (this.GetModule() != null) {
            this.GetModule().AddSprite(this.m_cEditBorder);
         }

         this.m_cEditBorder.Hide();
      }
   }

   void HideEditBorder() {
      if (this.m_bInitBorder) {
         this.m_cEditBorder.Hide();
      }
   }

   void DisplayEditBorder() {
      if (this.m_cEditBorder != null && this.m_nEditTexture != -1) {
         if (!this.m_bInitBorder) {
            this.InitBorder();
         }

         this.m_cEditBorder.SetTexture(this.m_nEditTexture, new Rect(0.0F, 0.0F, 1.0F, 1.0F));
         Vector vWndPos = this.GetPos();
         Vector vWndSize = this.GetSize();
         Vector vBorderPos = new Vector(vWndPos.fX - this.m_fEditBorderWidth, vWndPos.fY - this.m_fEditBorderWidth, 0.0F);
         Vector vBorderSize = new Vector(vWndSize.fX + this.m_fEditBorderWidth * 2.0F, vWndSize.fY + this.m_fEditBorderWidth * 2.0F, 0.0F);
         this.m_cEditBorder.SetPos(vBorderPos);
         this.m_cEditBorder.SetSize(vBorderSize);
         this.m_cEditBorder.Show();
      }
   }

   public native void CallOnUIButton(UIButton var1);

   void OnButton(Button btnSender) {
   }

   void DestroyEditBorder() {
      if (this.m_cEditBorder != null) {
         if (this.m_nEditTexture != -1) {
            this.m_cEditBorder.ReleaseTexture(this.m_nEditTexture);
            this.m_nEditTexture = -1;
         }

         this.m_cEditBorder.DetachFromParent();
         this.m_cEditBorder.delete();
         this.m_cEditBorder = null;
      }
   }

   public void UpdateEffect() {
      float fTimeDiff = this.GetTime() - this.m_fLastEffectTime;
      if (!(fTimeDiff < this.m_fEffectGrain)) {
         if (this.m_bEffectPos) {
            this.OnEffectPos(fTimeDiff);
            this.CheckEffectPos();
         }

         if (this.m_bEffectSize) {
            this.OnEffectSize(fTimeDiff);
            this.CheckEffectSize();
         }

         if (this.m_bEffectAlpha) {
            GameObject.LogLine(" Update Effect Alpha ");
            this.OnEffectAlpha(fTimeDiff);
            this.CheckEffectAlpha();
         }

         if (this.m_bEffectAngle) {
            this.OnEffectAngle(fTimeDiff);
            this.CheckEffectAngle();
         }

         this.m_fLastEffectTime = this.GetTime();
      }
   }

   public void ShowWithEffect() {
      this.Show();
      if (this.m_bUnrolling || !(this.m_fEffectAlphaShowTime <= 0.0F)) {
         if (this.m_bUnrolling) {
            int cnt = this.m_vChildWindows.size();

            for (int i = 0; i < cnt; i++) {
               UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
               wnd.Hide();
            }

            Vector vDestSize = new Vector(this.m_vLogicSize);
            this.SetRealSize(new Vector(0.0F, 0.0F, 0.0F));
            this.m_bUnrollingState = true;
            GameObject.LogLine("ShowEffect in time " + this.m_fRollShowTime);
            this.SetEffectDestSize(vDestSize, this.m_fRollShowTime, this.m_nRollShowMode, true);
         }

         if (this.m_fEffectAlphaShowTime > 0.0F) {
            float m_fDestAlpha = this.m_fTextureAlpha;
            this.SetTextureAlpha(0.0F);
            this.SetEffectDestAlpha(m_fDestAlpha, this.m_fEffectAlphaShowTime);
         }
      }
   }

   boolean IsAnyChildEdited() {
      if (this.m_bEditState) {
         return true;
      }

      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         if (wnd.IsAnyChildEdited()) {
            return true;
         }
      }

      return false;
   }

   void LoadTexture(UITexture cTex) {
      if (cTex != null && cTex.m_sFileName != null) {
         if (cTex.m_nId != 0) {
            this.ReleaseTexture(cTex.m_nId);
         }

         cTex.m_nId = this.AddTexture(cTex.m_sFileName, true, true);
      }
   }

   void SetRealSize(Vector vSize) {
      if (!this.m_bParentSizingX) {
         this.m_vLogicSize.fX = vSize.fX / m_fDimX;
      } else {
         this.m_vLogicSize.fX = vSize.fX / this.m_vParentSize.fX;
      }

      if (!this.m_bParentSizingY) {
         this.m_vLogicSize.fY = vSize.fY / m_fDimY;
      } else {
         this.m_vLogicSize.fY = vSize.fY / this.m_vParentSize.fY;
      }

      super.SetSize(vSize);
   }

   void SetParentSize(Vector vSize) {
      this.m_vParentSize = vSize;
   }

   public void OnSizeAndPos() {
      this.SetPos(this.CalculatePos());
      this.SetSize(this.CalculateSize());
      if (this.m_i <= 0) {
         this.m_i++;
         this.OnSizeAndPos();
      }
   }

   void SetParentPos(Vector vPos) {
      this.m_vParentPos = vPos;
   }

   void UpdateFrameElemSizeAndPos(int nID) {
      Sprite sprite = this.m_FrameSprites[nID];
      Vector vSize = this.GetSize();
      int nFrameWidth = (int)this.m_vFrameCornerSize.fX;
      int nFrameHeight = (int)this.m_vFrameCornerSize.fY;
      switch (nID) {
         case 0:
            sprite.SetSize(new Vector(nFrameWidth, vSize.fY - nFrameHeight * 2, 0.0F));
            sprite.SetRelativePos(new Vector(vSize.fX - nFrameWidth, nFrameHeight, 0.0F));
            break;
         case 1:
            sprite.SetSize(new Vector(vSize.fX - nFrameWidth * 2, vSize.fY - nFrameHeight * 2, 0.0F));
            sprite.SetRelativePos(new Vector(nFrameWidth, nFrameHeight, 0.0F));
            break;
         case 2:
            sprite.SetSize(new Vector(nFrameWidth, vSize.fY - nFrameHeight * 2, 0.0F));
            sprite.SetRelativePos(new Vector(0.0F, nFrameHeight, 0.0F));
            break;
         case 3:
            sprite.SetSize(new Vector(nFrameWidth, nFrameHeight, 0.0F));
            sprite.SetRelativePos(new Vector(vSize.fX - nFrameWidth, vSize.fY - nFrameHeight, 0.0F));
            break;
         case 4:
            sprite.SetSize(new Vector(vSize.fX - nFrameWidth * 2, nFrameHeight, 0.0F));
            sprite.SetRelativePos(new Vector(nFrameWidth, vSize.fY - nFrameHeight, 0.0F));
            break;
         case 5:
            sprite.SetSize(new Vector(nFrameWidth, nFrameHeight, 0.0F));
            sprite.SetRelativePos(new Vector(0.0F, vSize.fY - nFrameHeight, 0.0F));
            break;
         case 6:
            sprite.SetSize(new Vector(vSize.fX - nFrameWidth * 2, nFrameHeight, 0.0F));
            sprite.SetRelativePos(new Vector(nFrameWidth, 0.0F, 0.0F));
            break;
         case 7:
            sprite.SetSize(new Vector(nFrameWidth, nFrameHeight, 0.0F));
            sprite.SetRelativePos(new Vector(0.0F, 0.0F, 0.0F));
            break;
         case 8:
            sprite.SetSize(new Vector(nFrameWidth, nFrameHeight, 0.0F));
            sprite.SetRelativePos(new Vector(vSize.fX - nFrameWidth, 0.0F, 0.0F));
      }
   }

   void UpdateLogicSizeAndPos(Vector vRealSize, Vector vRealPos) {
      this.UpdateParentPos();
      this.m_vLogicSize.fX = vRealSize.fX / m_fDimX;
      this.m_vLogicSize.fY = vRealSize.fY / m_fDimY;
      if (this.m_bParentPositionig) {
         float fFromParentBeginX = vRealPos.fX - this.m_vParentPos.fX;
         float fFromParentBeginY = vRealPos.fY - this.m_vParentPos.fY;
         this.m_vLogicPos.fX = fFromParentBeginX / this.m_vParentSize.fX;
         this.m_vLogicPos.fY = fFromParentBeginY / this.m_vParentSize.fY;
      } else {
         this.m_vLogicPos.fX = vRealPos.fX / m_fDimX;
         this.m_vLogicPos.fY = vRealPos.fY / m_fDimY;
      }
   }

   void CheckEffectAngle() {
      float fDiff = Math.abs(this.GetRotation() - this.m_fEffectDestAngle);
      if (fDiff < this.m_fEffectAngleTolerance) {
         this.SetRotation(this.m_fEffectDestAngle);
         this.m_bEffectAngle = false;
         this.OnEffectAngleEnd();
      }
   }

   Vector GetRealSize() {
      Vector vSize = new Vector(this.m_vLogicSize.fX * m_fDimX, this.m_vLogicSize.fY * m_fDimY, 0.0F);
      if (this.m_bParentSizingX) {
         vSize.fX = this.m_vLogicSize.fX * this.m_vParentSize.fX;
      }

      if (this.m_bParentSizingY) {
         vSize.fY = this.m_vLogicSize.fY * this.m_vParentSize.fY;
      }

      return vSize;
   }

   void SetData(Object cData) {
      this.m_cData = cData;
   }

   void AddToInterface(java.util.Vector vElems) {
      vElems.addElement(this);
      this.ActivateOnModule();
      int cnt = this.m_vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         UIWindow wnd = (UIWindow)this.m_vChildWindows.elementAt(i);
         this.AddMember(wnd);
         wnd.AddToInterface(vElems);
      }
   }

   void FittPosToSize(Vector vOldSize, boolean bInitPos) {
      Vector vNewSize = this.GetRealSize();
      float fSizeDiffX = vNewSize.fX - vOldSize.fX;
      float fSizeDiffY = vNewSize.fY - vOldSize.fY;
      Vector vNewPos = null;
      switch (this.m_nReferPoint) {
         case -1:
         case 0:
         case 2:
         case 4:
         case 6:
         case 7:
         default:
            break;
         case 1:
            if (bInitPos) {
               vNewPos = new Vector(this.GetRealX() + fSizeDiffX / 2.0F, this.GetRealY() + fSizeDiffY / 2.0F, 0.0F);
            } else {
               vNewPos = new Vector(this.GetRealX() - fSizeDiffX / 2.0F, this.GetRealY() - fSizeDiffY / 2.0F, 0.0F);
            }

            this.SetRealPos(vNewPos);
            break;
         case 3:
            if (bInitPos) {
               vNewPos = new Vector(this.GetRealX() + fSizeDiffX, this.GetRealY() + fSizeDiffY, 0.0F);
            } else {
               vNewPos = new Vector(this.GetRealX() - fSizeDiffX, this.GetRealY() - fSizeDiffY, 0.0F);
            }

            this.SetRealPos(vNewPos);
            break;
         case 5:
            if (bInitPos) {
               vNewPos = new Vector(this.GetRealX(), this.GetRealY() + fSizeDiffY, 0.0F);
            } else {
               vNewPos = new Vector(this.GetRealX(), this.GetRealY() - fSizeDiffY, 0.0F);
            }

            this.SetRealPos(vNewPos);
            break;
         case 8:
            if (bInitPos) {
               vNewPos = new Vector(this.GetRealX() + fSizeDiffX, this.GetRealY(), 0.0F);
            } else {
               vNewPos = new Vector(this.GetRealX() - fSizeDiffX, this.GetRealY(), 0.0F);
            }

            this.SetRealPos(vNewPos);
      }
   }

   public void Show() {
      this.m_bVisible = true;
      if (this.m_cEditBorder != null && this.m_bEditState) {
         this.m_cEditBorder.Show();
      }

      if (!this.m_bEditState && !this.IsAnyChildEdited()) {
         this.ProcessMouse(this.m_bProcessingMouse);
      }

      this.ProcessKb(this.m_bProcessingKb);
      this.ProcessJoy(this.m_bProcessingJoy);
      this.SetAlpha(this.m_fTextureAlpha);
      super.Show();
   }

   void UpdateFrameSizes() {
      for (int i = 0; i < _FRAME_ELEMS; i++) {
         this.UpdateFrameElemSizeAndPos(i);
      }
   }

   public class EditMoveState extends State {
      Vector vMousePosOnEnter;
      Vector vPosOnEnter;

      void OnLBDownOut(float fMouseX, float fMouseY) {
         SetEditState();
      }

      void OnMouseMoveOut(float fMouseX, float fMouseY, int iButtonsFlags) {
         this.OnMouseMove(fMouseX, fMouseY, iButtonsFlags);
      }

      public EditMoveState() {
         
         this.vMousePosOnEnter = null;
         this.vPosOnEnter = null;
      }

      void OnLBUp(float fMouseX, float fMouseY) {
         ConfirmEdit();
         CallMethodIn("SetEditState", 0.0F);
      }

      void OnMouseLeave(float fMouseX, float fMouseY) {
      }

      public void OnEnter() {
         this.vPosOnEnter = GetPos();
         this.vMousePosOnEnter = m_currCursor.GetPos();
         m_currCursor
            .DisplayToolTip(
               "S:("
                  + (int)GetSize().fX
                  + ","
                  + (int)GetSize().fY
                  + ") P:("
                  + (int)GetPos().fX
                  + ","
                  + (int)GetPos().fY
                  + ")"
            );
      }

      void OnLBDown(float fMouseX, float fMouseY) {
         SetState("EditState");
      }

      void OnMouseEnter(float fMouseX, float fMouseY) {
      }

      void OnLBUpOut(float fMouseX, float fMouseY) {
         ConfirmEdit();
         CallMethodIn("SetEditState", 0.0F);
      }

      void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
         float fMouseDiffX = this.vMousePosOnEnter.fX - fMouseX;
         float fMouseDiffY = this.vMousePosOnEnter.fY - fMouseY;
         SetPos(new Vector(this.vPosOnEnter.fX - fMouseDiffX, this.vPosOnEnter.fY - fMouseDiffY, 0.0F));
         m_currCursor
            .DisplayToolTip(
               "S:("
                  + (int)GetSize().fX
                  + ","
                  + (int)GetSize().fY
                  + ") P:("
                  + (int)GetPos().fX
                  + ","
                  + (int)GetPos().fY
                  + ")"
            );
      }
   }

   public class EditResizeState extends State {
      Vector vSizeOnEnter;
      Vector vMousePosOnEnter;
      Vector vPosOnEnter;

      void OnLBDownOut(float fMouseX, float fMouseY) {
         SetEditState();
      }

      void OnMouseMoveOut(float fMouseX, float fMouseY, int iButtonsFlags) {
         this.OnMouseMove(fMouseX, fMouseY, iButtonsFlags);
      }

      public EditResizeState() {
         
         this.vSizeOnEnter = null;
         this.vMousePosOnEnter = null;
         this.vPosOnEnter = null;
      }

      void OnLBUp(float fMouseX, float fMouseY) {
         ConfirmEdit();
         CallMethodIn("SetEditState", 0.0F);
      }

      void OnMouseLeave(float fMouseX, float fMouseY) {
      }

      public void OnEnter() {
         this.vSizeOnEnter = GetSize();
         this.vPosOnEnter = GetPos();
         this.vMousePosOnEnter = m_currCursor.GetPos();
         m_currCursor
            .DisplayToolTip(
               "S:(" + (int)this.vSizeOnEnter.fX + "," + (int)this.vSizeOnEnter.fY + ") P:(" + (int)this.vPosOnEnter.fX + "," + (int)this.vPosOnEnter.fY + ")"
            );
      }

      void OnLBDown(float fMouseX, float fMouseY) {
         SetEditState();
      }

      void OnMouseEnter(float fMouseX, float fMouseY) {
      }

      void OnLBUpOut(float fMouseX, float fMouseY) {
         ConfirmEdit();
         CallMethodIn("SetEditState", 0.0F);
      }

      void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
         float fMouseDiffX = this.vMousePosOnEnter.fX - fMouseX;
         float fMouseDiffY = this.vMousePosOnEnter.fY - fMouseY;
         float fNewSizeX = this.vSizeOnEnter.fX;
         float fNewSizeY = this.vSizeOnEnter.fY;
         float fPosDeltaX = 0.0F;
         float fPosDeltaY = 0.0F;
         switch (m_nResizeEdge) {
            case 0:
               fNewSizeX += fMouseDiffX;
               fPosDeltaX -= fMouseDiffX;
               break;
            case 1:
               fNewSizeX -= fMouseDiffX;
               break;
            case 2:
               fNewSizeY += fMouseDiffY;
               fPosDeltaY -= fMouseDiffY;
               break;
            case 3:
               fNewSizeY -= fMouseDiffY;
         }

         SetSize(new Vector(fNewSizeX, fNewSizeY, 0.0F));
         SetPos(new Vector(this.vPosOnEnter.fX + fPosDeltaX, this.vPosOnEnter.fY + fPosDeltaY, 0.0F));
         m_currCursor
            .DisplayToolTip(
               "S:("
                  + (int)GetSize().fX
                  + ","
                  + (int)GetSize().fY
                  + ") P:("
                  + (int)GetPos().fX
                  + ","
                  + (int)GetPos().fY
                  + ")"
            );
      }
   }

   public class EditState extends State {
      boolean bIsInnerFlag;
      boolean bLBDown;

      boolean IsCursorInner() {
         Vector vCursorPos = m_currCursor.GetPos();
         Vector vWndPos = GetPos();
         Vector vWndSize = GetSize();
         float fInnerTop = vWndPos.fY + m_fEditBorderSens;
         float fInnerBottom = vWndPos.fY + vWndSize.fY - m_fEditBorderSens;
         float fInnerLeft = vWndPos.fX + m_fEditBorderSens;
         float fInnerRight = vWndPos.fX + vWndSize.fX - m_fEditBorderSens;
         m_nResizeEdge = -1;
         if (vCursorPos.fY < fInnerTop) {
            m_nResizeEdge = 2;
         } else if (vCursorPos.fY > fInnerBottom) {
            m_nResizeEdge = 3;
         } else if (vCursorPos.fX < fInnerLeft) {
            m_nResizeEdge = 0;
         } else if (vCursorPos.fX > fInnerRight) {
            m_nResizeEdge = 1;
         }

         return vCursorPos.fY > fInnerTop && vCursorPos.fY < fInnerBottom && vCursorPos.fX > fInnerLeft && vCursorPos.fX < fInnerRight;
      }

      public EditState() {
         
         this.bIsInnerFlag = false;
         this.bLBDown = false;
      }

      void OnLBUp(float fMouseX, float fMouseY) {
         this.bLBDown = false;
      }

      void OnMouseLeave(float fMouseX, float fMouseY) {
         if (m_currCursor != null) {
            SetCursor(m_sCursorOutsideEditTex);
            this.bIsInnerFlag = false;
            m_nEditMode = 0;
            this.bLBDown = false;
         }
      }

      public void OnEnter() {
         m_bEditState = true;
         EditUpdated();
         ShowEditBorder();
         SetEditMouseProcess();
         int cnt = m_vChildWindows.size();

         for (int i = 0; i < cnt; i++) {
            UIWindow wnd = (UIWindow)m_vChildWindows.elementAt(i);
            wnd.SetActive(false);
         }

         if (m_currCursor != null) {
               m_currCursor
               .InitToolTip(GetModule(), "data/interface/er_t_blue.png", new Rect(0.0F, 0.0F, 1.0F, 1.0F), "MSSansSerif12", 0.5F, 0.5F, 0.5F, 1.0F);
            m_currCursor.DisplayToolTip("");
            if (m_sCursorTex == null) {
               m_currCursor.Show();
            }

            if (HitTest(m_currCursor.GetPos())) {
               if (this.IsCursorInner()) {
                  m_sEditCursorTex = m_sCursorMoveTex;
               } else {
                  m_sEditCursorTex = m_sCursorSizeTex;
               }
            } else {
               m_sEditCursorTex = m_sCursorOutsideEditTex;
            }

            SetCursor(m_sEditCursorTex);
         }
      }

      void OnLBDown(float fMouseX, float fMouseY) {
         this.bLBDown = true;
         if (m_nEditMode == 1) {
            SetState("EditResizeState");
         }

         if (m_nEditMode == 2) {
            SetState("EditMoveState");
         }
      }

      void OnMouseEnter(float fMouseX, float fMouseY) {
         m_sEditCursorTex = m_sCursorSizeTex;
         SetCursor(m_sEditCursorTex);
         m_nEditMode = 1;
         this.bIsInnerFlag = false;
      }

      void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
         boolean bIsInner = this.IsCursorInner();
         if (!this.bLBDown) {
            if (bIsInner && !this.bIsInnerFlag) {
               m_sEditCursorTex = m_sCursorMoveTex;
               SetCursor(m_sEditCursorTex);
               this.bIsInnerFlag = true;
               m_nEditMode = 2;
            }

            if (!bIsInner && this.bIsInnerFlag) {
               m_sEditCursorTex = m_sCursorSizeTex;
               SetCursor(m_sEditCursorTex);
               this.bIsInnerFlag = false;
               m_nEditMode = 1;
            }
         }
      }
   }

   public class NoEditState extends State {
      public NoEditState() {
         
      }

      public void OnEnter() {
         int cnt = m_vChildWindows.size();

         for (int i = 0; i < cnt; i++) {
            UIWindow wnd = (UIWindow)m_vChildWindows.elementAt(i);
            wnd.SetActive(true);
         }

         if (m_currCursor != null) {
            if (HitTest(m_currCursor.GetPos())) {
               if (m_bRenderBlocking) {
                  GameObject.BlockGameRendering();
               }

               if (m_bRenderBlocking) {
                  GameObject.UnblockGameRendering();
               }
            }

            if (m_sEditCursorTex != null) {
               m_sEditCursorTex = null;
            }

            if (m_sCursorTex != null) {
               SetCursor(m_sCursorTex);
            } else {
               m_currCursor.ClearTexture();
               m_currCursor.Hide();
            }
         }

         m_bEditState = false;
         HideEditBorder();
      }
   }
}
