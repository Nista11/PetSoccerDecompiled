import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Random;

public abstract class GameObject {
   State CurrentState = null;
   private int ThisID;
   public boolean bSG = false;
   public boolean bLoadingSG = false;
   public int Role = 4;
   public boolean bNetSpawned;
   public boolean bNetInit;
   public boolean bNetIsOwner = true;
   public boolean bNetIsRelevant;
   public boolean bNetIsPlayer;
   boolean m_bCanExecute = false;
   private static Random cRand = new Random(0L);
   static SGController cSG = null;

   final native void CallMethodEveryMinMax(String var1, float var2, float var3);

   native void SetName(String var1);

   public native boolean CDCheckForCD(String var1);

   final native void DisableCallMethod(String var1);

   final native void DisableCallMethod(int var1);

   public native void StopMusic();

   native void Replicate(int var1);

   public native boolean LoadFont(String var1, String var2, int var3);

   public final native void ProfileBegin(int var1);

   static final native float GetAbsoluteTime();

   public native float GetCPUTime();

   public native int ExecuteFX(String var1, Vector var2);

   public native int ExecuteFX(ControlObject var1, String var2, Vector var3);

   public native int ExecuteFX(ControlObject var1, int var2, String var3, Vector var4);

   public native int ExecuteFX(ControlObject var1, String var2, String var3, Vector var4);

   public native int ExecuteFX(String var1, Vector var2, Vector var3);

   public native int ExecuteFX(ControlObject var1, String var2, Vector var3, Vector var4);

   public native int ExecuteFX(ControlObject var1, int var2, String var3, Vector var4, Vector var5);

   public native int ExecuteFX(ControlObject var1, String var2, String var3, Vector var4, Vector var5);

   public native int ExecuteFXTraceProjected(ControlObject var1, int var2, String var3, Vector var4, Vector var5);

   public native int ExecuteFXTraceProjected(ControlObject var1, int var2, int var3, String var4, Vector var5, Vector var6);

   public native int ExecuteFXTraceProjected(ControlObject var1, String var2, int var3, String var4, Vector var5, Vector var6);

   public native void PlaySound(String var1);

   final native void CallHandler(String var1, HandlerParams var2);

   final native void CallHandler(String var1);

   final native void CallHandler(int var1);

   public native void PlaySound(String var1, float var2, float var3);

   public native void PlaySound(String var1, float var2);

   static final native void ShutdownServer();

   static final native int IAmServer();

   void RegisterFields() {
      Class c = this.getClass();
      Field[] fields = c.getFields();

      for (int i = 0; i < fields.length; i++) {
         this.RegisterField(fields[i].getName(), fields[i].getType().toString());
      }
   }

   static final native void DisconnectFromServer();

   final native GameObject CreateObjectNoInitNet(String var1, int var2);

   public native void PlaySound(String var1, Vector var2);

   public native void PlaySound(String var1, float var2, Vector var3);

   native String MessageUnPackString();

   public static final native boolean GetIndependentLevelRendering();

   public native void SetRainAlpha(String var1, double var2);

   public native void TreesBlockMove(boolean var1);

   public native void ObjectsBlockMove(boolean var1);

   final native void AcquireObjectModule(GameObject var1);

   public final native void ActivateOnModule();

   public native void SaveVideoSettings(String var1);

   public native void ApplyAudioSettings();

   native int MessageGetId();

   public native void SaveControllerSettings(String var1);

   public native void LoadSoundTemplates(String var1);

   final native void InitObject();

   static final native void DeleteClient();

   static final native int IAmClient();

   public final native int ProfileAdd(String var1, String var2);

   static final native int CreateServer(String var0, int var1, int var2, int var3);

   public native boolean InitGLRenderer(int var1);

   static native void Log(String var0);

   public native void SetRainSize(String var1, double var2, double var4);

   public final native float GetObjectsVisibilityRangeBlend();

   public native int GetTextureBPP();

   public native boolean DeleteFXSequence(int var1);

   native float GetCurrentClientDistance();

   final native void UnfreezeCallMethods();

   static native void LogLine(String var0);

   public final native void ProfileIntervalStart();

   void SetThisID(int ID) {
      this.ThisID = ID;
   }

