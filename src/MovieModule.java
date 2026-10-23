public class MovieModule extends Module {
   LogoWindow Splash = null;
   MovieWindow screen = null;
   boolean bMoviePlaying = false;
   int nCurAvi = 0;
   int nAviCount;
   String[] m_sIntroMovies = new String[]{"data/avi/techland.avi"};
   String[] m_sOutroMovies = new String[]{"data/avi/techland.avi"};
   static final int _STATE_INTRO = 0;
   static final int _STATE_OUTRO = 1;
   int m_nState = 0;

   void PlayOutro() {
      this.m_nState = 1;
      this.nAviCount = this.m_sOutroMovies.length;
      this.nCurAvi = 0;
      this.PlayAvi(this.nCurAvi);
   }

   void MovieFinished() {
      this.DisableCallMethod("MoveFinished");
      this.DisableCallMethod("EndLogo");
      if (this.bMoviePlaying) {
         this.screen.StopAVI();
         this.bMoviePlaying = false;
         this.nCurAvi++;
         if (this.nCurAvi < this.nAviCount) {
            this.PlayAvi(this.nCurAvi);
         } else {
            this.CallMethodIn("EndLogo", 0.0F);
         }
      }
   }

   void LoadGame() {
      if (this.m_nState == 0) {
         SoccerGame.game.EndIntroMovies();
      }
   }

   void SplashScreen() {
      this.screen.Hide();
      this.Splash.Show();
      this.ForceRender();
   }

   void DestroyScreen() {
      if (this.screen != null) {
         this.RemoveSprite(this.screen);
         this.screen.delete();
         this.screen = null;
      }
   }

   void EndLogo() {
      this.DisableCallMethod("MoveFinished");
      this.DisableCallMethod("EndLogo");
      this.UnregisterKeyRequest();
      this.LoadGame();
   }

   void OnCreate() {
      this.screen = (MovieWindow)this.CreateObject("MovieWindow");
      this.AddSprite(this.screen);
      this.screen.SetSize(new Vector(GameObject.GetScreenWidth(), GameObject.GetScreenHeight(), 0.0F));
      this.screen.Show();
      this.screen.SetModule(this);
      int nTex = this.screen.AddTexture("data/Textures/black.png");
      this.screen.SetTexture(nTex, new Rect(0.0F, 0.0F, 1.0F, 1.0F));
      this.screen.SetPos(new Vector());
      this.RegisterKeyRequest();
      this.PlayAvi(this.nCurAvi);
      this.nAviCount = this.m_sIntroMovies.length;
      this.Splash = (LogoWindow)this.CreateObject("LogoWindow");
      this.AddSprite(this.Splash);
      this.Splash.Init(this);
      this.Splash.Hide();
   }

   void OnInputKey(int nKeyCode, boolean bKeyState, char nKeyAscii) {
      if (!bKeyState && (nKeyCode == 1 || nKeyCode == 57)) {
         if (this.bMoviePlaying) {
            this.CallMethodIn("MovieFinished", 0.0F);
         } else {
            this.CallMethodIn("EndLogo", 0.0F);
         }
      }
   }

   void PlayAvi(int nAvi) {
      String[] sAviFiles = null;
      if (this.m_nState == 0) {
         sAviFiles = this.m_sIntroMovies;
      } else {
         sAviFiles = this.m_sOutroMovies;
      }

      if (sAviFiles.length != 0 && !SoccerGame.m_bDebug) {
         this.bMoviePlaying = true;
         String sAviFile = sAviFiles[nAvi];
         this.screen.Show();
         this.screen.PlayAVI(sAviFile, 0);
      } else {
         this.CallMethodIn("EndLogo", 0.0F);
      }
   }
}
