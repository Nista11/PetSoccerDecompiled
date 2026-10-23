public class MovieWindow extends Window {
   void OnMovieFinished() {
      if (super.module != null) {
         ((MovieModule)super.module).CallMethodIn("MovieFinished", 0.0F);
      }
   }
}
