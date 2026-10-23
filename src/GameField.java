public class GameField {
   static final int _CORNER_TOPLEFT = 0;
   static final int _CORNER_TOPRIGHT = 1;
   static final int _CORNER_BOTTOMLEFT = 2;
   static final int _CORNER_BOTTOMRIGHT = 3;
   static final int _ZONE_DEFENSE = 0;
   static final int _ZONE_CENTER = 1;
   static final int _ZONE_ATTACK = 2;
   static final int _ZONE_OUT_LEFT = 3;
   static final int _ZONE_OUT_RIGHT = 4;
   static final int _ZONE_OUT_TOP = 5;
   static final int _ZONE_OUT_BOTTOM = 6;
   static Vector _DIR_N = null;
   static Vector _DIR_NW = null;
   static Vector _DIR_NE = null;
   static Vector _DIR_E = null;
   static Vector _DIR_S = null;
   static Vector _DIR_SW = null;
   static Vector _DIR_SE = null;
   static Vector _DIR_W = null;
   static final int _CDIR_N = 0;
   static final int _CDIR_NE = 1;
   static final int _CDIR_E = 2;
   static final int _CDIR_SE = 3;
   static final int _CDIR_S = 4;
   static final int _CDIR_SW = 5;
   static final int _CDIR_W = 6;
   static final int _CDIR_NW = 7;
   static int m_nCDirOffset = 0;
   static Vector[] m_tControlDirs = new Vector[8];
   static final int _CDIR_OFFSET_HORIZ = 0;
   static final int _CDIR_OFFSET_VERT_LEFT = 2;
   static final int _CDIR_OFFSET_VERT_RIGHT = 6;
   static FieldCenter cCenter = null;
   static FieldCorner[] cCornersTab = new FieldCorner[4];
   static FieldGate cGateLeft = null;
   static FieldGate cGateRight = null;
   static Ball m_cBall = null;
   static SelectionDest m_cDestMark = null;
   static Vector m_vDestPosition = null;
   FootBaller m_cInputFBaller = null;
   java.util.Vector m_vStaticReplayCamerasLeft = null;
   java.util.Vector m_vStaticReplayCamerasRight = null;
   static float m_fGateWidth = 0.0F;
   static float m_fGateHeight = 0.0F;
   static final int _TEAM_LEFT = 0;
   static final int _TEAM_RIGHT = 1;
   int nCurTeamLeftSpawnPoint = 0;
   int nCurTeamRightSpawnPoint = 0;
   static SpawnPointsManager m_cSPManager = new SpawnPointsManager();
   String sTeamNameLeft = null;
   String sTeamNameRight = null;
   static TeamOrderCenter cOrderCenterLeft = null;
   static TeamOrderCenter cOrderCenterRight = null;
   static java.util.Vector m_vWatchers = new java.util.Vector();
   static Vector vFieldLogicalStart = new Vector();
   SoccerModule cModule = null;
   static float fLineDefenseTeamLeft;
   static float fLineAttackTeamLeft;
   static float fLineDefenseTeamRight;
   static float fLineAttackTeamRight;
   static float fLineEnd;
   static float fLineOutTop = 0.0F;
   static float fLineOutBottom = 0.0F;
   static float m_fDiagonalLength = 0.0F;
   static float m_fDistToDest = 0.0F;
   static SpawnPoint m_cRefereeSpawnPoint = null;
   static SpawnPoint m_cRefereeSpawnPointStart = null;
   static SpawnPoint m_cRefereeSpawnPointPresentation = null;

   static Vector FieldToWorld(Vector vFieldPos) {
      Vector vRes = new Vector();
      vRes.fX = vFieldPos.fX + vFieldLogicalStart.fX;
      vRes.fZ = vFieldPos.fZ + vFieldLogicalStart.fZ;
      if (SoccerGame.activeLevelModule == null) {
         GameObject.LogD("ERROR brak aktywnego modulu");
      }

      vRes.fY = SoccerGame.activeLevelModule.TerrainHeight(vRes.fX, vRes.fZ);
      return vRes;
   }

   static Vector WorldToField(Vector vWorldPos) {
      Vector vRes = new Vector();
      vRes.fX = vWorldPos.fX - vFieldLogicalStart.fX;
      vRes.fY = 0.0F;
      vRes.fZ = vWorldPos.fZ - vFieldLogicalStart.fZ;
      return vRes;
   }

   void InitLines() {
      if (this.cModule == null) {
         GameObject.CrashLog("[GameField.InitLines] nie ma modulu");
      } else {
         LineLoader lineloader = this.cModule.cLineLoader;
         if (lineloader == null) {
            GameObject.CrashLog("[GameField.InitLines] w module nie ma LineLoadera");
         } else {
            Vector vDefLinePt = lineloader.GetLine(0).GetPoint(0).vPos;
            Vector vAttLinePt = lineloader.GetLine(2).GetPoint(0).vPos;
            fLineDefenseTeamLeft = WorldToField(vDefLinePt).fZ;
            fLineAttackTeamLeft = WorldToField(vAttLinePt).fZ;
            if (fLineDefenseTeamLeft > fLineAttackTeamLeft) {
               GameObject.CrashLog("[GameField.InitLines] linie sa odwrocone");
               float fTemp = fLineDefenseTeamLeft;
               fLineDefenseTeamLeft = fLineAttackTeamLeft;
               fLineAttackTeamLeft = fTemp;
            }

            fLineDefenseTeamRight = fLineAttackTeamLeft;
            fLineAttackTeamRight = fLineDefenseTeamLeft;
            fLineOutTop = cCornersTab[0].GetPositionLog().fX;
            fLineOutBottom = 0.0F;
            m_fDiagonalLength = cCornersTab[2].GetPosition().Distance(cCornersTab[1].GetPosition());
         }
      }
   }

   static void SetControlDirsOrientation(int nCameraMode, int nTeam) {
      switch (nCameraMode) {
         case 0:
         case 1:
            m_nCDirOffset = 0;
            break;
         case 2:
         case 3:
            if (nTeam == 0) {
               m_nCDirOffset = 2;
            } else {
               m_nCDirOffset = 6;
            }
      }
   }

   void GetNextSpawnPoint(int nTeam, SpawnPoint[] tPoints) {
      if (nTeam == 0) {
         SpawnPointsManager.GetSpawnPoints(nTeam, this.nCurTeamLeftSpawnPoint, tPoints);
         this.nCurTeamLeftSpawnPoint++;
      } else {
         SpawnPointsManager.GetSpawnPoints(nTeam, this.nCurTeamRightSpawnPoint, tPoints);
         this.nCurTeamRightSpawnPoint++;
      }
   }

   GameField() {
      m_vDestPosition = new Vector();
   }

   static Vector FieldToWorldSet(Vector vFieldPos) {
      vFieldPos.fX = vFieldPos.fX + vFieldLogicalStart.fX;
      vFieldPos.fZ = vFieldPos.fZ + vFieldLogicalStart.fZ;
      if (SoccerGame.activeLevelModule == null) {
         GameObject.LogD("ERROR brak aktywnego modulu");
      }

      vFieldPos.fY = SoccerGame.activeLevelModule.TerrainHeight(vFieldPos.fX, vFieldPos.fZ);
      return vFieldPos;
   }

   static Vector WorldToFieldSet(Vector vWorldPos) {
      vWorldPos.fX = vWorldPos.fX - vFieldLogicalStart.fX;
      vWorldPos.fY = 0.0F;
      vWorldPos.fZ = vWorldPos.fZ - vFieldLogicalStart.fZ;
      return vWorldPos;
   }

   static int GetZoneForPoint(Vector vPoint, int nTeam) {
      if (vPoint.fZ <= vFieldLogicalStart.fZ) {
         return 3;
      }

      if (vPoint.fZ >= vFieldLogicalStart.fZ + fLineEnd) {
         return 4;
      }

      if (nTeam == 0) {
         if (vPoint.fZ < vFieldLogicalStart.fZ + GetDefenseLinePos(nTeam)) {
            return 0;
         }

         if (vPoint.fZ < vFieldLogicalStart.fZ + GetAttackLinePos(nTeam)) {
            return 1;
         }

         if (vPoint.fZ < vFieldLogicalStart.fZ + GetEndLinePos()) {
            return 2;
         }
      } else {
         if (vPoint.fZ > vFieldLogicalStart.fZ + GetDefenseLinePos(nTeam)) {
            return 0;
         }

         if (vPoint.fZ > vFieldLogicalStart.fZ + GetAttackLinePos(nTeam)) {
            return 1;
         }

         if (vPoint.fZ > vFieldLogicalStart.fZ) {
            return 2;
         }
      }

      return -1;
   }

   static float GetAttackLinePos(int nTeam) {
      return nTeam == 0 ? fLineAttackTeamLeft : fLineAttackTeamRight;
   }

   void InitStaticReplayCameras() {
      this.m_vStaticReplayCamerasLeft = new java.util.Vector();
      this.m_vStaticReplayCamerasRight = new java.util.Vector();
      GameObject[] cameras = GameObject.GetObjectsFromClass("CameraDummy");

      for (int i = 0; i < cameras.length; i++) {
         if (cameras[i] instanceof CameraDummyLeft) {
            this.m_vStaticReplayCamerasLeft.addElement(cameras[i]);
         }

         if (cameras[i] instanceof CameraDummyRight) {
            this.m_vStaticReplayCamerasRight.addElement(cameras[i]);
         }
      }

      CameraDummy cam = (CameraDummy)this.cModule.CreateObject("CameraDummyLeft");
      Vector vPos = null;
      Vector vLeftGatePos = cGateLeft.GetPositionVectorVolatile();
      vPos = cCornersTab[2].GetPositionVectorVolatile();
      vPos.fY += 300.0F;
      vPos.fX = vPos.fX + (vLeftGatePos.fX - vPos.fX) * 0.6666667F;
      cam.SetPosition(vPos);
      this.m_vStaticReplayCamerasLeft.addElement(cam);
      cam = (CameraDummy)this.cModule.CreateObject("CameraDummyLeft");
      vPos = cCornersTab[0].GetPositionVectorVolatile();
      vPos.fY += 300.0F;
      vPos.fX = vPos.fX - (vPos.fX - vLeftGatePos.fX) * 0.6666667F;
      cam.SetPosition(vPos);
      this.m_vStaticReplayCamerasLeft.addElement(cam);
      cam = (CameraDummy)this.cModule.CreateObject("CameraDummyLeft");
      vPos = vLeftGatePos;
      vPos.fY += 500.0F;
      vPos.fZ -= 300.0F;
      cam.SetPosition(vPos);
      this.m_vStaticReplayCamerasLeft.addElement(cam);
      cam = (CameraDummy)this.cModule.CreateObject("CameraDummyLeft");
      vPos = new Vector(0.0F, 300.0F, 400.0F);
      cam.SetDynamicPos(vPos);
      this.m_vStaticReplayCamerasLeft.addElement(cam);
      cam = (CameraDummy)this.cModule.CreateObject("CameraDummyLeft");
      vPos = new Vector(-250.0F, 300.0F, 300.0F);
      cam.SetDynamicPos(vPos);
      this.m_vStaticReplayCamerasLeft.addElement(cam);
      cam = (CameraDummy)this.cModule.CreateObject("CameraDummyLeft");
      vPos = new Vector(250.0F, 300.0F, 300.0F);
      cam.SetDynamicPos(vPos);
      this.m_vStaticReplayCamerasLeft.addElement(cam);
      Vector vRightGatePos = cGateRight.GetPositionVectorVolatile();
      cam = (CameraDummy)this.cModule.CreateObject("CameraDummyRight");
      vPos = cCornersTab[3].GetPositionVectorVolatile();
      vPos.fY += 300.0F;
      vPos.fX = vPos.fX + (vRightGatePos.fX - vPos.fX) * 0.6666667F;
      cam.SetPosition(vPos);
      this.m_vStaticReplayCamerasRight.addElement(cam);
      cam = (CameraDummy)this.cModule.CreateObject("CameraDummyRight");
      vPos = cCornersTab[1].GetPositionVectorVolatile();
      vPos.fY += 300.0F;
      vPos.fX = vPos.fX - (vPos.fX - vRightGatePos.fX) * 0.6666667F;
      cam.SetPosition(vPos);
      this.m_vStaticReplayCamerasRight.addElement(cam);
      cam = (CameraDummy)this.cModule.CreateObject("CameraDummyRight");
      vPos = vRightGatePos;
      vPos.fY += 500.0F;
      vPos.fZ += 300.0F;
      cam.SetPosition(vPos);
      this.m_vStaticReplayCamerasRight.addElement(cam);
      cam = (CameraDummy)this.cModule.CreateObject("CameraDummyRight");
      vPos = new Vector(0.0F, 300.0F, -400.0F);
      cam.SetDynamicPos(vPos);
      this.m_vStaticReplayCamerasRight.addElement(cam);
      cam = (CameraDummy)this.cModule.CreateObject("CameraDummyRight");
      vPos = new Vector(250.0F, 300.0F, -300.0F);
      cam.SetDynamicPos(vPos);
      this.m_vStaticReplayCamerasRight.addElement(cam);
      cam = (CameraDummy)this.cModule.CreateObject("CameraDummyRight");
      vPos = new Vector(-250.0F, 300.0F, -300.0F);
      cam.SetDynamicPos(vPos);
      this.m_vStaticReplayCamerasRight.addElement(cam);
   }

   void SetInputFocusTo(int nTeam, int nFBaller) {
      FootBaller cFBaller = SoccerModule.m_cMatch.m_teams[nTeam].GetFootBaller(nFBaller);
      if (this.m_cInputFBaller != cFBaller) {
         this.m_cInputFBaller = cFBaller;
         if (cFBaller != null) {
         }
      }
   }

   void Reset() {
      cCenter = null;
      cGateLeft = null;
      cGateRight = null;
      this.cModule = null;
      cOrderCenterLeft = null;
      cOrderCenterRight = null;
      m_nCDirOffset = 0;
      vFieldLogicalStart = new Vector();
      m_fGateHeight = 0.0F;
      m_fGateWidth = 0.0F;
      m_vDestPosition = null;
      m_cBall = null;
      SpawnPointsManager.Reset();
      m_cRefereeSpawnPoint = null;
      m_cRefereeSpawnPointStart = null;
      m_cRefereeSpawnPointPresentation = null;
      m_cDestMark = null;
      this.m_cInputFBaller = null;

      for (int i = 0; i < cCornersTab.length; i++) {
         cCornersTab[i] = null;
      }

      if (m_vWatchers != null) {
         m_vWatchers.removeAllElements();
      }

      if (this.m_vStaticReplayCamerasLeft != null) {
         this.m_vStaticReplayCamerasLeft.removeAllElements();
      }

      if (this.m_vStaticReplayCamerasRight != null) {
         this.m_vStaticReplayCamerasRight.removeAllElements();
      }
   }

   static float GetDiagonalLength() {
      return m_fDiagonalLength;
   }

   static void SetDestPos(Vector vDestPosition, boolean bLight) {
      if (bLight) {
         m_cDestMark.Show();
         m_cDestMark.SetPosition(vDestPosition);
      }

      m_vDestPosition = new Vector(vDestPosition);
      m_vDestPosition.fY = m_cBall.TerrainHeight(m_vDestPosition.fX, m_vDestPosition.fZ);
   }

   CameraDummy GetRandomStaticReplayCamera(int nSide) {
      if (nSide == 0) {
         int nIndex = SoccerGame.GetRandom(0, this.m_vStaticReplayCamerasLeft.size() - 1);
         return (CameraDummy)this.m_vStaticReplayCamerasLeft.elementAt(nIndex);
      } else {
         int nIndex = SoccerGame.GetRandom(0, this.m_vStaticReplayCamerasRight.size() - 1);
         return (CameraDummy)this.m_vStaticReplayCamerasRight.elementAt(nIndex);
      }
   }

   static float GetLineOutBottomPos() {
      return fLineOutBottom;
   }

   static java.util.Vector GetWatchers() {
      return m_vWatchers;
   }

   static Vector GetDestPos() {
      return m_vDestPosition;
   }

   static float GetEndLinePos() {
      return fLineEnd;
   }

   static float GetLineOutTopPos() {
      return fLineOutTop;
   }

   static boolean IsPointOutsideGates(Vector vPoint) {
      return GetZoneForPoint(vPoint, 0) == 3 || GetZoneForPoint(vPoint, 0) == 4;
   }

   static void InitDestMark(SoccerModule cModule) {
      m_cDestMark = (SelectionDest)cModule.CreateObject("SelectionDest");
      cModule.AddControlObject(m_cDestMark);
      m_cDestMark.Init(cModule);
   }

   static Vector GetControlDir(int nDir) {
      nDir += m_nCDirOffset;
      nDir %= 8;
      return m_tControlDirs[nDir];
   }

   void InitDirs() {
      _DIR_N = new Vector(1.0F, 0.0F, 0.0F);
      _DIR_NW = new Vector(1.0F, 0.0F, -1.0F);
      _DIR_NW.Normalize();
      _DIR_NE = new Vector(1.0F, 0.0F, 1.0F);
      _DIR_NE.Normalize();
      _DIR_E = new Vector(0.0F, 0.0F, 1.0F);
      _DIR_S = new Vector(-1.0F, 0.0F, 0.0F);
      _DIR_SW = new Vector(-1.0F, 0.0F, -1.0F);
      _DIR_SW.Normalize();
      _DIR_SE = new Vector(-1.0F, 0.0F, 1.0F);
      _DIR_SE.Normalize();
      _DIR_W = new Vector(0.0F, 0.0F, -1.0F);
   }

   void Init(SoccerModule mod) {
      this.Reset();
      this.cModule = mod;
      this.InitDirs();
      InitDestMark(mod);
      GameObject[] tab = GameObject.GetObjectsFromClass("FieldObject");
      int nCorner = 0;

      for (int i = 0; i < tab.length; i++) {
         if (tab[i] instanceof FieldCenter) {
            cCenter = (FieldCenter)tab[i];
            cCenter.DeactivateOnModule();
         } else if (tab[i] instanceof FieldCorner) {
            if (nCorner >= cCornersTab.length) {
               GameObject.CrashLog("[GameField.Init] za duzo rogow boiska!!!");
            } else {
               cCornersTab[nCorner] = (FieldCorner)tab[i];
               nCorner++;
            }
         } else if (tab[i] instanceof Ball) {
            m_cBall = (Ball)tab[i];
         } else if (tab[i] instanceof FieldGate) {
            if (cGateLeft == null) {
               cGateLeft = (FieldGate)tab[i];
            } else {
               if (cGateLeft.GetPositionLog().fZ > ((FieldGate)tab[i]).GetPositionLog().fZ) {
                  cGateRight = cGateLeft;
                  cGateLeft = (FieldGate)tab[i];
               } else {
                  cGateRight = (FieldGate)tab[i];
               }

               Vector vMin = new Vector();
               Vector vMax = new Vector();
               cGateRight.GetMeshExtents(vMin, vMax);
               vMax.Sub(vMin);
               m_fGateHeight = vMax.fY;
               m_fGateWidth = vMax.fX;
               if (m_fGateWidth < vMax.fZ) {
                  GameObject.CrashLog("[GameField.Init] Uwaga: bramka jest dluzsza niz szersza\n");
               }

               cGateLeft.SetName("GateLeft");
               cGateRight.SetName("GateRight");
            }
         } else if (tab[i] instanceof TeamOrderCenter) {
            if (cOrderCenterLeft == null) {
               cOrderCenterLeft = (TeamOrderCenter)tab[i];
            } else {
               if (cOrderCenterLeft.GetPositionLog().fZ > ((TeamOrderCenter)tab[i]).GetPosition().fZ) {
                  cOrderCenterRight = cOrderCenterLeft;
                  cOrderCenterLeft = (TeamOrderCenter)tab[i];
               } else {
                  cOrderCenterRight = (TeamOrderCenter)tab[i];
               }

               cOrderCenterRight.DeactivateOnModule();
               cOrderCenterLeft.DeactivateOnModule();
            }
         } else if (tab[i] instanceof Watcher) {
            m_vWatchers.addElement(tab[i]);
         }
      }

      GameObject[] spawnPoints = GameObject.GetObjectsFromClass("SpawnPoint");

      for (int i = 0; i < spawnPoints.length; i++) {
         SpawnPoint cPoint = (SpawnPoint)spawnPoints[i];
         SpawnPointsManager.AddSpawnPoint(cPoint);
      }

      SpawnPoint[] tPoints = new SpawnPoint[3];
      SpawnPointsManager.GetRefereeSpawnPoints(tPoints);
      m_cRefereeSpawnPoint = tPoints[0];
      m_cRefereeSpawnPointStart = tPoints[1];
      m_cRefereeSpawnPointPresentation = tPoints[2];
      if (m_cBall == null) {
         GameObject.CrashLog("[GameField.Init] nie ma pilki na boisku (Ball)!!!");
      }

      if (cCenter == null) {
         GameObject.CrashLog("[GameField.Init] nie ma punktu srodka boiska (FieldCenter)!!!");
      }

      if (nCorner != 4) {
         GameObject.CrashLog("[GameField.Init] nieprawidlowa ilosc obiektow FieldCorner (musza byc cztery)!!!");
      } else {
         this.InitCorners();
      }

      vFieldLogicalStart = cCornersTab[2].GetPosition();
      GameObject.CrashLog("fLineEnd " + fLineEnd);
      fLineEnd = cCornersTab[3].GetPositionLog().fZ;
      if (m_cBall != null) {
         m_cBall.ResetStartPosition();
      }

      this.InitLines();
      this.InitControlDirs();
      this.InitStaticReplayCameras();
   }

   static int GetZoneForPointVertical(Vector vPoint) {
      if (vPoint.fX < vFieldLogicalStart.fX) {
         return 6;
      } else {
         return vPoint.fX > vFieldLogicalStart.fX + fLineOutTop ? 5 : 1;
      }
   }

   void InitControlDirs() {
      m_tControlDirs[0] = _DIR_N;
      m_tControlDirs[1] = _DIR_NE;
      m_tControlDirs[2] = _DIR_E;
      m_tControlDirs[3] = _DIR_SE;
      m_tControlDirs[4] = _DIR_S;
      m_tControlDirs[5] = _DIR_SW;
      m_tControlDirs[6] = _DIR_W;
      m_tControlDirs[7] = _DIR_NW;
   }

   void InitCorners() {
      java.util.Vector vCorners = new java.util.Vector(4);

      for (int i = 0; i < 4; i++) {
         vCorners.addElement(cCornersTab[i]);
      }

      FieldCorner cFound = (FieldCorner)vCorners.elementAt(0);
      FieldCorner cCur = null;

      for (int i = 1; i < vCorners.size(); i++) {
         cCur = (FieldCorner)vCorners.elementAt(i);
         if (cCur.GetPosition().fX >= cFound.GetPosition().fX && cCur.GetPosition().fZ <= cFound.GetPosition().fZ) {
            cFound = cCur;
         }
      }

      vCorners.removeElement(cFound);
      cCornersTab[0] = cFound;
      cFound.SetName(cFound.GetName() + "_CORNER_TOPLEFT");
      cFound = (FieldCorner)vCorners.elementAt(0);
      cCur = null;

      for (int i = 1; i < vCorners.size(); i++) {
         cCur = (FieldCorner)vCorners.elementAt(i);
         if (cCur.GetPosition().fZ <= cFound.GetPosition().fZ && cCur.GetPosition().fX <= cFound.GetPosition().fX) {
            cFound = cCur;
         }
      }

      vCorners.removeElement(cFound);
      cCornersTab[2] = cFound;
      cFound.SetName(cFound.GetName() + "_CORNER_BOTTOMLEFT");
      cFound = (FieldCorner)vCorners.elementAt(0);
      cCur = (FieldCorner)vCorners.elementAt(1);
      if (cCur.GetPosition().fX >= cFound.GetPosition().fX) {
         cFound = cCur;
      }

      vCorners.removeElement(cFound);
      cCornersTab[1] = cFound;
      cFound.SetName(cFound.GetName() + "_CORNER_TOPRIGHT");
      cFound = (FieldCorner)vCorners.elementAt(0);
      cCornersTab[3] = cFound;
      cFound.SetName(cFound.GetName() + "_CORNER_BOTTOMRIGHT");
   }

   static float GetDefenseLinePos(int nTeam) {
      return nTeam == 0 ? fLineDefenseTeamLeft : fLineDefenseTeamRight;
   }
}
