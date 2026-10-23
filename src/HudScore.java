public class HudScore extends UIStatic {
   UIStatic cNumbers = null;

   void Update(int nLeft, int nRight) {
      this.SetText(Text.Get("&HudScore&"));
      this.cNumbers.SetText(nLeft + " : " + nRight);
   }

   void Init() {
      this.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_TOP);
      this.cNumbers = (UIStatic)this.GetElem("ID_SCORE_NUMBERS");
      if (this.cNumbers == null) {
         GameObject.CrashLog("[Error]HudScore.Init() brak elementu ID_SCORE_NUMBERS\n");
      } else {
         this.cNumbers.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_MIDDLE);
      }

      this.Update(0, 0);
   }

   public void delete() {
      this.cNumbers = null;
      super.delete();
   }
}
