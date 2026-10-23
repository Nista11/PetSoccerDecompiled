import java.util.StringTokenizer;

public class Module extends GameObject {
   static int CHK_JAVA_AIED_PATH2 = 10042;
   static int CHK_JAVA_AIED_PATH_POINT = 10041;
   static Fonts fonts = null;
   boolean bCDMusicPlaying = false;
   boolean bCDMusicPaused = false;
   int iMovieViewID = 0;
   Sprite cSubtitle = null;
   int nSubtitlesLeftMargin = 25;
   int nSubtitlesDownMargin = 60;
   PathsManager cPathsManager = new PathsManager();

   public native int GetViewSizeY(int var1);

   native Vector SkyGetSunDir();

   public native void ViewRenderWater(int var1, boolean var2);

   final native void SetExtents(Vector var1);

   native void Terrain_EnableHorizon(boolean var1);

   native void Terrain_SetTileColorDist(float var1);

   public native void SetTreesVisibilityRange(float var1);

   public native void ViewRenderTrees(int var1, boolean var2);

   public native void ListenerOnViewActive(int var1, boolean var2);

   public void StopCDMusic(boolean bPause) {
      if (this.bCDMusicPlaying) {
         if (!bPause) {
            this.CDStop();
         } else {
            this.CDPause();
            this.bCDMusicPaused = true;
         }
      }

      this.bCDMusicPlaying = false;
   }

   public native void SetRenderAfterSprites(boolean var1);

   public native void RemoveView(int var1);

   public native void ForceClearView(int var1, boolean var2);

   public native void SetShadowMapTarget(ControlObject var1);

   public native float GetTreesVisibilityRange();

   public native int GetViewSizeX(int var1);

   public native void ViewRenderTerrain(int var1, boolean var2);

   native Vector SkyGetColor();

   native Vector FogGetColor();

   native Camera GetActiveCamera();

   public native Camera GetViewCamera(int var1);

   native void SetBackgroundColor(float var1, float var2, float var3);

   protected void MovieDestroySubtitles() {
      this.cSubtitle.Hide();
      this.RemoveSprite(this.cSubtitle);
      this.cSubtitle.delete();
      this.cSubtitle = null;
   }

   protected void MovieCreateSubtitles() {
      this.cSubtitle = (Sprite)this.CreateObject("Sprite");
      this.cSubtitle.SetNoTexture();
      this.cSubtitle.ProcessMouse(false);
      this.cSubtitle.SetTextColor(1.0F, 1.0F, 1.0F, 1.0F);
      this.cSubtitle.SetSize(new Vector(1024.0F, 768.0F, 0.0F));
      this.cSubtitle.SetPos(new Vector(10.0F, 455.0F, 0.0F));
      this.cSubtitle.SetFont("MSSansSerif20");
      this.cSubtitle.MoveTop();
      this.AddSprite(this.cSubtitle);
      this.cSubtitle.Hide();
   }

   native void SetWaterLevel(float var1);

   final native void InitFXSystem();

   native float GetWaterLevel();

   native float FogGetFar();

   public native void SetVisionClass(String var1);

   native void FogSetNear(float var1);

   final native void PutStamp(Vector var1, int var2);

   public native int LoadStamp(String var1);

   public native void ViewRenderObjects(int var1, boolean var2);

   public Path[] GetPathListByIDs(String sPathIDs) {
      String sID = null;
      StringTokenizer cST = new StringTokenizer(sPathIDs, ";");
      Path[] aPath = new Path[cST.countTokens()];
      int i = 0;

      while (cST.hasMoreTokens()) {
         sID = cST.nextToken();
         aPath[i++] = this.cPathsManager.GetPathById(Integer.getInteger(sID).intValue());
      }

      return aPath;
   }

   native boolean Terrain_IsHorizonEnabled();

   native void SkyLoad(String var1);

   native void Deactivate();

   public void dontcallHideSubtitle() {
      if (this.cSubtitle != null) {
         this.cSubtitle.Hide();
      }
   }

   native void LoadWater(String var1, float var2);

   native void LoadTrees(String var1);

   final native Vector GetExtents();

   public native void SetGrassVisibilityRange(float var1);

   protected void MovieDestroyView() {
      this.RemoveView(this.iMovieViewID);
      this.iMovieViewID = 0;
   }

   public native void SetShadowMapFrustum(float var1, float var2, float var3);

   public final native void TimerSetSpeedUp(float var1);

   public native int GetViewOriginY(int var1);

   void InitFonts() {
      if (fonts == null) {
         fonts = new Fonts();
         fonts.Init(this);
      }
   }

   native void AddControlObject(ControlObject var1);

   public native void ShowSprites(boolean var1);

   final native void LoadTerrain(String var1, float var2);

   public void TriggerExecuted(TriggerObject cTrigger, Actor cExecutor) {
   }

