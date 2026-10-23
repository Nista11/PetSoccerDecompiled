public class HudField extends UIWindow {
   float m_fNoBallAlpha = 0.75F;
   UIWindow cHorizontal = null;
   UIWindow cVertical = null;
   UIWindow cPointGreen = null;
   UIWindow cPointRed = null;
   UIWindow cPointBall = null;
   static final int _MODE_HORIZONTAL = 0;
   static final int _MODE_VERTICAL = 1;
   int m_nMode = 0;
   boolean m_bActive = true;
   Vector vPointPos = new Vector();
   Vector vPointPosDelta = new Vector(-2.0F, -2.0F, 0.0F);
   Vector vPointPosFocusDelta = new Vector(-3.0F, -3.0F, 0.0F);
   Vector vMapSize = null;
   Vector vFocusSize = new Vector(7.0F, 7.0F, 0.0F);
   Vector vNormalSize = new Vector(5.0F, 5.0F, 0.0F);

   void UpdateFBPosition(FootBaller cFB) {
      if (this.m_bActive) {
         if (cFB.m_cMapPoint == null) {
            int nTeam = 0;
            if (CoreLogic.m_bChampionships) {
               if (Match.m_cMatchData.IsPlayerHost()) {
                  nTeam = cFB.m_nTeam;
               } else {
                  nTeam = cFB.m_nTeam == 0 ? 1 : 0;
               }
            } else {
               nTeam = cFB.m_nTeam;
            }

            cFB.m_cMapPoint = this.CreateMapPoint(nTeam);
            cFB.m_cMapPoint.Show();
         }

         Vector vFBPos = cFB.GetPositionLogVolatile();
         if (this.m_nMode == 0) {
            if (cFB.m_cMapPoint.m_wndParent != this.cHorizontal) {
               this.cHorizontal.AddChild(cFB.m_cMapPoint);
               cFB.m_cMapPoint.Show();
               this.vMapSize = this.cHorizontal.GetSize();
            }

            this.vPointPos.fX = vFBPos.fZ * this.vMapSize.fX / GameField.GetEndLinePos();
            this.vPointPos.fY = this.vMapSize.fY - vFBPos.fX * this.vMapSize.fY / GameField.GetLineOutTopPos();
         } else if (SoccerModule.m_cMatch.m_nPlayer1Team == 0) {
            if (cFB.m_cMapPoint.m_wndParent != this.cVertical) {
               this.cVertical.AddChild(cFB.m_cMapPoint);
               cFB.m_cMapPoint.Show();
               this.vMapSize = this.cVertical.GetSize();
            }

            this.vPointPos.fX = this.vMapSize.fX - vFBPos.fX * this.vMapSize.fX / GameField.GetLineOutTopPos();
            this.vPointPos.fY = this.vMapSize.fY - vFBPos.fZ * this.vMapSize.fY / GameField.GetEndLinePos();
         } else {
            if (cFB.m_cMapPoint.m_wndParent != this.cVertical) {
               this.cVertical.AddChild(cFB.m_cMapPoint);
               cFB.m_cMapPoint.Show();
               this.vMapSize = this.cVertical.GetSize();
            }

            this.vPointPos.fX = vFBPos.fX * this.vMapSize.fX / GameField.GetLineOutTopPos();
            this.vPointPos.fY = vFBPos.fZ * this.vMapSize.fY / GameField.GetEndLinePos();
         }

         if (cFB.bInputFocus) {
            cFB.m_cMapPoint.SetSize(this.vFocusSize);
            cFB.m_cMapPoint.SetAlphaForAll(1.0F);
            this.vPointPos.Add(this.vPointPosFocusDelta);
         } else {
            cFB.m_cMapPoint.SetSize(this.vNormalSize);
            cFB.m_cMapPoint.SetAlphaForAll(this.m_fNoBallAlpha);
            this.vPointPos.Add(this.vPointPosDelta);
         }

         cFB.m_cMapPoint.SetRelativePos(this.vPointPos);
      }
   }

   void UpdateBallPosition(Ball cBall) {
      if (this.m_bActive) {
         Vector vBallPos = cBall.GetPositionLogVolatile();
         if (this.m_nMode == 0) {
            if (this.cPointBall.m_wndParent != this.cHorizontal) {
               this.cHorizontal.AddChild(this.cPointBall);
               this.cPointBall.Show();
               this.vMapSize = this.cHorizontal.GetSize();
            }

            this.vPointPos.fX = vBallPos.fZ * this.vMapSize.fX / GameField.GetEndLinePos();
            this.vPointPos.fY = this.vMapSize.fY - vBallPos.fX * this.vMapSize.fY / GameField.GetLineOutTopPos();
         } else if (SoccerModule.m_cMatch.m_nPlayer1Team == 0) {
            if (this.cPointBall.m_wndParent != this.cVertical) {
               this.cVertical.AddChild(this.cPointBall);
               this.cPointBall.Show();
               this.vMapSize = this.cVertical.GetSize();
            }

            this.vPointPos.fX = this.vMapSize.fX - vBallPos.fX * this.vMapSize.fX / GameField.GetLineOutTopPos();
            this.vPointPos.fY = this.vMapSize.fY - vBallPos.fZ * this.vMapSize.fY / GameField.GetEndLinePos();
         } else {
            if (this.cPointBall.m_wndParent != this.cVertical) {
               this.cVertical.AddChild(this.cPointBall);
               this.cPointBall.Show();
               this.vMapSize = this.cVertical.GetSize();
            }

            this.vPointPos.fX = vBallPos.fX * this.vMapSize.fX / GameField.GetLineOutTopPos();
            this.vPointPos.fY = vBallPos.fZ * this.vMapSize.fY / GameField.GetEndLinePos();
         }

         this.vPointPos.Add(this.vPointPosDelta);
         this.cPointBall.SetRelativePos(this.vPointPos);
      }
   }

   void ChangeMode(int nMode) {
      this.m_nMode = nMode;
      switch (nMode) {
         case 0:
            this.cVertical.Hide();
            this.cHorizontal.Show();
            break;
         case 1:
            this.cVertical.Show();
            this.cHorizontal.Hide();
      }
   }

   UIWindow CreateMapPoint(int nTeam) {
      UIWindow cNewPoint = null;
      cNewPoint = (UIWindow)this.CreateObject("UIWindow");
      cNewPoint.m_sId = "kupa";
      if (nTeam == 0) {
         cNewPoint.Copy(cNewPoint, this.cPointGreen);
      } else {
         cNewPoint.Copy(cNewPoint, this.cPointRed);
      }

      cNewPoint.Show();
      cNewPoint.SetSize(this.vNormalSize);
      return cNewPoint;
   }

   void Init() {
      this.cHorizontal = this.GetElem("ID_FIELD_HORIZ");
      this.cVertical = this.GetElem("ID_FIELD_VERT");
      this.cPointGreen = this.GetElem("ID_POINT_GREEN");
      this.cPointRed = this.GetElem("ID_POINT_RED");
      this.cPointBall = this.GetElem("ID_POINT_BALL");
      this.m_bActive = CoreLogic.GetPlayer().m_bFieldMapOn;
      if (this.m_bActive) {
         this.ChangeMode(this.m_nMode);
      } else {
         this.cHorizontal.Hide();
         this.cVertical.Hide();
      }
   }

   public void delete() {
      this.cHorizontal = null;
      this.cVertical = null;
      this.cPointBall = null;
      this.cPointGreen = null;
      this.cPointRed = null;
      this.cVertical = null;
      super.delete();
   }

   void OnChangeCameraMode(int nMode) {
      if (this.m_bActive) {
         int nNewMode = -1;
         switch (nMode) {
            case 0:
            case 1:
               nNewMode = 0;
               break;
            case 2:
            case 3:
               nNewMode = 1;
         }

         if (nNewMode != this.m_nMode) {
            this.ChangeMode(nNewMode);
         }
      }
   }
}
