public class Tools {
   static float g_fDelta = 10.0F;
   static Sprite g_cInfoSprite = null;
   static Module g_cInfoSpriteModule = null;
   static final int _INFO_POS_TOP = ESpriteText.VERT_TOP | ESpriteText.HORIZ_MIDDLE;
   static final int _INFO_POS_BOTTOM = ESpriteText.VERT_BOTTOM | ESpriteText.HORIZ_MIDDLE;
   static final int _INFO_POS_CENTER = ESpriteText.VERT_MIDDLE | ESpriteText.HORIZ_MIDDLE;
   static java.util.Vector m_vHelperMeshes = new java.util.Vector();
   static java.util.Vector m_vHelperMeshesOwners = new java.util.Vector();
   static final String _HM_MESH_LIGHTBULB = "data/interface/zarowka.3da";
   static final String _HM_MESH_EXCLAMATION = "data/interface/wykrzyknik.3da";
   static final String _HM_MESH_FLAG = "data/interface/choragiewka.3da";
   static final String _HM_MESH_DOT = "data/interface/dot.3da";
   static final String _HM_MESH_CAMERA = "data/interface/Kamera.3da";
   static final String _HM_MESH_CUBE = "data/interface/KameraTarget.3da";
   static final String _HM_MESH_TUNE = "data/interface/Nutka.3DA";
   static final String _HM_TEX_RED = "data/interface/er_t_red.png";
   static final String _HM_TEX_BLUE = "data/interface/er_t_blue.png";
   static final String _HM_TEX_GREEN = "data/interface/ER_T_Green.png";
   static final String _HM_TEX_WHITE = "data/interface/ER_T_White.png";
   static final String _HM_TEX_YELLOW = "data/interface/ER_T_Yellow.png";
   static final float RAD2DEG = (float) (180.0 / Math.PI);
   static final float DEG2RAD = (float) (Math.PI / 180.0);

   static void ShowInfoCenter(String sInfo, Module mod) {
      ShowInfo(sInfo, mod, _INFO_POS_CENTER);
   }

   static float spline(float fT, float fA, float fB, float fC, float fD) {
      float fa = 0.5F * (3.0F * fB + fD - fA - 3.0F * fC);
      float fb = fA + 2.0F * fC - 0.5F * (5.0F * fB + fD);
      float fc = 0.5F * (fC - fA);
      return fT * (fT * (fT * fa + fb) + fc) + fB;
   }

   static Vector spline(float x, Vector v0, Vector v1, Vector v2, Vector v3) {
      return new Vector(spline(x, v0.fX, v1.fX, v2.fX, v3.fX), spline(x, v0.fY, v1.fY, v2.fY, v3.fY), spline(x, v0.fZ, v1.fZ, v2.fZ, v3.fZ));
   }

   static void CrashLogError(String sText) {
      sText = "[ERROR] " + sText + "\n";
      GameObject.CrashLog(sText);
   }

   static void ShowInfoTop(String sInfo, Module mod) {
      ShowInfo(sInfo, mod, _INFO_POS_TOP);
   }

   static void MovePointByKeys(Vector vPos, int nKeyCode, float fDelta) {
      if (fDelta == 0.0F) {
         fDelta = g_fDelta;
      }

      switch (nKeyCode) {
         case 71:
            vPos.fZ -= fDelta;
            break;
         case 72:
            vPos.fY += fDelta;
            break;
         case 73:
            vPos.fZ += fDelta;
            break;
         case 75:
            vPos.fX -= fDelta;
            break;
         case 76:
            vPos.fY -= fDelta;
            break;
         case 77:
            vPos.fX += fDelta;
            break;
         case 79:
            g_fDelta *= 0.1F;
            break;
         case 80:
            g_fDelta = 1.0F;
            break;
         case 81:
            g_fDelta *= 10.0F;
            break;
         case 156:
            GameObject.CrashLog("Tools.g_fDelta " + g_fDelta + "\n");
      }
   }

   static void MoveObjectByKeys(ControlObject cObj, int nKeyCode, float fDelta) {
      Vector vNewPos = cObj.GetPosition();
      if (fDelta == 0.0F) {
         fDelta = g_fDelta;
      }

      switch (nKeyCode) {
         case 71:
            vNewPos.fZ -= fDelta;
            break;
         case 72:
            vNewPos.fY += fDelta;
            break;
         case 73:
            vNewPos.fZ += fDelta;
            break;
         case 75:
            vNewPos.fX -= fDelta;
            break;
         case 76:
            vNewPos.fY -= fDelta;
            break;
         case 77:
            vNewPos.fX += fDelta;
            break;
         case 79:
            g_fDelta *= 0.1F;
            break;
         case 80:
            g_fDelta = 1.0F;
            break;
         case 81:
            g_fDelta *= 10.0F;
            break;
         case 156:
            GameObject.CrashLog("Tools.g_fDelta " + g_fDelta + "\n");
      }

      cObj.SetPosition(vNewPos);
   }

