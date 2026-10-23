public class Window extends Sprite {
   ContextMenu wndContextMenu = null;
   static Window wndCurrentModal = null;
   Window wndParent = null;
   Window wndRoot = null;
   Module module = null;
   java.util.Vector vChildWindows = new java.util.Vector();
   boolean bProcessingMouse = false;
   boolean bProcessingKb = false;
   boolean bProcessingJoy = false;
   String sToolTipText = null;
   float fToolTipTime = 0.5F;
   boolean bToolTipEnabled = false;
   boolean bToolTipVisible = false;
   float fMouseMoveTime = 0.0F;
   float m_lxpos = 0.0F;
   float m_lypos = 0.0F;
   float m_lwidth = 1.0F;
   float m_lheight = 1.0F;
   boolean m_blpos = false;

   void SetContextMenu(ContextMenu menu) {
      if (this.wndContextMenu != null) {
         this.DestroyMenu();
      }

      if (this.module == null) {
         GameObject.LogLine("Musisz ustawic modul, zanim zawolasz SetContextMenu dla " + this);
      } else {
         this.wndContextMenu = menu;
         if (menu != null) {
            this.AddChildWnd(menu, this.wndRoot);
            menu.SetModal();
            menu.MoveTop();
            Cursor cursor = this.module.GetCursor();
            if (cursor != null) {
               cursor.MoveTop();
            }
         }
      }
   }

   boolean HitTest(Vector hitpoint) {
      Vector p = this.GetPos();
      Vector s = this.GetSize();
      return p != null && s != null ? hitpoint.fX >= p.fX && hitpoint.fX < p.fX + s.fX && hitpoint.fY >= p.fY && hitpoint.fY < p.fY + s.fY : false;
   }

   boolean CanProcessMouseBtns() {
      return wndCurrentModal == null ? true : wndCurrentModal == this.wndRoot;
   }

   void SetToolTip(String sText) {
      if (sText == null) {
         this.bToolTipEnabled = false;
      } else {
         this.bToolTipEnabled = sText.length() > 0;
      }

      this.sToolTipText = sText;
      if (this.bToolTipVisible) {
         this.DisplayToolTip();
      }
   }

   Window SetModal() {
      Cursor cursor = null;
      this.DisableCallMethod("DisplayToolTip");
      if (this.module != null) {
         cursor = this.module.GetCursor();
      }

      if (cursor != null) {
         cursor.DisplayToolTip("");
         this.bToolTipVisible = false;
      }

      Window wndPrev = wndCurrentModal;
      this.SetRoot(this);
      wndCurrentModal = this;
      return wndPrev;
   }

   void RemoveChildWnd(Window wnd) {
      this.vChildWindows.removeElement(wnd);
   }

   void OnKeyReleased(int nKey, char nAsci) {
   }

   void OnRBUp(float fMouseX, float fMouseY) {
   }

   void SetSizeAndPos(float lw, float lh, float lx, float ly, boolean bpos) {
      this.m_lxpos = lx;
      this.m_lypos = ly;
      this.m_lwidth = lw;
      this.m_lheight = lh;
      this.m_blpos = bpos;
      int width;
      int height;
      if (this.wndParent == null) {
         width = GameObject.GetScreenWidth();
         height = GameObject.GetScreenHeight();
      } else {
         Vector v = this.wndParent.GetSize();
         width = (int)v.fX;
         height = (int)v.fY;
      }

      if (width > 0 && height > 0) {
         int w = (int)(lw * width);
         int h = (int)(lh * height);
         int px;
         int py;
         if (bpos) {
            px = (int)(lx * width) - w / 2;
            py = (int)(ly * height) - h / 2;
         } else {
            px = (int)(lx * width);
            py = (int)(ly * height);
         }

         if (this.wndParent == null) {
            this.SetPos(new Vector(px, py, 0.0F));
         } else {
            this.SetRelativePos(new Vector(px, py, 0.0F));
         }

         this.SetSize(new Vector(w, h, 0.0F));
      }
   }

   void RefreshSetSizeAndPos() {
      this.SetSizeAndPos(this.m_lwidth, this.m_lheight, this.m_lxpos, this.m_lypos, this.m_blpos);
      Window wnd = null;
      int cnt = this.vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         wnd = (Window)this.vChildWindows.elementAt(i);
         if (wnd != null) {
            wnd.RefreshSetSizeAndPos();
         }
      }
   }

   void OnButtonRB(Button btnSender) {
      if (btnSender != null) {
         if (this.wndParent != null) {
            this.wndParent.CallOnButtonRB(btnSender);
         }
      }
   }

   public void SetPos(Vector vPos) {
      super.SetPos(vPos);
      this.DisableCallMethod("DisplayToolTip");
      Cursor cursor = null;
      if (this.module != null) {
         cursor = this.module.GetCursor();
      }

      if (cursor != null && this.bToolTipVisible) {
         cursor.DisplayToolTip("");
         this.bToolTipVisible = false;
      }
   }

   void SetAlphaForAll(float _alpha) {
      this.SetAlpha(_alpha);
      Window wnd = null;
      int cnt = this.vChildWindows.size();

      for (int i = 0; i < cnt; i++) {
         wnd = (Window)this.vChildWindows.elementAt(i);
         if (wnd != null) {
            wnd.SetAlphaForAll(_alpha);
         }
      }
   }

   void OnButtonHighlight(Button btnSender) {
      if (btnSender != null) {
         if (this.wndParent != null) {
            this.wndParent.CallOnButtonHighlight(btnSender);
         }
      }
   }

   public void Hide() {
      this.DisableCallMethod("DisplayToolTip");
      Cursor cursor = null;
      if (this.module != null) {
         cursor = this.module.GetCursor();
      }

      if (cursor != null && this.bToolTipVisible) {
         cursor.DisplayToolTip("");
         this.bToolTipVisible = false;
      }

      super.ProcessMouse(false);
      super.ProcessKb(false);
      super.ProcessJoy(false);
      super.Hide();
   }

   public void ProcessKb(boolean bProcess) {
      super.ProcessKb(bProcess);
      this.bProcessingKb = bProcess;
   }

   public void RestoreTextures() {
   }

   void SetRoot(Window wndRt) {
      this.wndRoot = wndRt;
      int nChildCount = this.vChildWindows.size();

      for (int i = 0; i < nChildCount; i++) {
         Window child = (Window)this.vChildWindows.elementAt(i);
         if (child != null) {
            child.SetRoot(wndRt);
         }
      }
   }

   void OnButtonDoubleClick(Button btnSender) {
      if (btnSender != null) {
         if (this.wndParent != null) {
            this.wndParent.CallOnButtonDoubleClick(btnSender);
         }
      }
   }

   Vector GetLogicalPos(Vector hitpoint) {
      Vector p = this.GetPos();
      Vector s = this.GetSize();
      float x = hitpoint.fX - p.fX;
      if (s.fX != 0.0F) {
         x /= s.fX;
      } else {
         x = 0.0F;
      }

      float y = hitpoint.fY - p.fY;
      if (s.fY != 0.0F) {
         y /= s.fY;
      } else {
         y = 0.0F;
      }

      return new Vector(x, y, 0.0F);
   }

   ContextMenu CreateContextMenu(float fMouseX, float fMouseY) {
      return null;
   }

   void OnMouseMove(float fMouseX, float fMouseY, int iButtonsFlags) {
      if (this.bToolTipEnabled) {
         Cursor cursor = null;
         if (this.module != null) {
            cursor = this.module.GetCursor();
         }

         if (cursor != null && this.bToolTipVisible) {
            cursor.DisplayToolTip("");
            this.bToolTipVisible = false;
         }

         this.DisableCallMethod("DisplayToolTip");
         this.CallMethodIn("DisplayToolTip", this.fToolTipTime);
      }
   }

   public native void CallOnButtonHighlight(Button var1);

   void OnButton(Button btnSender) {
      if (btnSender != null) {
         if (this.wndParent != null) {
            this.wndParent.CallOnButton(btnSender);
         }
      }
   }

   boolean IsCursorInWindow() {
      if (!this.CanProcessMouseMove()) {
         return false;
      }

      Vector vPos = this.GetPos();
      Vector vSize = this.GetSize();
      Vector vMousePos = this.GetMousePos();
      return vMousePos.fX >= vPos.fX && vMousePos.fX <= vPos.fX + vSize.fX && vMousePos.fZ >= vPos.fY && vMousePos.fZ <= vPos.fY + vSize.fY;
   }

   void AddChildWnd(Window wndNew, Window wndRt) {
      if (wndNew.wndParent != null) {
         wndNew.wndParent.RemoveChildWnd(wndNew);
      }

      this.vChildWindows.addElement(wndNew);
      wndNew.SetRoot(wndRt);
      wndNew.wndParent = this;
   }

   public native void CallOnButtonRB(Button var1);

   void SetModule(Module windowMod) {
      this.module = windowMod;
   }

   void DestroyMenu() {
      if (this.wndContextMenu != null) {
         this.wndContextMenu.Destroy();
         this.RemoveChildWnd(this.wndContextMenu);
         this.module.RemoveSprite(this.wndContextMenu);
         this.wndContextMenu.delete();
         this.wndContextMenu = null;
         this.ClearModal();
      }
   }

   void OnMouseLeave(float fMouseX, float fMouseY) {
      if (this.bToolTipEnabled) {
         this.DisableCallMethod("DisplayToolTip");
         Cursor cursor = null;
         if (this.module != null) {
            cursor = this.module.GetCursor();
         }

         if (cursor != null && this.bToolTipVisible) {
            cursor.DisplayToolTip("");
            this.bToolTipVisible = false;
         }
      }
   }

   void Destroy() {
      this.ReleaseTextures();
      Window wnd = null;

      while (this.vChildWindows.size() > 0) {
         wnd = (Window)this.vChildWindows.elementAt(0);
         this.vChildWindows.removeElementAt(0);
         wnd.Destroy();
         wnd.delete();
         wnd = null;
      }

      this.DeleteToolTip();
      if (this.module != null) {
         this.module.RemoveSprite(this);
      } else {
         this.GetModule().RemoveSprite(this);
      }
   }

   public void ProcessMouse(boolean bProcess) {
      super.ProcessMouse(bProcess);
      this.bProcessingMouse = bProcess;
   }

   void ClearModal() {
      this.DisableCallMethod("DisplayToolTip");
      Cursor cursor = null;
      if (this.module != null) {
         cursor = this.module.GetCursor();
      }

      if (cursor != null) {
         cursor.DisplayToolTip("");
         this.bToolTipVisible = false;
      }

      wndCurrentModal = null;
   }

   void DisplayToolTip() {
      Cursor cursor = null;
      if (this.module != null) {
         cursor = this.module.GetCursor();
      }

      if (cursor != null) {
         if (this.sToolTipText != null) {
            if (this.sToolTipText.length() > 0) {
               if (this.IsVisible()) {
                  cursor.DisplayToolTip(this.sToolTipText);
                  this.bToolTipVisible = true;
               } else {
                  this.bToolTipVisible = false;
               }
            } else {
               this.bToolTipVisible = false;
            }
         } else {
            this.bToolTipVisible = false;
         }
      }
   }

   void DeleteToolTip() {
      this.DisableCallMethod("DisplayToolTip");
      Cursor cursor = null;
      if (this.module != null) {
         cursor = this.module.GetCursor();
      }

      if (cursor != null && this.bToolTipVisible) {
         cursor.DisplayToolTip("");
         this.bToolTipVisible = false;
      }
   }

   Vector GetCenterPos() {
      Vector p = this.GetPos();
      Vector s = this.GetSize();
      return new Vector(p.fX + s.fX / 2.0F, p.fY + s.fY / 2.0F, p.fZ + s.fZ / 2.0F);
   }

   boolean CanProcessMouseMove() {
      return wndCurrentModal == null ? true : wndCurrentModal == this.wndRoot;
   }

   public void ProcessJoy(boolean bProcess) {
      super.ProcessJoy(bProcess);
      this.bProcessingJoy = bProcess;
   }

   public native void CallOnButtonDoubleClick(Button var1);

   public void Show() {
      super.ProcessMouse(this.bProcessingMouse);
      super.ProcessKb(this.bProcessingKb);
      super.ProcessJoy(this.bProcessingJoy);
      super.Show();
   }

   public void ReleaseTextures() {
   }

   void OnCreate() {
      this.SetFont("MSSansSerif12");
      this.wndRoot = this;
   }

   public native void CallOnButton(Button var1);
}
