import java.io.DataInputStream;
import java.io.DataOutputStream;

class Curve {
   public static final byte CLASS_NONE = 0;
   public static final byte CLASS_SPLINE = 1;
   public static final byte CLASS_CAR_SETTING_SPLINE = 2;
   float[] data;
   float minx;
   float maxx;
   float miny;
   float maxy;
   int samples;
   String name;

   Curve() {
      this.minx = this.miny = -1.0F;
      this.maxx = this.maxy = 1.0F;
      this.samples = 10;
      this.name = "curve";
   }

   byte GetType() {
      return 0;
   }

   void Write(DataOutputStream s) {
      GameObject.CrashLog("Attempt to write abstract curve\n");
   }

   float Eval(float x) {
      if (x < this.minx) {
         return this.data[0];
      }

      if (x > this.maxx) {
         return this.data[this.samples - 1];
      }

      float r = x - this.minx;
      int i = this.samples * (int)(r / (this.maxx - this.minx));
      float f = r - (int)r;
      return this.data[i] * (1.0F - f) + this.data[i + 1] * f;
   }

   void Build(int samples) {
      this.data = new float[samples];
      float step = (this.maxx - this.minx) / samples;

      for (int i = 0; i < samples; i++) {
         this.data[i] = this.Sample(i * step + this.minx);
      }
   }

   void Read(DataInputStream s) {
      GameObject.CrashLog("Attempt to load abstract curve\n");
   }

   float Sample(float x) {
      GameObject.CrashLog("Attempt to sample abstract curve\n");
      return 0.0F;
   }
}