   public native boolean ExecuteFXGlassBlastDamage(Vector var1, float var2, float var3, float var4);

   native int NewReplicationSet(String var1);

   public native void SetAudioChannels(int var1);

   public final native void SetMovieView(int var1);

   public static native FileChunk NewFile(String var0);

   public final native boolean PlayMovie(String var1);

   native void MessageNew(int var1);

   native void SetClientCamera(int var1, GameObject var2);

   public native void SetBPPMode(int var1);

   native int NewReplicationSetReliable(String var1);

   native void SetNetPriority(float var1);

   public native void SetTextureQuality(int var1);

   public native int GetControllerMouseSensitivity();

   native String FreeMessageGetHost();

   public final native float ProfileIntervalEnd();

   final native int GetMousePos(int var1);

   static final native GameObject[] GetObjectsFromClass(String var0);

   static final native GameObject[] GetObjectsOfClass(String var0);

   public final native ControlObject GetObjectInExtentsOfClass(Vector var1, Vector var2, int var3);

   public native int GetFacesObjects();

   public native int ExecuteFXTrace(String var1, Vector var2, Vector var3);

   public native int ExecuteFXTrace(ControlObject var1, String var2, Vector var3, Vector var4);

   public native int ExecuteFXTrace(ControlObject var1, int var2, String var3, Vector var4, Vector var5);

   public native int ExecuteFXTrace(ControlObject var1, String var2, String var3, Vector var4, Vector var5);

   public native boolean DeleteFXTrace(int var1);

   public native int GetTextureQuality();

   native int MessageUnPackInt();

   final native Collision TraceObjectsWithFlagsExclude(Vector var1, Vector var2, ControlObject var3, int var4);

   public native int ExecuteFXGlass(ControlObject var1, int var2, String var3, Vector var4, Vector var5, float var6, float var7, float var8);

   public native int ExecuteFXGlass(ControlObject var1, int var2, Vector var3, Vector var4, float var5, float var6, float var7);

   final native void CallEnterHotSpot(Actor var1, HotSpot var2);

   public native boolean DeleteFXGlass(int var1);

   final native void CallLeaveHotSpot(Actor var1, HotSpot var2);

   Object GetObjectOfClass(String sClassName) {
      Object cReturing = null;

      try {
         Class cWeaponClass = Class.forName(sClassName);
         Constructor[] aConstructors = cWeaponClass.getDeclaredConstructors();
         cReturing = aConstructors[0].newInstance(null);
      } catch (Throwable e) {
         e.printStackTrace();
      }

      return cReturing;
   }

   final native ControlObject[] GetObjectsInExtents(Vector var1, Vector var2);

   final native void RegisterKeyRequest();

   final native void RegisterMouseAxisRequest();

   final native void RegisterMouseButtonRequest();

   final native void UnregisterJoyAxisRequest();

   final native void UnregisterJoyButtonRequest();

   public void SGSave(FileChunk cFCParent) {
   }

   static native int GetScreenWidth();

   public native int GetAudioChannels();

   native String GetName();

   final native void ForceRender();

   final native void RegisterJoyAxisRequest();

   final native void RegisterJoyButtonRequest();

   final native Vector GetOnScreenPoint(Camera var1, int var2, int var3);

   public native void AddRain(String var1);

   public native void SetFullscreen(boolean var1);

   public native void SetAudioMixFrequency(int var1);

   public native void SetDefaultLight(Vector var1, Vector var2, boolean var3);

   public native void StartAVIRecording();

   public native void StopAVIRecording();

   public final native boolean IsMoviePlaying();

   public native int GetAudioAPI();

   final native int GetJoyPos(int var1);

   native float MessageUnPackFloat();

   native void FreeMessagePackString(String var1);

   public native void SetTextureFiltering(int var1);

   public static native void UnblockGameRendering();

   final native Vector GetOnScreenVector(Camera var1, int var2, int var3);

   public static final native void IndependentLevelRendering(boolean var0);

   public native void SetAudioFXVolume(int var1);

   public native void SetAudioWaveVolume(int var1);

   final native GameObject[] GetObjectsByName(String var1);

   final native int RegisterCallMethod(String var1);

   public native void SetWaveVolume(int var1, float var2);

   public native int GetAudioFXVolume();

   public native int GetAudioWaveVolume();

