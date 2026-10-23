public class UIProgressBar extends UIControlObject {
   static final int _TYPE_DISCRETE = 0;
   static final int _TYPE_CONTINUOUS = 1;
   java.util.Vector vProgress = new java.util.Vector();
   int m_nProgressType;
   int m_nRange = 0;
   int m_nSeparator = 1;
   float m_fDiscreteWidth;
   int m_nCurPos = 0;

   boolean Load(ParseKeyword key) {
      super.Load(key);
      return true;
   }

   void SetRange(int nNewRange) {
      if (this.vProgress.size() != nNewRange) {
         if (this.m_nProgressType == 1) {
            if (this.vProgress.size() == 0) {
               Window progress = (Window)this.CreateObject("Window");
               this.AddChild(progress);
               if (!progress.SetTexture(super.m_cFocusTexture.m_nId, super.m_cFocusTexture.GetLogicRect()) && !super.m_bReloadingTexture) {
                  GameObject.CrashLog("SetTexture: false " + super.m_cFocusTexture.m_nId);
                  super.m_bReloadingTexture = true;
                  this.LoadTexture(super.m_cFocusTexture);
                  GameObject.CrashLog("  po przeladowaniu " + super.m_cFocusTexture.m_nId);
                  this.SetRange(nNewRange);
                  return;
               }

               progress.SetRelativePos(new Vector());
               progress.Show();
               progress.ProcessMouse(false);
               this.vProgress.addElement(progress);
            }
         } else {
            int nPrgCount = this.vProgress.size();
            Vector size = this.GetSize();
            if (size.Len() == 0.0F) {
               this.OnSizeAndPos();
               size = this.GetSize();
            }

            this.m_fDiscreteWidth = (size.fX - (nNewRange - 1) * this.m_nSeparator) / nNewRange;
            Vector pos = new Vector();

            for (int i = 0; i < nPrgCount; i++) {
               ((Window)this.vProgress.elementAt(i)).Hide();
            }

            for (int var8 = nPrgCount; var8 < nNewRange; var8++) {
               Window progress = (Window)this.CreateObject("Window");
               this.AddChild(progress);
               if (!progress.SetTexture(super.m_cFocusTexture.m_nId, super.m_cFocusTexture.GetLogicRect()) && !super.m_bReloadingTexture) {
                  GameObject.CrashLog("SetTexture: false " + super.m_cFocusTexture.m_nId);
                  super.m_bReloadingTexture = true;
                  this.LoadTexture(super.m_cFocusTexture);
                  GameObject.CrashLog("  po przeladowaniu " + super.m_cFocusTexture.m_nId);
                  this.SetRange(nNewRange);
                  return;
               }

               progress.Hide();
               progress.ProcessMouse(false);
               this.vProgress.addElement(progress);
            }

            for (int var9 = 0; var9 < nNewRange; var9++) {
               Window var10 = (Window)this.vProgress.elementAt(var9);
               var10.SetSize(new Vector(this.m_fDiscreteWidth, size.fY, 0.0F));
               var10.SetRelativePos(pos);
               pos.fX = pos.fX + this.m_fDiscreteWidth + this.m_nSeparator;
            }
         }
      }

      this.m_nRange = nNewRange;
      this.UpdateProgress();
   }

   String RectToString(Rect rect) {
      return new String("(l:" + rect.fLeft + " t: " + rect.fTop + " r: " + rect.fRight + " b: " + rect.fBottom + ")");
   }

   void UpdateProgress() {
      Window progress = null;
      if (this.m_nProgressType == 1) {
         Vector size = this.GetSize();
         float fTexUnitWidth = (super.m_cFocusTexture.m_rRect.fRight - super.m_cFocusTexture.m_rRect.fLeft) / super.m_cFocusTexture.m_fWidth / this.m_nRange;
         float fUnitWidth = size.fX / this.m_nRange;
         progress = (Window)this.vProgress.elementAt(0);
         if (progress != null) {
            Rect rect = new Rect(
               super.m_cFocusTexture.m_rRect.fLeft / super.m_cFocusTexture.m_fWidth,
               super.m_cFocusTexture.m_rRect.fTop / super.m_cFocusTexture.m_fHeight,
               super.m_cFocusTexture.m_rRect.fLeft / super.m_cFocusTexture.m_fWidth + this.m_nCurPos * fTexUnitWidth,
               super.m_cFocusTexture.m_rRect.fBottom / super.m_cFocusTexture.m_fHeight
            );
            progress.SetTextureCoords(rect);
            progress.SetSize(new Vector(fUnitWidth * this.m_nCurPos, size.fY, 0.0F));
            progress.Show();
         }
      } else {
         for (int i = 0; i < this.m_nRange; i++) {
            progress = (Window)this.vProgress.elementAt(i);
            if (progress != null) {
               if (i < this.m_nCurPos) {
                  progress.Show();
               } else {
                  progress.Hide();
               }
            }
         }
      }
   }

   void Init(int nProgressType, int nRange) {
      super.m_bCanFocus = false;
      if (super.m_cFocusTexture != null) {
         if (super.m_cFocusTexture.m_rRect == null) {
            super.m_cFocusTexture.m_rRect = new Rect(0.0F, 0.0F, 1.0F, 1.0F);
         }

         this.m_nProgressType = nProgressType;
         this.SetRange(nRange);
      }
   }

   void SetProgressPos(int nNewPos) {
      if (nNewPos != this.m_nCurPos) {
         if (nNewPos > this.m_nRange) {
            nNewPos = this.m_nRange;
         }

         if (nNewPos < 0) {
            nNewPos = 0;
         }

         this.m_nCurPos = nNewPos;
         this.UpdateProgress();
      }
   }

   void OnDestroy() {
      this.vProgress.removeAllElements();
   }
}
