import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

class CurveSpline extends Curve {
   float[] knots;
   int n_knots = 0;

   void AddKnot(float x, float y) {
      if (this.knots == null || this.knots.length / 2 <= this.n_knots) {
         float[] new_knots = new float[this.knots == null ? 8 : this.knots.length + 8];

         for (int i = 0; i < this.n_knots * 2; i++) {
            new_knots[i] = this.knots[i];
         }

         this.knots = new_knots;
      }

      int i = 0;

      while (i < this.n_knots && x > this.knots[2 * i]) {
         i++;
      }

      GameObject.LogLine("1st larger: " + i);
      if (i < this.n_knots) {
         for (int j = this.n_knots; j > i; j--) {
            this.knots[j * 2] = this.knots[(j - 1) * 2];
            this.knots[j * 2 + 1] = this.knots[(j - 1) * 2 + 1];
         }
      }

      this.knots[i * 2] = x;
      this.knots[i * 2 + 1] = y;
      this.n_knots++;
   }

   CurveSpline() {
      this.AddKnot(-1.0F, 0.0F);
      this.AddKnot(-1.0F, 0.0F);
      this.AddKnot(-0.5F, 0.5F);
      this.AddKnot(-0.3F, 0.8F);
      this.AddKnot(0.3F, -0.8F);
      this.AddKnot(0.5F, -0.5F);
      this.AddKnot(1.0F, 0.0F);
      this.AddKnot(1.0F, 0.0F);
   }

   byte GetType() {
      return 1;
   }

   void DeleteKnot(int k) {
      if (k >= 0 && k < this.n_knots && this.n_knots > 4) {
         for (int i = k; i < this.n_knots - 1; i++) {
            this.knots[i * 2] = this.knots[(i + 1) * 2];
            this.knots[i * 2 + 1] = this.knots[(i + 1) * 2 + 1];
         }

         this.n_knots += -1;
         float[] new_knots = new float[this.n_knots * 2];

         for (int j = 0; j < this.n_knots; j++) {
            new_knots[j * 2] = this.knots[j * 2];
            new_knots[j * 2 + 1] = this.knots[j * 2 + 1];
         }

         this.knots = new_knots;
      }
   }

   int GetClosestKnot(double x, double y) {
      int closest = -1;
      float dist = 1.0E10F;

      for (int i = 0; i < this.n_knots; i++) {
         double d = Math.sqrt(Math.pow(x - this.knots[i * 2], 2.0) + Math.pow(y - this.knots[i * 2 + 1], 2.0));
         if (d < dist) {
            closest = i;
            dist = (float)d;
         }
      }

      return closest;
   }

   void Write(DataOutputStream s) {
      try {
         s.writeShort(this.n_knots);

         for (int i = 0; i < this.n_knots * 2; i++) {
            s.writeFloat(this.knots[i]);
         }
      } catch (IOException e) {
         GameObject.CrashLog("Error writing curve data: curve spline\n");
      }
   }

   void SetKnotPos(int k, float x, float y) {
      if (k >= 0 && k < this.n_knots) {
         this.knots[k * 2] = x;
         this.knots[k * 2 + 1] = y;
      }
   }

   void Read(DataInputStream s) {
      try {
         this.n_knots = s.readUnsignedShort();
         if (this.n_knots < 4) {
            GameObject.CrashLog("Error in spline curve: insufficient number of knots\n");
         }

         this.knots = new float[this.n_knots * 2];

         for (int i = 0; i < this.n_knots * 2; i++) {
            this.knots[i] = s.readFloat();
         }
      } catch (IOException e) {
         GameObject.CrashLog("Error reading curve data: curve spline\n");
      }
   }

   float Sample(float x) {
      int i = 0;

      while (i < this.n_knots && this.knots[i * 2] < x) {
         i++;
      }

      if (i < 2) {
         return this.knots[1];
      }

      if (i > this.n_knots - 2) {
         return this.knots[(this.n_knots - 1) * 2 + 1];
      }

      float xx = (x - this.knots[(i - 1) * 2]) / (this.knots[i * 2] - this.knots[(i - 1) * 2]);
      return Tools.spline(xx, this.knots[(i - 2) * 2 + 1], this.knots[(i - 1) * 2 + 1], this.knots[i * 2 + 1], this.knots[(i + 1) * 2 + 1]);
   }
}
