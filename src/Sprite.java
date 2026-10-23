import java.util.StringTokenizer;

public class Sprite extends GameObject {
   static final int _MOVIE_MODE_FULLSCREEN = 2;
   static final int _MOVIE_MODE_STRECH = 1;
   static final int _MOVIE_MODE_CENTER = 0;
   static int m_nLineCnt = 1;

   public native boolean ProcessingKb();

   public native float GetRotation();

   public native float GetAlpha();

   public native void SetSize(Vector var1);

   public native void ClearCaptureMouse();

   void DisplayTextFitSize(String sText) {
      this.DisplayTextFitSizeWithMargin(sText, new Vector());
   }

   public void SetTextColorV(Vector color) {
      this.SetTextColor(color.fX, color.fY, color.fZ, 1.0F);
   }

   public native void PlayAVI(String var1, int var2);

   public native void SetBlendingMode(int var1);

   void DisplayTextFitSizeWithMargin(String sText, Vector vMargin) {
      Vector vTextSize = this.GetTextExtent(sText);
      vTextSize.fX = vTextSize.fX + 2.0F * vMargin.fX;
      vTextSize.fY = vTextSize.fY + 2.0F * vMargin.fY;
      this.SetSize(vTextSize);
      this.DisplayText(sText);
   }

   public native void SetPos(Vector var1);

   public native void SetTextPosFlags(int var1);

   public final native void SetBackgroundMaterial(String var1);

   public final native void SetTextMaterial(String var1);

   public native void Hide();

   public native void SetTextColor(float var1, float var2, float var3, float var4);

   public native void StopAVI();

   public native boolean HasTexture();

   public native boolean IsVisible();

   public native void AddChild(Sprite var1);

   public native void SetNoTexture();

   public native void ProcessKb(boolean var1);

   public native int GetBackgroundHeight();

   public native void MoveTop();

   public native boolean CanProcessCapturedMouse();

   public native void CallOnFrameWhileHidden(boolean var1);

   public native boolean SetFont(String var1);

   public int DisplayTextJustify(String sText, float fMaxLineWidth) {
      String sTextToDisplay = this.GetTextJustify(sText, fMaxLineWidth);
      this.SetTextPosFlags(ESpriteText.MULTILINE);
      this.DisplayText(sTextToDisplay);
      return m_nLineCnt;
   }

   public native void SetAlpha(float var1);

   public native boolean ProcessingJoy();

   public final native void SetSpriteMaterial(String var1);

   public native void DetachFromParent();

   public native boolean SetBackground(String var1);

   public native boolean SetTexture(int var1, Rect var2);

   public native void ReleaseTexture(int var1);

   public native Vector GetTextExtent(String var1);

   public native boolean IsActuallyVisible();

   public native int AddTexture(String var1);

   public native int AddTexture(String var1, boolean var2, boolean var3);

   public native int AddTexture(String var1, boolean var2, boolean var3, int var4);

   public native float GetBackgroundAlpha();

   public native Vector GetSize();

   public native void ProcessMouse(boolean var1);

   public native void CaptureMouse();

   public native void SetTextureCoords(Rect var1);

   public native boolean ProcessingMouse();

   public native Vector GetPos();

   public native void SetTextPos(float var1, float var2);

   public String GetTextJustify(String sText, float fMaxLineWidth) {
      float fLine = 0.0F;
      String sResult = "";
      int nLineCnt = 0;
      StringTokenizer cTokenizer = new StringTokenizer(sText, " ", true);

      while (cTokenizer.hasMoreTokens()) {
         String sNextToken = cTokenizer.nextToken();
         Vector vTextExtent = this.GetTextExtent(sNextToken);
         float fWordWidth = vTextExtent.fX;
         if (fLine + fWordWidth > fMaxLineWidth && fLine > 0.0F) {
            sResult = sResult + "\n";
            fLine = 0.0F;
         }

         if (fLine > 0.0F || !sNextToken.equals(" ")) {
            sResult = sResult + sNextToken;
         }

         if (fLine == 0.0F) {
            nLineCnt++;
         }

         fLine += fWordWidth;
      }

      m_nLineCnt = nLineCnt;
      return sResult;
   }

   public native int GetBackgroundWidth();

   public native void SetRelativePos(Vector var1);

   public native void DisplayText(String var1);

   public native void ProcessJoy(boolean var1);

   public native Vector GetTextPos();

   public native int[] GetTextBreakings(String var1, float var2);

   public native Vector GetMousePos();

   public native void SetRotation(float var1);

   public native void Show();

   public native void SetBackgroundAlpha(float var1);
}
