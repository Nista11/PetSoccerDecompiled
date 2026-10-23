public class FXKick extends FX {
   FXKick() {
      this.Sequence("FXKick");
      this.SeqDuration(150.0);
      this.Expl();
      this.Texture("FXKickTex");
      this.Duration(150.0);
      this.BlendMode(1);
      this.RandomAnimSize();
      this.v(50.0, 100.0);
      this.v(150.0, 200.0);
      this.Position();
      this.v(0.0, 40.0, 0.0);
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
      this.v(0.0, 40.0, 0.0);
      this.Alpha();
      this.v(0.5);
      this.v(0.0);
   }
}
