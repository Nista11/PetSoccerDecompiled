public class UIButtonChooseColor extends UIMenuButton {
   Sprite m_cLogo = null;
   int nLogoTex = 0;

   public void SetSize(Vector v) {
      if (super.m_bInited) {
         super.SetSize(v);
         this.m_cLogo.SetSize(v);
      }
   }

   public void SetPos(Vector v) {
      if (super.m_bInited) {
         super.SetPos(v);
         this.m_cLogo.SetRelativePos(Vector.Zero);
      }
   }

   public void OnInit() {
      this.m_cLogo = (Sprite)this.CreateObject("Sprite");
      this.AddChild(this.m_cLogo);
      super.OnInit();
   }

   public void Hide() {
      if (super.m_bInited) {
         super.Hide();
         this.m_cLogo.Hide();
      }
   }

   public void SetRelativePos(Vector v) {
      if (super.m_bInited) {
         super.SetRelativePos(v);
         this.m_cLogo.SetRelativePos(Vector.Zero);
      }
   }

   public void Show() {
      if (super.m_bInited) {
         super.Show();
         this.m_cLogo.Show();
      }
   }

   void SetLogoTex(String sTexName) {
      if (this.nLogoTex != 0) {
         this.m_cLogo.ReleaseTexture(this.nLogoTex);
      }

      this.nLogoTex = this.m_cLogo.AddTexture(sTexName, true, true);
      this.m_cLogo.SetTexture(this.nLogoTex, new Rect(0.0F, 0.0F, 1.0F, 1.0F));
   }
}
