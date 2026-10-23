public class UIElement {
   int nID = 0;
   int nIDExtra = 0;
   int nFlags;
   String sUncheckedTex;
   String sCheckedTex;
   String sDisabledTex;
   String sHighlightedTex;
   String sText;
   Vector vPos;
   Vector vSize;
   Rect rUncheckedTex;
   Rect rCheckedTex;
   Rect rDisabledTex;
   Rect rHighlightedTex;

   UIElement(int nIdP, int nIdExtraP, Vector vP, Vector vS, String sTex1, String sTex2, String sTex3, String sTex4, int nFlagsP, String sTxt) {
      this.nID = nIdP;
      this.nIDExtra = nIdExtraP;
      this.sUncheckedTex = sTex1;
      this.sCheckedTex = sTex2;
      this.sDisabledTex = sTex3;
      this.sHighlightedTex = sTex4;
      this.nFlags = nFlagsP;
      this.sText = sTxt;
      this.vPos = vP;
      this.vSize = vS;
      this.rUncheckedTex = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
      this.rCheckedTex = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
      this.rDisabledTex = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
      this.rHighlightedTex = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
   }

   UIElement(
      int nIdP,
      int nIdExtraP,
      Vector vP,
      Vector vS,
      String sTex1,
      Rect rTex1,
      String sTex2,
      Rect rTex2,
      String sTex3,
      Rect rTex3,
      String sTex4,
      Rect rTex4,
      int nFlagsP,
      String sTxt
   ) {
      this.nID = nIdP;
      this.nIDExtra = nIdExtraP;
      this.sUncheckedTex = sTex1;
      this.rUncheckedTex = rTex1;
      this.sCheckedTex = sTex2;
      this.rCheckedTex = rTex2;
      this.sDisabledTex = sTex3;
      this.rDisabledTex = rTex3;
      this.sHighlightedTex = sTex4;
      this.rHighlightedTex = rTex4;
      this.nFlags = nFlagsP;
      this.sText = sTxt;
      this.vPos = vP;
      this.vSize = vS;
   }

   UIElement(int nIdP, int nIdExtraP, Vector vP, Vector vS, String sTex1, Rect rTex1, String sTex2, Rect rTex2, int nFlagsP) {
      this.nID = nIdP;
      this.nIDExtra = nIdExtraP;
      this.sUncheckedTex = sTex1;
      this.rUncheckedTex = rTex1;
      this.sCheckedTex = sTex2;
      this.rCheckedTex = rTex2;
      this.nFlags = nFlagsP;
      this.vPos = vP;
      this.vSize = vS;
   }

   UIElement() {
      this.nID = 0;
      this.nIDExtra = 0;
      this.rUncheckedTex = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
      this.rCheckedTex = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
      this.rDisabledTex = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
      this.rHighlightedTex = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
      this.sUncheckedTex = "";
      this.sCheckedTex = "";
      this.sDisabledTex = "";
      this.sHighlightedTex = "";
      this.nFlags = 8;
      this.vPos = new Vector();
      this.vSize = new Vector();
   }
}
