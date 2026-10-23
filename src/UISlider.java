public class UISlider extends UIControlObject {
   float m_fRangeMin = 0.0F;
   float m_fRangeMax = 100.0F;
   float m_fRange = 100.0F;
   float m_fPos = 0.0F;
   UIButton m_btnThumb = null;
   UIWindow m_wndBkg = null;
   Vector vPrevSize = null;

   public void SetSize(Vector vSize) {
      if (super.m_bInited) {
         if (this.vPrevSize == null || !this.vPrevSize.IsEqual(vSize)) {
            this.vPrevSize = new Vector(vSize);
            super.SetSize(vSize);
            this.m_wndBkg.SetSize(vSize);
            this.m_wndBkg.SetRelativePos(new Vector());
            this.m_wndBkg.UpdateLogicSizeAndPos(vSize, this.m_wndBkg.GetPos());
         }
      }
   }

   float GetSliderPos() {
      return this.m_fPos;
   }

   float PosXScreenToSlider(float fX) {
      Vector vSize = this.GetSize();
      Vector vPos = this.GetPos();
      float fPos = fX - vPos.fX;
      if (fPos < 0.0F) {
         fPos = 0.0F;
      }

      if (fPos > vPos.fX + vSize.fX) {
         fPos = vPos.fX + vSize.fX;
      }

      return this.m_fRangeMin + fPos * (this.m_fRange / vSize.fX);
   }

   void SetRange(float fRangeMin, float fRangeMax) {
      this.m_fRangeMin = fRangeMin;
      this.m_fRangeMax = fRangeMax;
      this.m_fRange = this.m_fRangeMax - this.m_fRangeMin;
   }

   public void OnInit() {
      super.OnInit();
      this.m_btnThumb = (UIButton)this.GetElem("ID_THUMB");
      this.m_btnThumb.OnSizeAndPos();
      this.m_wndBkg = this.GetElem("ID_BKG");
      this.SetRange(0.0F, 100.0F);
   }

   public void OnLBDown(float fX, float fY) {
      this.Command(this, 7);
      this.SetSliderPos(this.PosXScreenToSlider(fX));
      this.SetState("LBDownState");
   }

   void SetSliderPos(float fPos) {
      if (fPos < this.m_fRangeMin) {
         fPos = this.m_fRangeMin;
      }

      if (fPos > this.m_fRangeMax) {
         fPos = this.m_fRangeMax;
      }

      this.m_fPos = fPos;
      Vector vSize = this.GetSize();
      Vector vThumbPos = this.m_btnThumb.GetPos();
      float var10002 = fPos - this.m_fRangeMin;
      vThumbPos.fX = this.GetPos().fX + var10002 * (vSize.fX / this.m_fRange);
      Vector vThumbSize = this.m_btnThumb.GetSize();
      vThumbPos.fX = vThumbPos.fX - vThumbSize.fX / 2.0F;
      this.m_btnThumb.SetPos(vThumbPos);
      this.m_btnThumb.UpdateLogicSizeAndPos(vThumbSize, this.m_btnThumb.GetPos());
   }

   public class IdleState extends State {
      public void OnEnter() {
         ClearCaptureMouse();
      }
   }

   public class LBDownState extends State {
      public void OnMouseMoveOut(float fX, float fY, int nButtons) {
         Command(UISlider.this, 7);
         SetSliderPos(PosXScreenToSlider(fX));
      }

      void OnLBUp(float fX, float fY) {
         SetState("IdleState");
      }

      void OnMouseLeave(float fX, float fY) {
      }

      public void OnEnter() {
         CaptureMouse();
      }

      void OnLBUpOut(float fX, float fY) {
         SetState("IdleState");
      }

      public void OnMouseMove(float fX, float fY, int nButtons) {
         Command(UISlider.this, 7);
         SetSliderPos(PosXScreenToSlider(fX));
      }
   }
}
