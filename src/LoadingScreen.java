public class LoadingScreen extends SoccerUserInterface {
   UIProgressBar m_cProgress = null;

   void OnLoadingProgress(float fProgress) {
      this.m_cProgress.SetProgressPos((int)(100.0F * fProgress));
      this.ForceRender();
   }

   LoadingScreen() {
      super.m_sFiles = new String[]{"data\\menu\\scr\\Loading640.scr", "data\\menu\\scr\\Loading.scr", "data\\menu\\scr\\Loading1024.scr"};
   }

   public void OnInit() {
      super.OnInit();
      SoccerGame.m_cLoadingScreen = this;
      this.m_cProgress = (UIProgressBar)this.GetElem("ID_PROGRESS");
      this.m_cProgress.Init(1, 100);
   }

   public void Show() {
      this.OnLoadingProgress(0.0F);
      super.Show();
   }
}
