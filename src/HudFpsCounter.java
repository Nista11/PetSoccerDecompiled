public class HudFpsCounter extends UIStatic {
   float fPrevTime = 0.0F;
   int nFrameCount = 0;
   int nLastFramesNum = 25;
   float[] fLastFrames = new float[this.nLastFramesNum];

   public void OnInit() {
      super.OnInit();
      if (SoccerGame.m_bShowFPS) {
         this.Show();
      } else {
         this.Hide();
      }
   }

   public void OnFrame() {
      if (SoccerGame.m_bShowFPS) {
         float fTime = this.GetTime();
         if (this.fPrevTime == 0.0F) {
            this.fPrevTime = fTime;
         }

         float fDTime = fTime - this.fPrevTime;
         float fFps = 0.0F;
         if (fDTime != 0.0F) {
            fFps = 1.0F / fDTime;
            this.fLastFrames[this.nFrameCount % this.nLastFramesNum] = fFps;
            if (this.nFrameCount > this.nLastFramesNum) {
               fFps = 0.0F;

               for (int i = 0; i < this.nLastFramesNum; i++) {
                  fFps += this.fLastFrames[i];
               }

               fFps /= this.nLastFramesNum;
            }
         }

         fFps *= 100.0F;
         fFps = (float)Math.floor(fFps);
         fFps /= 100.0F;
         this.fPrevTime = fTime;
         this.SetText("FPS: " + fFps);
         super.OnFrame();
      }
   }
}