   public native int GetFacesObjectsNoLOD();

   public native void SetAudioCDVolume(int var1);

   public native float GetMemTime();

   public final native ControlObject[] GetObjectsInFrustum(Camera var1, float var2);

   static final native void SetNetworkBandwidth(int var0);

   static final float GetTimeNow() {
      return GetAbsoluteTime();
   }

   void NetworkExecuteAction(int nActionId, int nObjectId) {
      this.m_bCanExecute = true;
      this.ExecuteAction(nActionId, nObjectId);
   }

   boolean ExecuteAction(int nActionId, GameObject object) {
      int nObjectId = object.GetNetId();
      return this.ExecuteAction(nActionId, nObjectId);
   }

   boolean ExecuteAction(int nActionId, int nParam) {
      if (this.Role == 4) {
         return true;
      } else if (this.m_bCanExecute) {
         this.m_bCanExecute = false;
         return true;
      } else {
         return false;
      }
   }

   public native void SetResolution(int var1, int var2);

   final native Collision TraceTerrain(Vector var1, Vector var2);

   public native int ExecuteFXTerrainTraceProjected(String var1, Vector var2, Vector var3);

   public native boolean Is32bppPresent();

   final native GameObject CreateObject(String var1);

   final native GameObject CreateObject(int var1);

   native void SetClientMainObject(int var1, ControlObject var2);

   public final native boolean PlayMovieNoStop(String var1);

   public native void CDInitialize();

   static final native int CreateClient(int var0, int var1);

   native void FreeMessageEnd();

   public static native void SetDefaultClipping(float var0, float var1);

   native String FreeMessageUnPackString();

   public native int GetTextureFiltering();

   public static native void BlockGameRendering();

   native void UnregisterMessager();

   public native void CDStop();

   native void AddSprite(Sprite var1);

   final native Vector[] FindPath(Vector var1, Vector var2);

   final native Module LoadModule(String var1);

   final native Module GetModule();

   public native void CDResume();

   final native GameObject GetObjectByNetId(int var1);

   void MessagePackByte(byte iValue) {
      this.MessagePackInt(iValue);
   }

   public native void RelinkFX(ControlObject var1, ControlObject var2);

   public native void RelinkFX(ControlObject var1);

   final native GameObject CreateObjectNet(String var1, int var2);

   final native GameObject CreateObjectNet(int var1, int var2);

   public final native void PauseMovie();

   static final native boolean IsDedicatedServer();

   static final native int ConnectToServer(String var0, int var1, int var2);

   public native void AudioSetExtraSounds01(boolean var1);

   public native void CDAddTrack(String var1, int var2);

   public final native void ProfileEnd(int var1);

   public native int ExecuteParticleSystem(String var1, Vector var2, Vector var3);

   public native int ExecuteParticleSystem(ControlObject var1, String var2, Vector var3, Vector var4);

   public native int ExecuteParticleSystem(ControlObject var1, int var2, String var3, Vector var4, Vector var5);

   public native int ExecuteParticleSystem(ControlObject var1, String var2, String var3, Vector var4, Vector var5);

   public native int ExecuteParticleSystem(String var1, Vector var2, Vector var3, Vector var4, Vector var5);

   public native int ExecuteParticleSystem(ControlObject var1, String var2, Vector var3, Vector var4, Vector var5, Vector var6);

   public native int ExecuteParticleSystem(ControlObject var1, int var2, String var3, Vector var4, Vector var5, Vector var6, Vector var7);

   public native int ExecuteParticleSystem(ControlObject var1, String var2, String var3, Vector var4, Vector var5, Vector var6, Vector var7);

   public native void SetResolutionMode(int var1, int var2);

   public native int GetBPPMode();

   static final native void LogLoadingMeshes();

   final native Vector GetTerrainSize();

   native void MessageSendHost(int var1);

   native void DeleteUnusedMeshes();

   public final native void DeactivateOnModuleAlways();

   static final native ParseKeyword ParseFile(String var0);

   final native int GetKeyState(int var1);

   final native int GetMouseButtonState(int var1);

   native void FreeMessagePackInt(int var1);

   public boolean PreCreate(int nID) {
      return this.bSG ? cSG.CheckLoadingObject(nID, this) : true;
   }

