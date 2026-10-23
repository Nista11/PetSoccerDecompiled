class Matrix {
   float[] aMatrix = new float[16];

   Vector GetBaseY() {
      return new Vector(this.aMatrix[4], this.aMatrix[5], this.aMatrix[6]);
   }

   void SetPos(Vector Base) {
      this.aMatrix[12] = Base.fX;
      this.aMatrix[13] = Base.fY;
      this.aMatrix[14] = Base.fZ;
   }

   void SetBaseZ(Vector Base) {
      this.aMatrix[8] = Base.fX;
      this.aMatrix[9] = Base.fY;
      this.aMatrix[10] = Base.fZ;
   }

   void SetBaseX(Vector Base) {
      this.aMatrix[0] = Base.fX;
      this.aMatrix[1] = Base.fY;
      this.aMatrix[2] = Base.fZ;
   }

   Vector GetBaseZ() {
      return new Vector(this.aMatrix[8], this.aMatrix[9], this.aMatrix[10]);
   }

   Vector GetBaseX() {
      return new Vector(this.aMatrix[0], this.aMatrix[1], this.aMatrix[2]);
   }

   Vector GetPos() {
      return new Vector(this.aMatrix[12], this.aMatrix[13], this.aMatrix[14]);
   }

   void Identity() {
      for (int i = 0; i < 4; i++) {
         for (int j = 0; j < 4; j++) {
            if (i == j) {
               this.aMatrix[4 * i + j] = 1.0F;
            } else {
               this.aMatrix[4 * i + j] = 0.0F;
            }
         }
      }
   }

   void SetBaseY(Vector Base) {
      this.aMatrix[4] = Base.fX;
      this.aMatrix[5] = Base.fY;
      this.aMatrix[6] = Base.fZ;
   }
}
