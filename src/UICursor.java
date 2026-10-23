public class UICursor extends Sprite {
   Sprite toolTip = null;
   String sToolTipTex = null;
   float fToolTipMargin = 2.0F;
   UICursor.TextureData cToolTipTex = null;
   Vector vCursorSize = new Vector();
   java.util.Vector m_vTextures = null;
   Sprite m_cCursorPoint = null;
   UICursor.TextureData m_cCurrTex = null;

   void OnDestroy() {
      this.ReleaseTextures();
   }

   Sprite CreateCursorPoint() {
      Sprite cCursorPoint = (Sprite)this.GetModule().CreateObject("Sprite");
      if (cCursorPoint == null) {
         GameObject.LogLine("Nie moge utworzyc wskaznika");
         return null;
      } else {
         cCursorPoint.SetSize(new Vector(32.0F, 32.0F, 0.0F));
         cCursorPoint.SetPos(new Vector(0.0F, 0.0F, 0.0F));
         cCursorPoint.ProcessMouse(false);
         this.GetModule().AddSprite(cCursorPoint);
         cCursorPoint.MoveTop();
         return cCursorPoint;
      }
   }

   boolean IsFixed() {
      return this.m_cCurrTex != null;
   }

   UICursor.TextureData GetTex(String sName) {
      UICursor.TextureData cTexSelected = null;

      for (int i = 0; i < this.m_vTextures.size(); i++) {
         UICursor.TextureData cTex = (UICursor.TextureData)this.m_vTextures.elementAt(i);
         if (sName.equals(cTex.m_sName)) {
            cTexSelected = cTex;
         }
      }

      return cTexSelected;
   }

   UICursor.TextureData AddTex(String sName) {
      UICursor.TextureData cTex = new UICursor.TextureData();
      cTex.m_sName = sName;
      cTex.m_nNo = this.AddTexture(sName, true, true);
      return cTex;
   }

   public void SetPos(Vector vPos) {
      this.SetCursorPos(vPos);
      if (this.m_cCursorPoint != null) {
         this.m_cCursorPoint.SetPos(vPos);
      }
   }

   void ClearTexture() {
      if (this.m_cCursorPoint != null) {
         this.m_cCursorPoint.SetNoTexture();
      }

      this.m_cCurrTex = null;
   }

   void Destroy() {
      if (this.GetModule() != null) {
         if (this.toolTip != null) {
            this.GetModule().RemoveSprite(this.toolTip);
            this.toolTip.delete();
            this.toolTip = null;
         }

         if (this.m_cCursorPoint != null) {
            this.ReleaseTextures();
            this.GetModule().RemoveSprite(this.m_cCursorPoint);
            this.GetModule().RemoveSprite(this);
            this.m_cCursorPoint = null;
         }
      }
   }

   void Logtofile() {
      GameObject.CrashLog(
         "Cursor "
            + this
            + "\n"
            + "m_cCursorPoint "
            + this.m_cCursorPoint
            + "\n"
            + " "
            + "\n"
            + ""
            + "\n"
            + ""
            + "\n"
            + ""
            + "\n"
            + ""
            + "\n"
            + ""
            + "\n"
            + ""
            + "\n"
      );
   }

   String GetTextureName() {
      return this.m_cCurrTex != null ? this.m_cCurrTex.m_sName : null;
   }

   void InitToolTip(Module mod, String sTexName, Rect rTexPos, String sFontID, float fR, float fG, float fB, float fA) {
      if (this.toolTip == null) {
         this.toolTip = (Sprite)mod.CreateObject("Sprite");
         if (sTexName != null && sTexName.length() > 0) {
            this.cToolTipTex = this.AddTex(sTexName);
            this.toolTip.SetTexture(this.cToolTipTex.m_nNo, rTexPos);
         }

         this.toolTip.SetSize(new Vector(0.0F, 0.0F, 0.0F));
         this.toolTip.SetPos(new Vector(0.0F, 0.0F, 0.0F));
         this.toolTip.ProcessMouse(false);
         this.m_cCursorPoint.AddChild(this.toolTip);
         this.toolTip.MoveTop();
      }

      if (this.m_cCursorPoint != null) {
         this.vCursorSize = this.m_cCursorPoint.GetSize();
      }

      this.toolTip.SetTextPosFlags(ESpriteText.HORIZ_MIDDLE | ESpriteText.VERT_MIDDLE);
      if (sFontID == null) {
         this.toolTip.SetFont("MSSansSerif12");
      } else {
         this.toolTip.SetFont(sFontID);
      }

      this.toolTip.SetTextColor(fR, fG, fB, fA);
   }

   void DisplayToolTip(String sText) {
      float fScreenWidth = 0.0F;
      float fScreenHeight = 0.0F;
      if (sText.length() > 0) {
         Vector vCursorPos = this.m_cCursorPoint.GetPos();
         Vector vToolTipPos = new Vector(vCursorPos.fX + this.vCursorSize.fX, vCursorPos.fY + this.vCursorSize.fY, 0.0F);
         fScreenWidth = GameObject.GetScreenWidth();
         fScreenHeight = GameObject.GetScreenHeight();
         Vector vTextSize = this.toolTip.GetTextExtent(sText);
         vTextSize.fX = vTextSize.fX + 2.0F * this.fToolTipMargin;
         vTextSize.fY = vTextSize.fY + 2.0F * this.fToolTipMargin;
         this.toolTip.SetSize(vTextSize);
         if (vToolTipPos.fY + vTextSize.fY > fScreenHeight) {
            vToolTipPos.fY = vToolTipPos.fY - this.vCursorSize.fY;
         }

         if (vToolTipPos.fX + vTextSize.fX > fScreenWidth) {
            vToolTipPos.fX = fScreenWidth - vTextSize.fX;
         }

         this.toolTip.SetPos(vToolTipPos);
         this.toolTip.DisplayText(sText);
         this.toolTip.Show();
      } else {
         this.toolTip.Hide();
      }
   }

   public Vector GetPos() {
      return this.m_cCursorPoint.GetPos();
   }

   public void Hide() {
      if (this.m_cCursorPoint != null) {
         this.m_cCursorPoint.Hide();
      }
   }

   void SetCursorTex(String sName) {
      if (this.m_cCursorPoint == null) {
         GameObject.LogLine("Nie utworzony wskaznik");
      } else if (sName == null) {
         Tools.CrashLogWarning("Setting null cursor \n");
      } else {
         UICursor.TextureData cTex = this.GetTex(sName);
         if (cTex == null) {
            cTex = this.AddTex(sName);
         }

         this.m_cCursorPoint.SetTexture(cTex.m_nNo, new Rect(0.0F, 0.0F, 1.0F, 1.0F));
         this.m_cCurrTex = cTex;
      }
   }

   public void MoveTop() {
      super.MoveTop();
      if (this.toolTip != null) {
         this.toolTip.MoveTop();
      }

      if (this.m_cCursorPoint != null) {
         this.m_cCursorPoint.MoveTop();
      }
   }

   public void Show() {
      if (this.m_cCursorPoint != null) {
         this.m_cCursorPoint.Show();
      }
   }

   void ReleaseTextures() {
      while (this.m_vTextures.size() > 0) {
         UICursor.TextureData cTex = (UICursor.TextureData)this.m_vTextures.elementAt(0);
         if (cTex.m_nNo != 0) {
            this.ReleaseTexture(cTex.m_nNo);
         }

         cTex.m_nNo = 0;
         this.m_vTextures.removeElement(cTex);
      }
   }

   void OnCreate() {
      this.m_vTextures = new java.util.Vector();
   }

   void Init(Module mod) {
      this.ProcessMouse(true);
      this.SetSize(new Vector(GameObject.GetScreenWidth(), GameObject.GetScreenHeight(), 0.0F));
      mod.AddSprite(this);
      this.m_cCursorPoint = this.CreateCursorPoint();
      this.vCursorSize = this.m_cCursorPoint.GetSize();
   }

   void SetToolTipTextColor(float fR, float fG, float fB) {
      if (this.toolTip != null) {
         this.toolTip.SetTextColor(fR, fG, fB, 1.0F);
      } else {
         GameObject.CrashLog("Cursor.SetToolTipTextColor : musisz najpierw utworzyc sprite tooltipa!!!");
      }
   }

   void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
      if (this.m_cCursorPoint != null) {
         this.m_cCursorPoint.SetPos(new Vector(fMouseX, fMouseY, 0.0F));
      } else {
         GameObject.LogLine("Sprajt dla kursora jest null: nie moge go przesunac wiec ");
      }
   }

   void OnChangeResolution() {
      this.SetSize(new Vector(GameObject.GetScreenWidth(), GameObject.GetScreenHeight(), 0.0F));
   }

   class TextureData {
      int m_nNo;
      String m_sName;

      TextureData() {
         
         this.m_nNo = 0;
         this.m_sName = null;
      }
   }
}
