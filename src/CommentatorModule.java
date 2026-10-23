public class CommentatorModule extends Module {
   ReplaySign m_cReplaySign = null;
   static String m_sReplayMusic = "data/music/replay.ogg";
   Commentator m_cCommentator = null;
   Camera m_cCamera = null;
   Camera m_cCameraReplay = null;
   int m_nView = -1;
   int m_nViewReplay = -1;
   static final int _COMM_TOP = 0;
   static final int _COMM_RIGHT = 1;
   static final int _COMM_BOTTOM = 2;
   static final int _COMM_LEFT = 3;
   static final int _COMM_NONE = 4;
   static final int _COMM_RIGHT_HIDE = 5;
   static final int _COMM_LEFT_HIDE = 6;
   int m_nSlideIn = 4;
   float m_fSlideInTime = 0.33F;
   float m_fDestOriginX = 0.0F;
   float m_fDestOriginY = 0.0F;
   float m_fSlideInSpeedX = 0.0F;
   float m_fSlideInSpeedY = 0.0F;
   boolean m_bDestOriginSet = false;
   float fAnimFreq = 23.0F;
   int nMove = -1;
   static final int _POS = 0;
   static final int _ROT = 1;
   int m_iLoopMusicID = 0;
   String m_sLoopMusicName = null;
   float m_fMusicVolume = 0.0F;

   void OnChangeResolution() {
      if (this.m_nView != -1) {
         this.DeactivateView(this.m_nView);
         this.RemoveView(this.m_nView);
         this.m_nView = -1;
      }

      this.m_nView = super.AddView(this.m_cCamera, 0.0F, 0.0F, 1.0F, 1.0F);
      this.SetViewOrigin(this.m_nView, -1.0F, -1.0F);
      this.ActivateView(this.m_nView);
      this.HideCommentator();
      if (this.m_nViewReplay != -1) {
         this.DeactivateView(this.m_nViewReplay);
         this.RemoveView(this.m_nViewReplay);
         this.m_nViewReplay = -1;
      }

      this.m_nViewReplay = super.AddView(this.m_cCameraReplay, 0.0F, 0.0F, 1.0F, 1.0F);
      this.SetViewOrigin(this.m_nViewReplay, -0.4F, 0.4F);
      this.HideReplaySign();
   }

   void SetDestViewOrigin(float fViewOX, float fViewOY) {
      this.m_bDestOriginSet = true;
      this.m_fDestOriginX = fViewOX;
      this.m_fDestOriginY = fViewOY;
      this.m_fSlideInSpeedX = (this.m_fDestOriginX - this.GetViewFOriginX()) / this.m_fSlideInTime;
      this.m_fSlideInSpeedY = (this.m_fDestOriginY - this.GetViewFOriginY()) / this.m_fSlideInTime;
   }

   void ShowCommentator(int nWhere) {
      this.m_cCommentator.Show();
   }

   void StopMusicLoop() {
      if (this.m_iLoopMusicID != 0) {
         this.StopWave(this.m_iLoopMusicID);
         this.m_iLoopMusicID = 0;
         this.m_sLoopMusicName = null;
         this.DisableCallMethod("PlayMusicLoop");
      }
   }

   float GetViewFOriginY() {
      return (float)this.GetViewOriginY(this.m_nView) / GameObject.GetScreenHeight();
   }

   void CreateCameras() {
      this.m_cCamera = (Camera)this.CreateObject("Camera");
      this.m_nView = this.AddView(this.m_cCamera, 0.0F, 0.0F, 1.0F, 1.0F);
      this.ActivateView(this.m_nView);
      this.m_cCamera.SetClipNear(1.0F);
      this.m_cCamera.SetClipFar(20000.0F);
      this.m_cCamera.FromForwardUpPos(new Vector(0.0F, 0.0F, 1.0F), new Vector(0.0F, 1.0F, 0.0F), new Vector(0.0F, 0.0F, 1500.0F));
      this.m_cCameraReplay = (Camera)this.CreateObject("Camera");
      this.m_nViewReplay = this.AddView(this.m_cCameraReplay, 0.0F, 0.0F, 1.0F, 1.0F);
      this.SetViewOrigin(this.m_nViewReplay, -0.4F, 0.4F);
      this.DeactivateView(this.m_nViewReplay);
      this.m_cCameraReplay.SetClipNear(1.0F);
      this.m_cCameraReplay.SetClipFar(20000.0F);
      this.m_cCameraReplay.FromForwardUpPos(new Vector(0.0F, 0.0F, 1.0F), new Vector(0.0F, 1.0F, 0.0F), new Vector(0.0F, 1000.0F, 120.0F));
   }

   void HideReplaySign() {
      this.m_cReplaySign.EnableRendering(false);
      this.m_cReplaySign.StopAnim("");
      this.DeactivateView(this.m_nViewReplay);
      this.ActivateView(this.m_nView);
   }

   void SetLoopVolume(float fVolume) {
      if (this.m_iLoopMusicID != 0) {
         this.m_fMusicVolume = fVolume;
         this.SetWaveVolume(this.m_iLoopMusicID, fVolume);
      }
   }

   void PlayReplayMusic() {
      this.StopMusicLoop();
      this.m_fMusicVolume = SoccerGame.GetMusicVolume();
      this.m_sLoopMusicName = m_sReplayMusic;
      this.PlayMusicLoop();
   }

   void CreateReplaySign() {
      this.m_cReplaySign = (ReplaySign)this.CreateObject("ReplaySign");
      this.m_cReplaySign.LoadMesh("data/menu/Replay.3DA");
      this.m_cReplaySign.ClearFlag(4);
      this.m_cReplaySign.ClearFlag(2);
      this.AddControlObject(this.m_cReplaySign);
      this.m_cReplaySign.SetFlag(512);
      this.m_cReplaySign.SetPosition(new Vector(0.0F, 1000.0F, 0.0F));
      this.m_cReplaySign.InitAnimSeq("anim", 0, 99);
      this.m_cReplaySign.SetAnimFreq("anim", 20.0F);
      this.m_cReplaySign.SetLighting(true);
   }

   void PlayMusic(int nLevel, float fVolume) {
      this.StopMusicLoop();
      this.m_fMusicVolume = fVolume;
      this.m_sLoopMusicName = CoreLogic.GetLevelMusicName(nLevel);
      if (SoccerGame.m_bDebug) {
         GameObject.CrashLog("CommentatorModule::PlayMusic: " + this.m_sLoopMusicName + " " + this.m_fMusicVolume);
      }

      this.PlayMusicLoop();
   }

   Commentator GetCommentator() {
      return this.m_cCommentator;
   }

   void OnInputKeyDebug(int nKeyCode, boolean bKeyState, char nKeyAscii) {
      if (!bKeyState) {
         switch (nKeyCode) {
            case 59:
               this.ShowCommentator(3);
               break;
            case 60:
               this.ShowCommentator(1);
               break;
            case 61:
               this.HideCommentator();
               break;
            case 62:
               this.m_cCommentator.SayRandom(0);
         }
      }
   }

   void HideCommentator() {
      this.m_cCommentator.Hide();
   }

   public void PlayMusicLoop() {
      if (this.m_sLoopMusicName == null) {
         GameObject.LogLine("Nazwa muzyki == null");
      } else {
         if (this.m_iLoopMusicID != 0) {
            this.StopWave(this.m_iLoopMusicID);
            this.m_iLoopMusicID = 0;
         }

         this.m_iLoopMusicID = this.PlayWave(this.m_sLoopMusicName);
         if (this.m_iLoopMusicID == 0) {
            GameObject.LogLine("Nie udalo sie odpalic dzwieku:" + this.m_sLoopMusicName);
         } else {
            this.SetLoopVolume(this.m_fMusicVolume);
            GameObject.LogLine("SoccerModule::m_fMusicVolume: " + this.m_fMusicVolume);
            float fMusicDuration = this.GetWaveDuration(this.m_iLoopMusicID);
            this.CallMethodIn("PlayMusicLoop", fMusicDuration);
         }
      }
   }

   void HideCommentatorNow() {
      this.m_cCommentator.HideNow();
   }

   void ShowReplaySign() {
      this.m_cReplaySign.EnableRendering(true);
      this.m_cReplaySign.PlayAnim("anim", -1);
      this.DeactivateView(this.m_nView);
      this.ActivateView(this.m_nViewReplay);
   }

   float GetViewFOriginX() {
      return (float)this.GetViewOriginX(this.m_nView) / GameObject.GetScreenWidth();
   }

   public void OnCreate() {
      GameObject.CrashLog("OnCreate " + this);
      this.SetRenderAfterSprites(true);
      this.CreateCameras();
      this.CreateReplaySign();
      this.CreateCommentator();
      this.RegisterKeyRequest();
   }

   void SetReplayViewOrigin(float f1, float f2) {
      this.SetViewOrigin(this.m_nViewReplay, f1, f2);
   }

   void OnInputKey(int nKeyCode, boolean bKeyState, char nKeyAscii) {
      if (SoccerGame.m_bDebug) {
         this.OnInputKeyDebug(nKeyCode, bKeyState, nKeyAscii);
      }

      if (!bKeyState) {
         switch (nKeyCode) {
            case 0:
            default:
               switch (this.nMove) {
                  case 0:
                     Tools.MoveObjectByKeys(this.m_cReplaySign, nKeyCode, 0.0F);
                     Tools.ShowInfoTop(this.m_cReplaySign.GetPosition().toString(), this);
                     break;
                  case 1:
                     Vector vRot = new Vector(this.m_cCommentator.m_fRotationF, this.m_cCommentator.m_fRotationUp, 0.0F);
                     Tools.MovePointByKeys(vRot, nKeyCode, 0.0F);
                     this.m_cCommentator.RotateLocal(this.m_cCommentator.VectorWorldToLocal(Vector.Forward), -this.m_cCommentator.m_fRotationF);
                     this.m_cCommentator.RotateLocal(this.m_cCommentator.VectorWorldToLocal(Vector.Up), -this.m_cCommentator.m_fRotationUp);
                     this.m_cCommentator.m_fRotationF = vRot.fX;
                     this.m_cCommentator.m_fRotationUp = vRot.fY;
                     this.m_cCommentator.RotateLocal(this.m_cCommentator.VectorWorldToLocal(Vector.Up), this.m_cCommentator.m_fRotationUp);
                     this.m_cCommentator.RotateLocal(this.m_cCommentator.VectorWorldToLocal(Vector.Forward), this.m_cCommentator.m_fRotationF);
                     Tools.ShowInfoTop("rot f: " + vRot.fX + " rot up: " + vRot.fY, this);
               }
         }
      }
   }

   void CreateCommentator() {
      this.m_cCommentator = (Commentator)this.CreateObject("Commentator");
      this.AddControlObject(this.m_cCommentator);
      this.m_cCommentator.SetFlag(512);
      this.HideCommentatorNow();
      this.m_cCommentator.SetAnimFreq("gadanie", this.fAnimFreq);
   }

   void InitModule() {
   }

   public void OnFrame() {
      float fOriginX = this.GetViewFOriginX();
      float fOriginY = this.GetViewFOriginY();
      float fDeltaTime = GameObject.GetLastFrameTime() / 1000.0F;
      switch (this.m_nSlideIn) {
         case 0:
            fOriginY += this.m_fSlideInSpeedY * fDeltaTime;
            if (fOriginY <= this.m_fDestOriginY) {
               fOriginY = this.m_fDestOriginY;
               this.m_nSlideIn = 4;
            }

            this.SetViewOrigin(this.m_nView, fOriginX, fOriginY);
            break;
         case 1:
            fOriginX += this.m_fSlideInSpeedX * fDeltaTime;
            if (fOriginX <= this.m_fDestOriginX) {
               fOriginX = this.m_fDestOriginX;
               this.m_nSlideIn = 4;
            }

            fOriginY += this.m_fSlideInSpeedY * fDeltaTime;
            if (fOriginY >= this.m_fDestOriginY) {
               fOriginY = this.m_fDestOriginY;
               this.m_nSlideIn = 4;
            }

            this.SetViewOrigin(this.m_nView, fOriginX, fOriginY);
         case 2:
         case 4:
         default:
            break;
         case 3:
            fOriginX += this.m_fSlideInSpeedX * fDeltaTime;
            if (fOriginX >= this.m_fDestOriginX) {
               fOriginX = this.m_fDestOriginX;
               this.m_nSlideIn = 4;
            }

            fOriginY += this.m_fSlideInSpeedY * fDeltaTime;
            if (fOriginY >= this.m_fDestOriginY) {
               fOriginY = this.m_fDestOriginY;
               this.m_nSlideIn = 4;
            }

            this.SetViewOrigin(this.m_nView, fOriginX, fOriginY);
            break;
         case 5:
            fOriginX += this.m_fSlideInSpeedX * fDeltaTime;
            if (fOriginX >= this.m_fDestOriginX) {
               fOriginX = this.m_fDestOriginX;
               this.m_nSlideIn = 4;
            }

            fOriginY += this.m_fSlideInSpeedY * fDeltaTime;
            if (fOriginY <= this.m_fDestOriginY) {
               fOriginY = this.m_fDestOriginY;
               this.m_nSlideIn = 4;
            }

            this.SetViewOrigin(this.m_nView, fOriginX, fOriginY);
            break;
         case 6:
            fOriginX += this.m_fSlideInSpeedX * fDeltaTime;
            if (fOriginX <= this.m_fDestOriginX) {
               fOriginX = this.m_fDestOriginX;
               this.m_nSlideIn = 4;
            }

            fOriginY += this.m_fSlideInSpeedY * fDeltaTime;
            if (fOriginY <= this.m_fDestOriginY) {
               fOriginY = this.m_fDestOriginY;
               this.m_nSlideIn = 4;
            }

            this.SetViewOrigin(this.m_nView, fOriginX, fOriginY);
      }
   }
}
