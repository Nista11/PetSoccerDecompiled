class ProgressBar extends Window {
   int nBkgTex;
   int nProgressTex;
   Rect rBkgTex;
   Rect rProgressTex;
   java.util.Vector vProgress = new java.util.Vector();
   int nProgressType;
   int nRange = 10;
   int nSeparator = 1;
   float fDiscreteWidth;
   int nCurPos = 0;

   void SetRange(int nNewRange) {
      if (this.vProgress.size() != nNewRange) {
         if (this.nProgressType == 32) {
            if (this.vProgress.size() == 0) {
               Window progress = (Window)super.module.CreateObject("Window");
               this.AddChildWnd(progress, super.wndRoot);
               this.AddChild(progress);
               progress.module = super.module;
               progress.SetTexture(this.nProgressTex, this.rProgressTex);
               progress.SetRelativePos(new Vector());
               progress.Show();
               progress.ProcessMouse(false);
               this.vProgress.addElement(progress);
            }
         } else {
            int nPrgCount = this.vProgress.size();
            Vector size = this.GetSize();
            this.fDiscreteWidth = (size.fX - (nNewRange - 1) * this.nSeparator) / nNewRange;
            Vector pos = new Vector();

            for (int i = 0; i < nPrgCount; i++) {
               ((Window)this.vProgress.elementAt(i)).Hide();
            }

            for (int var8 = nPrgCount; var8 < nNewRange; var8++) {
               Window progress = (Window)super.module.CreateObject("Window");
               this.AddChildWnd(progress, super.wndRoot);
               this.AddChild(progress);
               progress.SetModule(super.module);
               progress.SetTexture(this.nProgressTex, this.rProgressTex);
               progress.Hide();
               progress.ProcessMouse(false);
               this.vProgress.addElement(progress);
            }

            for (int var9 = 0; var9 < nNewRange; var9++) {
               Window var10 = (Window)this.vProgress.elementAt(var9);
               var10.SetSize(new Vector(this.fDiscreteWidth, size.fY, 0.0F));
               var10.SetRelativePos(pos);
               pos.fX = pos.fX + this.fDiscreteWidth + this.nSeparator;
            }
         }
      }

      this.nRange = nNewRange;
      this.UpdateProgress();
   }

   void UpdateProgress() {
      Window progress = null;
      if (this.nProgressType == 32) {
         Vector size = this.GetSize();
         float fTexUnitWidth = (this.rProgressTex.fRight - this.rProgressTex.fLeft) / this.nRange;
         float fUnitWidth = size.fX / this.nRange;
         progress = (Window)this.vProgress.elementAt(0);
         if (progress != null) {
            Rect rect = new Rect(
               this.rProgressTex.fLeft, this.rProgressTex.fTop, this.rProgressTex.fLeft + this.nCurPos * fTexUnitWidth, this.rProgressTex.fBottom
            );
            progress.SetTexture(this.nProgressTex, rect);
            float P1024 = 9.765625E-4F;
            float P256 = 0.00390625F;
            progress.SetSize(new Vector(fUnitWidth * this.nCurPos, size.fY, 0.0F));
            progress.Show();
         }
      } else {
         for (int i = 0; i < this.nRange; i++) {
            progress = (Window)this.vProgress.elementAt(i);
            if (progress != null) {
               if (i < this.nCurPos) {
                  progress.Show();
               } else {
                  progress.Hide();
               }
            }
         }
      }
   }

   void Init(UIElement data, Module module) {
      this.SetModule(module);
      this.nProgressType = data.nFlags & 0xFF;
      if (data.sUncheckedTex.length() > 0) {
         this.nBkgTex = this.AddTexture(data.sUncheckedTex, true, true);
         this.rBkgTex = data.rUncheckedTex;
         this.SetTexture(this.nBkgTex, this.rBkgTex);
      }

      this.nProgressTex = this.AddTexture(data.sCheckedTex, true, true);
      this.rProgressTex = data.rCheckedTex;
      this.SetSize(data.vSize);
      this.SetRelativePos(data.vPos);
      this.SetRange(this.nRange);
      this.ProcessMouse(false);
      this.Show();
   }

   void SetProgressPos(int nNewPos) {
      if (nNewPos != this.nCurPos) {
         if (nNewPos > this.nRange) {
            nNewPos = this.nRange;
         }

         if (nNewPos < 0) {
            nNewPos = 0;
         }

         this.nCurPos = nNewPos;
         this.UpdateProgress();
      }
   }
}
