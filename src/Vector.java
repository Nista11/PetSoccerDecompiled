import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

class Vector {
   float fX;
   float fY;
   float fZ;
   static Vector Up = new Vector(0.0F, 1.0F, 0.0F);
   static Vector Down = new Vector(0.0F, -1.0F, 0.0F);
   static Vector Right = new Vector(1.0F, 0.0F, 0.0F);
   static Vector Left = new Vector(-1.0F, 0.0F, 0.0F);
   static Vector Forward = new Vector(0.0F, 0.0F, 1.0F);
   static Vector Backward = new Vector(0.0F, 0.0F, -1.0F);
   static Vector Zero = new Vector();

   boolean ReadFromDisk(DataInputStream in) {
      try {
         this.fX = in.readFloat();
         this.fY = in.readFloat();
         this.fZ = in.readFloat();
         return true;
      } catch (IOException e) {
         GameObject.LogLine("Vector::ReadFromDisk() error !!!");
         return false;
      }
   }

   Vector Negate2() {
      return new Vector(-this.fX, -this.fY, -this.fZ);
   }

   void Set(Vector vect) {
      this.fX = vect.fX;
      this.fY = vect.fY;
      this.fZ = vect.fZ;
   }

   void Set(float x, float y, float z) {
      this.fX = x;
      this.fY = y;
      this.fZ = z;
   }

   void Add(Vector vRight, Vector vResult) {
      vResult.fX = this.fX + vRight.fX;
      vResult.fY = this.fY + vRight.fY;
      vResult.fZ = this.fZ + vRight.fZ;
   }

   void Add(Vector vRight) {
      this.fX = this.fX + vRight.fX;
      this.fY = this.fY + vRight.fY;
      this.fZ = this.fZ + vRight.fZ;
   }

   Vector Mul2(float fValue) {
      return new Vector(this.fX * fValue, this.fY * fValue, this.fZ * fValue);
   }

   static boolean sWriteToDisk(DataOutputStream out, Vector v) {
      try {
         if (v == null) {
            out.writeBoolean(false);
            return true;
         } else {
            out.writeBoolean(true);
            out.writeFloat(v.fX);
            out.writeFloat(v.fY);
            out.writeFloat(v.fZ);
            return true;
         }
      } catch (IOException e) {
         GameObject.LogLine("Vector::sWriteToDisk() error !!!");
         return false;
      }
   }

   void Sub(Vector vRight) {
      this.fX = this.fX - vRight.fX;
      this.fY = this.fY - vRight.fY;
      this.fZ = this.fZ - vRight.fZ;
   }

   void Sub(Vector vRight, Vector vResult) {
      vResult.fX = this.fX - vRight.fX;
      vResult.fY = this.fY - vRight.fY;
      vResult.fZ = this.fZ - vRight.fZ;
   }

   static Vector Cross(Vector v1, Vector v2) {
      return new Vector(v1.fY * v2.fZ - v2.fY * v1.fZ, v1.fZ * v2.fX - v2.fZ * v1.fX, v1.fX * v2.fY - v2.fX * v1.fY);
   }

   Vector Cross(Vector v1) {
      return new Vector(this.fY * v1.fZ - v1.fY * this.fZ, this.fZ * v1.fX - v1.fZ * this.fX, this.fX * v1.fY - v1.fX * this.fY);
   }

   void Mul(Vector vRight, Vector vResult) {
      vResult.fX = this.fX * vRight.fX;
      vResult.fY = this.fY * vRight.fY;
      vResult.fZ = this.fZ * vRight.fZ;
   }

   void Mul(float fValue, Vector vResult) {
      vResult.fX = this.fX * fValue;
      vResult.fY = this.fY * fValue;
      vResult.fZ = this.fZ * fValue;
   }

   void Mul(float fValue) {
      this.fX *= fValue;
      this.fY *= fValue;
      this.fZ *= fValue;
   }

   float Distance2(Vector right) {
      Vector v = new Vector(right.fX - this.fX, right.fY - this.fY, right.fZ - this.fZ);
      return v.Len2();
   }

   Vector Sub2(Vector v) {
      return new Vector(this.fX - v.fX, this.fY - v.fY, this.fZ - v.fZ);
   }

   static float Dot(Vector v1, Vector v2) {
      return v1.fX * v2.fX + v1.fY * v2.fY + v1.fZ * v2.fZ;
   }

   float Dot(Vector v1) {
      return v1.fX * this.fX + v1.fY * this.fY + v1.fZ * this.fZ;
   }

   float Len() {
      return (float)Math.sqrt(this.fX * this.fX + this.fY * this.fY + this.fZ * this.fZ);
   }

   boolean IsEqual(Vector vect) {
      return vect.fX == this.fX && vect.fY == this.fY && vect.fZ == this.fZ;
   }

   public String toString() {
      return "(" + this.fX + ", " + this.fY + ", " + this.fZ + ")";
   }

   Vector() {
      this.fX = 0.0F;
      this.fY = 0.0F;
      this.fZ = 0.0F;
   }

   Vector(float x, float y, float z) {
      this.fX = x;
      this.fY = y;
      this.fZ = z;
   }

   Vector(Vector v) {
      this.fX = v.fX;
      this.fY = v.fY;
      this.fZ = v.fZ;
   }

   Vector(MapInputStream cStream) throws IOException {
      this.fX = cStream.readFloat();
      this.fY = cStream.readFloat();
      this.fZ = cStream.readFloat();
   }

   void Zero() {
      this.fX = this.fY = this.fZ = 0.0F;
   }

   float Len2() {
      return this.fX * this.fX + this.fY * this.fY + this.fZ * this.fZ;
   }

   void Normalize() {
      float fLen = (float)Math.sqrt(this.fX * this.fX + this.fY * this.fY + this.fZ * this.fZ);
      if (fLen != 0.0F) {
         this.fX /= fLen;
         this.fY /= fLen;
         this.fZ /= fLen;
      }
   }

   boolean WriteToDisk(DataOutputStream out) {
      try {
         out.writeFloat(this.fX);
         out.writeFloat(this.fY);
         out.writeFloat(this.fZ);
         return true;
      } catch (IOException e) {
         GameObject.LogLine("Vector::WriteToDisk() error !!!");
         return false;
      }
   }

   void Negate() {
      this.fX = -this.fX;
      this.fY = -this.fY;
      this.fZ = -this.fZ;
   }

   void Negate(Vector v) {
      this.fX = -v.fX;
      this.fY = -v.fY;
      this.fZ = -v.fZ;
   }

   Vector Normalize2() {
      return new Vector(this).Mul2(1.0F / this.Len());
   }

   static Vector sReadFromDisk(DataInputStream in) {
      Vector v = null;

      try {
         if (!in.readBoolean()) {
            return v;
         }

         v = new Vector();
         v.fX = in.readFloat();
         v.fY = in.readFloat();
         v.fZ = in.readFloat();
         return v;
      } catch (IOException e) {
         GameObject.LogLine("Vector::sReadFromDisk() error !!!");
         return null;
      }
   }

   Vector Add2(Vector v) {
      return new Vector(this.fX + v.fX, this.fY + v.fY, this.fZ + v.fZ);
   }

   float Distance(Vector right) {
      return (float)Math.sqrt(
         (right.fX - this.fX) * (right.fX - this.fX) + (right.fY - this.fY) * (right.fY - this.fY) + (right.fZ - this.fZ) * (right.fZ - this.fZ)
      );
   }
}