   public native void DeactivateView(int var1);

   protected void MovieCreateView() {
      this.iMovieViewID = this.AddView(null, 0.0F, 0.0F, 1.0F, 1.0F);
      this.ListenerOnViewActive(this.iMovieViewID, true);
      this.SetMovieView(this.iMovieViewID);
   }

   native void SkySetSunColor(float var1, float var2, float var3);

   native void SkySetLightTexture(String var1);

   native void RemoveControlObject(ControlObject var1);

   public native void ViewVisionEffect(int var1, int var2);

   public native void MoveViewToTop(int var1);

   public native int GetViewOriginX(int var1);

   final native void RemoveStamp(Vector var1, int var2);

   public native void SetShadowMapBrightness(float var1);

   public native void EnableIndoorLighting(boolean var1);

   public final native void TimerSetSmoothing(int var1);

   native float FogGetNear();

   public final native void TimerStop();

   public void PlayCDMusic(String sGroupName) {
      if (!this.bCDMusicPlaying || this.bCDMusicPaused) {
         if (sGroupName != null) {
            if (!this.CDIsInitialized()) {
               this.CDInitialize();
            }

            if (this.bCDMusicPaused) {
               this.CDPlayGroup(sGroupName);
            } else {
               this.CDPlayGroup(sGroupName);
            }

            this.bCDMusicPlaying = true;
            this.bCDMusicPaused = false;
         } else {
            this.bCDMusicPlaying = false;
         }
      }
   }

   native void Activate();

   void OnPostCreate() {
   }

   Cursor GetCursor() {
      return null;
   }

   final native boolean IsOverlapped(Vector var1, int var2);

   public native void PortalSystemActive(int var1, boolean var2);

   public native float GetGrassVisibilityRange();

   native void SkySetSunDir(float var1, float var2, float var3);

   public native void SetViewOrigin(int var1, int var2, int var3);

   public native void SetViewOrigin(int var1, float var2, float var3);

   public native int AddView(Camera var1, int var2, int var3, int var4, int var5);

   public native int AddView(Camera var1, float var2, float var3, float var4, float var5);

   public native void ActivateView(int var1);

   public void dontcallShowSubtitle(String sText) {
      if (this.cSubtitle != null) {
         GameObject.LogLine("Subtitle: " + sText);
         int nSizeX = GameObject.GetScreenWidth() - 2 * this.nSubtitlesLeftMargin;
         int nSizeY = GameObject.GetScreenHeight();
         int nLines = this.cSubtitle.DisplayTextJustify(sText, nSizeX);
         this.cSubtitle.SetSize(new Vector(nSizeX, 768.0F, 0.0F));
         this.cSubtitle.SetPos(new Vector(this.nSubtitlesLeftMargin, nSizeY - nLines * 25.0F - this.nSubtitlesDownMargin, 0.0F));
         this.cSubtitle.MoveTop();
         this.cSubtitle.Show();
      }
   }

   public native GameObject GetObjectByID(int var1);

   final native void SetPathMap(String var1);

   final native void SavePathMap(String var1);

   public native void AddTree(String var1, Vector var2, float var3, float var4, float var5, float var6, boolean var7);

   native void SkySetSunOpaque(float var1);

   public void OnEndMovie() {
      GameObject.LogLine("stop movie");
      this.MovieDestroySubtitles();
      this.MovieDestroyView();
   }

   native boolean Terrain_RecalcErrors(float var1);

   public void OnStartMovie() {
      GameObject.LogLine("start movie");
      this.MovieCreateView();
      this.MovieCreateSubtitles();
   }

   native void SkySetColor(float var1, float var2, float var3);

   native void FogSetColor(float var1, float var2, float var3);

   public native void ViewRenderSky(int var1, boolean var2);

   public native void SetViewSize(int var1, int var2, int var3);

   final native void SetPhUpdateGranularity(float var1);

   public native void SetViewSize(int var1, float var2, float var3);

   public native void MoveViewToBottom(int var1);

   native void ActivateCamera(Camera var1);

   public native void SetViewCamera(int var1, Camera var2);

   native void SkySetBlinding(boolean var1);

   public void OnLoadChunk(int ChkID, int nDataSize, MapInputStream cDataStream) {
      if (ChkID == CHK_JAVA_AIED_PATH2) {
         this.cPathsManager.LoadPath(cDataStream);
      }
   }

   native void FogSetFar(float var1);

   public final native void SetDynLightVisibilityRanges(float var1, float var2);

   void OnCreate() {
      this.InitFonts();
   }

   final native void InitGrid(float var1, float var2, float var3);

   final native void InitGrid(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8);

   public native void SetTreesLODSelectionFactor(float var1);

   public native void ViewRenderGrass(int var1, boolean var2);

   public final native void TimerStart();

   public native void SetTreesLODMorphTime(float var1);
}
