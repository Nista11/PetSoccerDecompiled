public class Game extends GameObject {
   static boolean _bDbg = false;
   public boolean bGC = false;
   static int PROFILE_GarbageCollector = 0;
   static final String SAFE_MODE = "safemode";
   static boolean _bSafeMode = false;
   private static boolean _bScreenshotMode = false;
   private static FreeCamera _cScreenshotCamera = null;
   private static Camera _cOriginalCamera = null;
   private static Module _cSShotModule = null;
   private static MeshObject _cSShotCamTarget = null;
   private static int _iScreenshotView = -1;
   private static boolean _bStopTimeMode = true;
   private static boolean _bAVIRecEnabled = false;
   private static boolean _bAVIRecording = false;
   private static boolean _bShowSprites = false;
   static boolean bCanShowObjectNames = false;

   public final native void TimersStop();

   public void SetScreenshotCamTarget(MeshObject cMesh) {
      _cSShotCamTarget = cMesh;
   }

   static native void EnableInputRecording(String var0, float var1);

   static native void EnableConstantGrain(float var0);

   public final native void TimersDefaultFrozen(boolean var1);

   public void SetScreenshotView(Module cModule, int iView) {
      _cSShotModule = cModule;
      _iScreenshotView = iView;
   }

   native void SetGameName(String var1);

   native void GoDedicatedServer();

   public final native void TakeScreenshot();

   public static native void SetLoadingOnCreatePercentage(float var0);

   static native void EnableRecordingAVI(String var0, float var1);

   public final native void TimersStart();

   public void OnPreInitialize(String[] aParams) {
      this.SetScreenParams(640, 480, 16, 1);
      this.SetGameName("Generic Techland game");
      if (aParams != null) {
         this.ReadExecuteParams(aParams);
      }
   }

   public void OnInitialize() {
      GameObject.CrashLog("[Game::OnInitilize] Abstract game object initialized.\n");
      _Info info = new _Info();
      info.ShowInfo();
      GameObject.CrashLog("----------------------------------------------------\n");
      GameObject.CrashLog("This game supports screenshots. Usage:\n");
      GameObject.CrashLog("\tPAUSE - toggle screenshot mode (stops frame, changes camera)\n\tF12 - start/stop time (during screenshot mode!)\n");
      if (_bAVIRecEnabled) {
         GameObject.CrashLog("AVI recording for screenshots is enabled. Usage:\n\tF11 during stop frame to record.\n");
      }

      GameObject.CrashLog("----------------------------------------------------\n");
      _cScreenshotCamera = (FreeCamera)this.CreateObject("FreeCamera");
      this.RegisterKeyRequest();
   }

   public final native void SetScreenshotSlices(int var1);

   void OnInputKey(int nKeyCode, boolean bKeyState, char nKeyAscii) {
      if (_cSShotModule != null && _cScreenshotCamera != null) {
         if (!bKeyState) {
            switch (nKeyCode) {
               case 66:
                  if (_bScreenshotMode && _cScreenshotCamera != null) {
                     if (_cScreenshotCamera.target == null) {
                        _cScreenshotCamera.target = _cSShotCamTarget;
                     } else {
                        _cScreenshotCamera.target = null;
                     }
                  }
                  break;
               case 67:
                  if (!_bAVIRecording) {
                     if (_bStopTimeMode) {
                        this.TimersStart();
                     } else {
                        this.TimersStop();
                     }

                     _bStopTimeMode = !_bStopTimeMode;
                  }
                  break;
               case 68:
                  if (_cSShotModule != null) {
                     _bShowSprites = !_bShowSprites;
                     _cSShotModule.ShowSprites(_bShowSprites);
                  }
                  break;
               case 87:
                  if (_bAVIRecEnabled) {
                     if (!_bAVIRecording) {
                        this.StartAVIRecording();
                        this.TimersStart();
                     } else {
                        this.TimersStop();
                        this.StopAVIRecording();
                     }

                     _bAVIRecording = !_bAVIRecording;
                  }
                  break;
               case 197:
                  if (!_bScreenshotMode) {
                     this.TimersStop();
                     _bStopTimeMode = true;
                     _bShowSprites = false;
                     _cSShotModule.ShowSprites(false);
                     _cOriginalCamera = _cSShotModule.GetViewCamera(_iScreenshotView);
                     _cSShotModule.SetViewCamera(_iScreenshotView, _cScreenshotCamera);
                     _cScreenshotCamera.SetPosition(_cOriginalCamera.GetPosition());
                  } else {
                     _cSShotModule.SetViewCamera(_iScreenshotView, _cOriginalCamera);
                     _bStopTimeMode = false;
                     _bShowSprites = true;
                     _cSShotModule.ShowSprites(true);
                     this.TimersStart();
                     if (_bAVIRecording) {
                        this.StopAVIRecording();
                     }
                  }

                  _bScreenshotMode = !_bScreenshotMode;
                  GameObject.CrashLog("Game: screenshot support " + _bScreenshotMode + "\n");
            }
         }
      }
   }

   static native void EnableInputPlaying(String var0, float var1);

   public FreeCamera GetScreenshotCamera() {
      return _cScreenshotCamera;
   }

   native void SetScreenParams(int var1, int var2, int var3, int var4);

   public void ReadExecuteParams(String[] aParams) {
      String sAVIFile = "SSHOT.avi";
      float fFPS = 25.0F;
      if (aParams.length > 0) {
         for (int i = 0; i < aParams.length; i++) {
            if (aParams[i].compareTo("ssrec") == 0) {
               if (i + 1 < aParams.length) {
                  sAVIFile = aParams[i + 1];
               }

               EnableRecordingAVI(sAVIFile, fFPS);
               _bAVIRecEnabled = true;
               GameObject.CrashLog("avi recording enabled!\n");
            }

            if (aParams[i].compareTo("sssize") == 0) {
               String sSlices = null;
               if (i + 1 < aParams.length) {
                  sSlices = aParams[i + 1];
               }

               int nSlices = Integer.parseInt(sSlices);
               GameObject.CrashLog("Slices <" + sSlices + "> <" + nSlices + ">\n");
               this.SetScreenshotSlices(nSlices);
            }

            if (aParams[i].compareTo("safemode") == 0) {
               _bSafeMode = true;
               this.SetLowestDisplayFreq(true);
            }
         }
      }
   }

   public void OnFrame() {
      if (PROFILE_GarbageCollector == 0) {
         PROFILE_GarbageCollector = this.ProfileAdd("Java", "Garbage collecting");
      }

      if (this.bGC) {
         this.ProfileBegin(PROFILE_GarbageCollector);
         System.gc();
         this.ProfileEnd(PROFILE_GarbageCollector);
      }
   }
}
