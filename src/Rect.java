class Rect {
   float fLeft;
   float fRight;
   float fTop;
   float fBottom;

   Rect() {
      this.fLeft = 0.0F;
      this.fRight = 0.0F;
      this.fTop = 0.0F;
      this.fBottom = 0.0F;
   }

   Rect(float Left, float Top, float Right, float Bottom) {
      this.fLeft = Left;
      this.fTop = Top;
      this.fRight = Right;
      this.fBottom = Bottom;
   }
}
