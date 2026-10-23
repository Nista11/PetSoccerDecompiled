public class UITexture {
   int m_nId = 0;
   String m_sFileName = null;
   float m_fWidth = 0.0F;
   float m_fHeight = 0.0F;
   Rect m_rRect = null;
   UIWindow m_cWindow = null;

   void SetRect(float fWidth, float fHeight, float fLeft, float fTop, float fRight, float fBottom) {
      this.m_fWidth = fWidth;
      this.m_fHeight = fHeight;
      this.m_rRect = new Rect(fLeft, fTop, fRight, fBottom);
   }

   void SetRect(float fWidth, float fHeight, Rect cRect) {
      this.m_fWidth = fWidth;
      this.m_fHeight = fHeight;
      this.m_rRect = new Rect(cRect.fLeft, cRect.fTop, cRect.fRight, cRect.fBottom);
   }

   Rect GetLogicRect() {
      if (this.m_rRect == null) {
         return null;
      }

      float fLeft = this.m_rRect.fLeft / this.m_fWidth;
      float fTop = this.m_rRect.fTop / this.m_fHeight;
      float fRight = fLeft + (this.m_rRect.fRight - this.m_rRect.fLeft) / this.m_fWidth;
      float fBottom = fTop + (this.m_rRect.fBottom - this.m_rRect.fTop) / this.m_fHeight;
      return new Rect(fLeft, fTop, fRight, fBottom);
   }

   UITexture(UIWindow cWnd) {
      this.m_cWindow = cWnd;
   }

   UITexture(String sFileName, float fWidth, float fHeight, float fLeft, float fTop, float fRight, float fBottom) {
      this.m_sFileName = sFileName;
      this.m_fWidth = fWidth;
      this.m_fHeight = fHeight;
      this.m_rRect = new Rect(fLeft, fTop, fRight, fBottom);
   }

   void CopyTexture(UITexture cTex) {
      if (cTex.m_sFileName != null) {
         this.m_sFileName = new String(cTex.m_sFileName);
         this.m_nId = this.m_cWindow.AddTexture(this.m_sFileName);
         this.CopyParams(cTex);
      }
   }

   boolean Equal(UITexture cTex) {
      if (cTex == null) {
         return false;
      } else if (!this.m_sFileName.equals(cTex.m_sFileName)) {
         return false;
      } else {
         return (this.m_rRect == null || cTex.m_rRect != null) && (cTex.m_rRect == null || this.m_rRect != null)
            ? this.m_rRect == null
               || cTex.m_rRect == null
               || this.m_fWidth == cTex.m_fWidth
                  && this.m_fHeight == cTex.m_fHeight
                  && this.m_rRect.fLeft == cTex.m_rRect.fLeft
                  && this.m_rRect.fTop == cTex.m_rRect.fTop
                  && this.m_rRect.fRight == cTex.m_rRect.fRight
                  && this.m_rRect.fBottom == cTex.m_rRect.fBottom
            : false;
      }
   }

   void CopyParams(UITexture cTex) {
      if (cTex.m_rRect != null) {
         this.m_fWidth = cTex.m_fWidth;
         this.m_fHeight = cTex.m_fHeight;
         new Rect();
         this.SetRect(cTex.m_fWidth, cTex.m_fHeight, cTex.m_rRect);
      }
   }
}