   public final native float GetObjectsVisibilityRangeFade();

   public final native void StopMovie();

   native void FreeMessageSend(int var1, String var2, int var3);

   public native int ExecuteFXLensFlare(String var1, Vector var2);

   public native int ExecuteFXLensFlare(ControlObject var1, String var2, Vector var3);

   public native int ExecuteFXLensFlare(ControlObject var1, int var2, String var3, Vector var4);

   public native int ExecuteFXLensFlare(ControlObject var1, String var2, String var3, Vector var4);

   public native boolean DeleteFXLensFlare(int var1);

   public native void SetGamma(int var1);

   public static native FileChunk LoadChunk(FileChunk var0);

   public void SGLoadChunk(int nChk, FileChunk cFC) {
   }

   native void RegisterField(String var1, String var2);

   final native ControlObject[] GetObjectsInRadiusOfClass(Vector var1, float var2, String var3);

   final native ControlObject[] GetObjectsInRadiusFromClass(Vector var1, float var2, String var3);

   static void printStackTrace(String Text) {
      Throwable e = new Throwable();
      Log(Text + "\n");
      e.printStackTrace();
   }

   final native Collision TraceObjectsExclude(Vector var1, Vector var2, ControlObject var3);

   static native void LogDL(String var0);

   public native void SetShadows(int var1);

   public native boolean NativeSGSave(FileChunk var1);

   final native Collision TraceTrees(Vector var1, Vector var2);

   static final native void ExitGame();

   public native void SetRainBoxScaleFactor(String var1, Vector var2);

   void MessagePackVector(Vector v) {
      this.MessagePackFloat(v.fX);
      this.MessagePackFloat(v.fY);
      this.MessagePackFloat(v.fZ);
   }

   static final native int GetNetworkBandwidth();

   public native void EnableWater(boolean var1);

   final native void CallMethodIn(String var1, float var2);

   final native void CallMethodIn(int var1, float var2);

   public final native int GetUniqueID();

   final native float TerrainHeight(float var1, float var2);

   static native void CrashLog(String var0);

   final native void ConfigurePathFinder(int var1, boolean var2);

   public native boolean GetFullscreen();

   public native int AddLight(Vector var1, Vector var2, boolean var3);

   public native void DeleteAllSounds();

   public native int GetGamma();

   native Vector GetCurrentClientPosition();

   native int MessageGetSenderId();

   public native String EnumResolution(int var1, int var2);

   public native int GetAudioMixFrequency();

   public final native void ProfileRemove(int var1);

   public native int GetFacesTerrain();

   public native void SetRainSpeed(String var1, double var2);

   public native boolean Is16bppPresent();

   native void FreeMessagePackFloat(float var1);

   public static float RandomFloat(float fMax) {
      return cRand.nextFloat() * fMax;
   }

   public static float RandomFloat(float fMin, float fMax) {
      return fMin + cRand.nextFloat() * (fMax - fMin);
   }

   native void StartInputPlaying(String var1);

   native void StopInputPlaying();

   public native void MakeNoise(Vector var1, float var2, int var3);

   public native void PlayMusic(String var1);

   native float FreeMessageUnPackFloat();

   Vector MessageUnPackVector() {
      Vector v = new Vector();
      v.fX = this.MessageUnPackFloat();
      v.fY = this.MessageUnPackFloat();
      v.fZ = this.MessageUnPackFloat();
      return v;
   }

   public native void SetLowestDisplayFreq(boolean var1);

   public native void StopWave(int var1);

   native void RegisterMessager();

   static final native float GetLastFrameTime();

   static final native GameObject GetObjectByName(String var0);

   final native float GetTime();

   static final float GetSystemTime() {
      return (float)System.currentTimeMillis();
   }

   public native void AudioUseEAX(boolean var1);

   native void ReplicationManagerMsg(int var1);

   public native int GetAudioCDVolume();

   public native void ReleaseFont(String var1);

   public native void ApplyVideoSettings();

   public native void SaveAudioSettings(String var1);

   public native void CDRegisterNotificationObject(GameObject var1);

   native void IgnoreHandler(String var1);

   public native void CDPause();

   public native void SetRainDensity(String var1, double var2);

   native void MessagePackString(String var1);

