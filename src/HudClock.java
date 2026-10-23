public class HudClock extends UIStatic {
   void Update(Vector vTime, boolean bEnding) {
      int nMin = (int)vTime.fX;
      int nSec = (int)vTime.fY;
      int nSSec = (int)vTime.fZ;
      String sMin = "";
      String sSec = "";
      if (nMin < 10) {
         sMin = "0";
      }

      sMin = sMin + String.valueOf(nMin);
      if (nSec < 10) {
         sSec = "0";
      }

      sSec = sSec + String.valueOf(nSec);
      this.SetText(sMin + ":" + sSec);
      if (bEnding) {
         this.SetTextColor(1.0F, 0.0F, 0.0F, 1.0F);
      } else {
         this.SetTextColor(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   void Init() {
      this.Update(new Vector(), false);
   }
}