   static float PlayRandomSound(GameObject obj, String[] sSounds) {
      if (sSounds != null) {
         int rnd = GameObject.RandomInt(100);
         if (sSounds.length > 0) {
            rnd %= sSounds.length;
            if (sSounds[rnd] != null) {
               obj.PlaySound(sSounds[rnd]);
               return obj.GetWaveDuration(sSounds[rnd]);
            }
         }
      }

      return -1.0F;
   }

   static float InterpSmoothstep(float a, float b, float x) {
      if (x < a) {
         return 0.0F;
      }

      if (x >= b) {
         return 1.0F;
      }

      x = (x - a) / (b - a);
      return x * x * (3.0F - 2.0F * x);
   }

   static void CrashLogWarning(String sText) {
      sText = "[WARNING] " + sText + "\n";
      GameObject.CrashLog(sText);
   }

   static float acos(float fCos) {
      if (fCos < -1.0F) {
         fCos = -1.0F;
      }

      if (fCos > 1.0F) {
         fCos = 1.0F;
      }

      return (float)Math.acos(fCos);
   }

   static float InterpLinear(float a, float b, float x) {
      if (x < a) {
         return 0.0F;
      } else {
         return x >= b ? 1.0F : (x - a) / (b - a);
      }
   }

   static void ShowInfo(String sInfo, Module mod, int nPosition) {
      if (mod != null) {
         if (Module.fonts == null) {
            CrashLogWarning("Tools.ShowInfo: w module brak fontow, tworze wlasne");
            Module.fonts = new Fonts();
            Module.fonts.Init(mod);
         }

         if (g_cInfoSprite == null) {
            g_cInfoSprite = (Sprite)mod.CreateObject("Sprite");
            g_cInfoSprite.SetSize(new Vector(GameObject.GetScreenWidth(), GameObject.GetScreenHeight(), 0.0F));
            g_cInfoSprite.SetPos(new Vector());
            g_cInfoSprite.SetTextPosFlags(nPosition);
            mod.AddSprite(g_cInfoSprite);
            g_cInfoSpriteModule = mod;
            g_cInfoSprite.Show();
            g_cInfoSprite.MoveTop();
            g_cInfoSprite.SetFont("MSSansSerif12");
         } else if (mod != g_cInfoSpriteModule) {
            mod.AddSprite(g_cInfoSprite);
            g_cInfoSpriteModule = mod;
         }

         if (sInfo == null) {
            sInfo = "";
         }

         g_cInfoSprite.DisplayText(sInfo);
         g_cInfoSprite.MoveTop();
      }
   }

   static void ShowInfoBottom(String sInfo, Module mod) {
      ShowInfo(sInfo, mod, _INFO_POS_BOTTOM);
   }

   static MeshObject AddHelperMesh(ControlObject cObj, String sMeshName) {
      if (m_vHelperMeshesOwners.contains(cObj)) {
         CrashLogWarning("Tools.AddHelperMesh: " + cObj + " ma juz helper mesha!");
      }

      MeshObject cMesh = (MeshObject)cObj.CreateObject("MeshObject");
      cMesh.LoadMesh(sMeshName);
      cObj.GetModule().AddControlObject(cMesh);
      cMesh.ClearFlag(1);
      cMesh.SetLighting(true);
      m_vHelperMeshes.addElement(cMesh);
      m_vHelperMeshesOwners.addElement(cObj);
      return cMesh;
   }

   static MeshObject GetHelperMesh(ControlObject cObj) {
      MeshObject cRet = null;
      int nIndex = m_vHelperMeshesOwners.indexOf(cObj);
      if (nIndex != -1) {
         cRet = (MeshObject)m_vHelperMeshes.elementAt(nIndex);
      }

      return cRet;
   }

   static int PlayRandomAnim(MeshObject obj, String[] sAnims) {
      if (sAnims != null) {
         int rnd = GameObject.RandomInt(100);
         if (sAnims.length > 0) {
            rnd %= sAnims.length;
            if (sAnims[rnd] != null) {
               return obj.PlayAnim(sAnims[rnd], 1);
            }
         }
      }

      return -1;
   }

   static void SetHelperMeshTexture(ControlObject cObj, String sTex, MeshObject cHelperMesh) {
      MeshObject cMesh = null;
      if (cHelperMesh != null) {
         cMesh = cHelperMesh;
      } else {
         cMesh = GetHelperMesh(cObj);
      }

      if (cMesh != null) {
         cMesh.SetSkinElement(sTex, 0);
      }
   }

   static int PlayRandomWave(GameObject obj, String[] sSounds) {
      if (sSounds != null) {
         int rnd = GameObject.RandomInt(100);
         if (sSounds.length > 0) {
            rnd %= sSounds.length;
            if (sSounds[rnd] != null) {
               return obj.PlayWave(sSounds[rnd]);
            }
         }
      }

      return -1;
   }
}