   final native int GetClassID(String var1);

   native void delete();

   native void MessageEnd();

   native void RemoveSprite(Sprite var1);

   public native int ExecuteFXMeshPart(ControlObject var1, int var2, Vector var3, float var4, String var5, Vector var6, Vector var7);

   public native int ExecuteFXMeshPart(ControlObject var1, ControlObject var2, int var3, Vector var4, float var5, String var6, Vector var7, Vector var8);

   public native int ExecuteFXMeshPart(
      ControlObject var1, int var2, ControlObject var3, int var4, Vector var5, float var6, String var7, Vector var8, Vector var9
   );

   public native int ExecuteFXMeshPart(
      ControlObject var1, String var2, ControlObject var3, int var4, Vector var5, float var6, String var7, Vector var8, Vector var9
   );

   public native boolean DeleteFXMeshPart(int var1);

   public final native void DeactivateOnModule();

   public final native void SetObjectsVisibilityRange(float var1, float var2);

   static final native float GetLastSimTime();

   static final native float GetLastRenderTime();

   static final native GameObject[] GetObjectsFromClassModule(String var0, Module var1);

   native int NewReplicationSetAlways(String var1);

   byte MessageUnPackByte() {
      return (byte)this.MessageUnPackInt();
   }

   native int FreeMessageGetId();

   public native boolean CDIsInitialized();

   public static int RandomInt(int nMax) {
      int nRand = cRand.nextInt();
      if (nRand < 0) {
         nRand = -nRand;
      }

      return nRand % nMax;
   }

   public native float GetVideoTime();

   final native void CallMethodEvery(String var1, float var2);

   final native void CallMethodEvery(String var1, float var2, float var3);

   final native void CallMethodEvery(int var1, float var2);

   final native void CallMethodEvery(int var1, float var2, float var3);

   final native Collision TraceObjectsWithFlags(Vector var1, Vector var2, int var3);

   final native int GetJoysticksCount();

   public native int ExecuteFXBlind(String var1, float var2);

   public native boolean DeleteFXBlind(int var1);

   public native boolean IsAudioPlayingExtraSounds01();

   public native void SetBPP(int var1);

   final native int GetHandlerID(String var1);

   native int GetClientPing(int var1);

   public native int GetResolutionMode();

   public static final native void SetPreCreateMode(boolean var0);

   native int FreeMessageGetPort();

   native void MessageSendNotHost(int var1);

   final native void DisableCallMethods();

   final native void FreezeCallMethods();

   native void ReplicateAlways(int var1);

   public void SetState(String sStateName) {
      Class InnerClass = null;
      Object Outer = this.CurrentState;

      try {
         InnerClass = Class.forName(this.CurrentState.getClass().getName() + "$" + sStateName);
         Class[] paramTypes = new Class[]{this.getClass()};
      } catch (Throwable e) {
         boolean bFoundState = false;
         Class someClass = this.getClass();
         Class[] paramTypes = new Class[]{someClass};

         while (!bFoundState && someClass != null) {
            try {
               InnerClass = Class.forName(someClass.getName() + "$" + sStateName);
               paramTypes = new Class[]{someClass};
               bFoundState = true;
            } catch (Throwable ee) {
               someClass = someClass.getSuperclass();
            }
         }

         if (someClass != null) {
            Outer = this;

            try {
               Object[] initArgs = new Object[]{Outer};
               Constructor innerConstr = InnerClass.getConstructor(paramTypes);
               this.CurrentState = (State)innerConstr.newInstance(initArgs);
               this.StateChanged(this.CurrentState);
               this.CurrentState.OnEnter();
            } catch (Throwable eee) {
               Log("Blad przy przelaczaniu do stanu <");
               Log(sStateName);
               Log(">\n");
               eee.printStackTrace();
            }
         } else {
            Log("No such state <" + sStateName + "> in class tree <" + this.getClass().getName() + ">\n");
         }
      }
   }

   final native int GetJoyButtonState(int var1);

   native int FreeMessageUnPackInt();

   static native void LogFile(String var0, String var1);

   final native int GetNetId();

   public native float GetControllerMouseSensitivityModifier();

   native void StateChanged(State var1);

   static native void LogD(String var0);

   public native int GetFacesTrees();

   native void FreeMessageNew(int var1);

