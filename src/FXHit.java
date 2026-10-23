public class FXHit extends FX {
   FXHit() {
      this.Sequence("FXHit");
      this.SeqDuration(150.0);
      this.Expl();
      this.Texture("FXHitTex");
      this.Duration(150.0);
      this.BlendMode(1);
      this.RandomAnimSize();
      this.v(100.0, 150.0);
      this.v(200.0, 300.0);
      this.Position();
      this.v(0.0, 60.0, 0.0);
      this.Alpha();
      this.v(1.0);
      this.v(1.0);
      this.v(0.0);
      this.RandomRotation();
      this.v(0.0, 0.0, 0.0);
      this.v(0.0, 0.0, 90.0);
      this.Expl();
      this.Texture("FXGlowTex");
      this.Duration(50.0);
      this.BlendMode(1);
      this.Size();
      this.v(600.0, 600.0);
      this.Position();
      this.v(0.0, 60.0, 0.0);
      this.Alpha();
      this.v(1.0);
      this.v(0.0);
   }
}
