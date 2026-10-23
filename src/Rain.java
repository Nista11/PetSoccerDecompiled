public class Rain extends FX {
   Rain() {
      this.Rain("Rain_Effect");
      this.Texture("RainTexture");
      this.Alpha();
      this.v(0.5);
      this.Size();
      this.v(30.0, 60.0);
      this.Density(1.0);
      this.Direction(new Vector(0.0F, -1.0F, 0.0F));
      this.Speed(300.0);
      this.DirVariation(new Vector(0.0F, 0.0F, 0.0F));
      this.BoxScaleFactor(new Vector(1000.0F, 1500.0F, 1000.0F));
      this.Rain("Snow_Effect");
      this.Texture("SnowTexture");
      this.Alpha();
      this.v(0.7);
      this.Size();
      this.v(110.0, 60.0);
      this.Density(1.0);
      this.Direction(new Vector(2.0F, -1.0F, 2.0F));
      this.Speed(50.0);
      this.DirVariation(new Vector(0.3F, 0.3F, 0.3F));
      this.BoxScaleFactor(new Vector(1500.0F, 2500.0F, 1500.0F));
      this.Rain("Sand_Effect");
      this.Texture("SandTexture");
      this.Alpha();
      this.v(0.5);
      this.Size();
      this.v(10.0, 40.0);
      this.Density(1.0);
      this.Direction(new Vector(0.0F, 1.0F, 0.0F));
      this.Speed(150.0);
      this.DirVariation(new Vector(0.1F, 0.1F, 0.1F));
      this.BoxScaleFactor(new Vector(600.0F, 600.0F, 600.0F));
      this.Rain("Rocks_Effect");
      this.Texture("RainTexture");
      this.Alpha();
      this.v(0.85);
      this.Size();
      this.v(40.0, 200.0);
      this.Density(1.0);
      this.Direction(new Vector(0.0F, -1.0F, 0.0F));
      this.Speed(350.0);
      this.DirVariation(new Vector(0.0F, 0.0F, 0.0F));
      this.BoxScaleFactor(new Vector(750.0F, 1500.0F, 750.0F));
   }
}
