public class LogoWindow extends Window {
   int bkTex0 = -1;
   String m_TexName = "Data/Textures/green2.png";
   String m_TexLogo = "Data/Menu/p_Logo.png";
   Vector m_vTexLogoSize = new Vector(256.0F, 128.0F, 0.0F);
   Window m_wndLogo = null;

   void Init(Module mod) {
      this.bkTex0 = this.AddTexture(this.m_TexName, true, true);
      this.SetTexture(this.bkTex0, new Rect(0.0F, 0.0F, 1.0F, 1.0F));
      this.m_wndLogo = (Window)this.CreateObject("Window");
      this.m_wndLogo.SetName("LogoWindow");
      this.m_wndLogo.SetModule(mod);
      this.AddChild(this.m_wndLogo);
      int nTex = this.m_wndLogo.AddTexture(this.m_TexLogo, true, true);
      this.m_wndLogo.SetTexture(nTex, new Rect(0.0F, 0.0F, 1.0F, 1.0F));
      int nScreenHeight = GameObject.GetScreenHeight();
      int nScreenWidth = GameObject.GetScreenWidth();
      this.m_wndLogo.SetSizeAndPos(this.m_vTexLogoSize.fX / nScreenWidth, this.m_vTexLogoSize.fY / nScreenHeight, 0.5F, 0.5F, true);
      this.m_wndLogo.Show();
      Vector v = this.m_wndLogo.GetSize();
      this.SetSizeAndPos(1.0F, 1.0F, 0.0F, 0.0F, false);
      this.RefreshSetSizeAndPos();
      this.SetAlphaForAll(1.0F);
   }
}