   public final native void SetMaxPhysicsUpdateInterval(float var1);

   final native boolean IsPlaceMoveable(Vector var1);

   public native void SetTextureBPP(int var1);

   public native int GetBPP();

   public native void SetControllerMouseSensitivity(int var1);

   final native Vector PointToScreen(Camera var1, Vector var2);

   final native GameObject CreateObjectNoInit(String var1);

   final native GameObject CreateObjectNoInit(String var1, int var2);

   native void MessageSend();

   native void MessageSend(int var1);

   public static native FileChunk NewChunk(int var0, FileChunk var1);

   public native int GetFacesGrass();

   final native Collision TraceObjects(Vector var1, Vector var2);

   public native void SetDefaultSoundRanges(float var1, float var2);

   native void MessagePackInt(int var1);

   public native int GetShadows();

   public static native FileChunk OpenFile(String var0);

   final native void CallMethodInMinMax(String var1, float var2, float var3);

   final native void CallMethodInMinMax(int var1, float var2, float var3);

   final native void UnregisterKeyRequest();

   public void SetStateNoEnter(String sStateName) {
      Class InnerClass = null;
      Object Outer = this.CurrentState;

      try {
         InnerClass = Class.forName(this.CurrentState.getClass().getName() + "$" + sStateName);
         Class[] paramTypes = new Class[]{this.getClass()};
      } catch (Throwable e) {
         boolean bFoundState = false;
         Class someClass = this.getClass();
         Class[] paramTypes = new Class[]{someClass};

         while (!bFoundState && someClass != null) {
            try {
               InnerClass = Class.forName(someClass.getName() + "$" + sStateName);
               paramTypes = new Class[]{someClass};
               bFoundState = true;
            } catch (Throwable ee) {
               someClass = someClass.getSuperclass();
            }
         }

         if (someClass != null) {
            Outer = this;

            try {
               Object[] initArgs = new Object[]{Outer};
               Constructor innerConstr = InnerClass.getConstructor(paramTypes);
               this.CurrentState = (State)innerConstr.newInstance(initArgs);
               this.StateChanged(this.CurrentState);
            } catch (Throwable eee) {
               Log("Blad przy przelaczaniu do stanu <");
               Log(sStateName);
               Log(">\n");
               e.printStackTrace();
            }
         } else {
            Log("No such state <> in class tree <>");
         }
      }
   }

   final native void UnregisterMouseAxisRequest();

   final native void UnregisterMouseButtonRequest();

   final native void CallOnInputKey(int var1, int var2, int var3);

   void MessagePackBoolean(boolean bValue) {
      this.MessagePackInt(bValue ? 1 : 0);
   }

   public native boolean IsAudioUsingEAX();

   public native void DisableTrees();

   public native boolean IsPlayingWave(int var1);

   static native int GetScreenHeight();

   public native void SetRainDirection(String var1, Vector var2);

   public native void SetRainDirVariation(String var1, Vector var2);

   public native float GetWaveDuration(int var1);

   public native float GetWaveDuration(String var1);

   boolean MessageUnPackBoolean() {
      return this.MessageUnPackInt() != 0;
   }

   public native void RemoveLight(int var1);

   public final native void SetMaxUpdateInterval(float var1);

   public native void StartRain(String var1);

   public native void StopRain(String var1);

   public native boolean IsResolutionPresent(int var1, int var2, int var3);

   public native boolean Is15bppPresent();

   public native boolean Is24bppPresent();

   native void StartInputRecording(String var1);

   native void StopInputRecording();

   public native void SetAudioAPI(int var1);

   public native void SetCursorPos(Vector var1);

   public native void TerrainBlocksMove(boolean var1);

   public final native float GetMovieLength(String var1);

   public native void CDPlayGroup(String var1);

   native void MessagePackFloat(float var1);

   public native boolean NativeSGLoad(FileChunk var1);

   public native Vector RotateVector(Vector var1, float var2, Vector var3);

   final native void CallMethodEveryMinMax(String var1, float var2, float var3, float var4);

   final native void CallMethodEveryMinMax(int var1, float var2, float var3);

   final native void CallMethodEveryMinMax(int var1, float var2, float var3, float var4);

   public native int PlayWave(String var1);
}
