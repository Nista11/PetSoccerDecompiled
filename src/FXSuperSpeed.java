public class FXSuperSpeed extends FX {
   FXSuperSpeed() {
      this.Sequence("FXSuperSpeed");
      this.SeqDuration(400.0);
      this.Expl();
      this.Texture("FXSmokeTex");
      this.Duration(400.0);
      this.TowardsToCamera(1);
      this.BlendMode(0);
      this.Position();
      this.v(0.0, 10.0, 0.0);
      this.v(0.0, 40.0, 0.0);
      this.RandomRotation();
      this.v(0.0, 0.0, 0.0);
      this.v(0.0, 0.0, 180.0);
      this.Size();
      this.v(90.0, 90.0);
      this.v(200.0, 200.0);
      this.Alpha();
      this.v(1.0);
      this.v(0.5);
      this.v(1.0);
      this.v(0.0);
   }
}
