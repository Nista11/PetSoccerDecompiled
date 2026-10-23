public class Fonts {
   static final String FONT_MSSANSSERIF_08 = "MSSansSerif8";
   static final String FONT_MSSANSSERIF_09 = "MSSansSerif9";
   static final String FONT_MSSANSSERIF_10 = "MSSansSerif10";
   static final String FONT_MSSANSSERIF_12 = "MSSansSerif12";
   static final String FONT_MSSANSSERIF_14 = "MSSansSerif14";
   static final String FONT_MSSANSSERIF_16 = "MSSansSerif16";
   static final String FONT_MSSANSSERIF_18 = "MSSansSerif18";
   static final String FONT_MSSANSSERIF_20 = "MSSansSerif20";
   static final String FONT_MSSANSSERIF_26 = "MSSansSerif26";
   static final String FONT_MSSANSSERIF_36 = "MSSansSerif36";
   static final String FONT_TERMINAL = "FLPismoTechniczne22";
   static java.util.Vector m_vFonts = null;
   static int m_nDefaultFont = -1;
   Module m_cModule = null;

   static void AddFont(String sFontID, String sTTFName, int iHeight) {
      Fonts.Font cFont = new Fonts.Font();
      cFont.m_sFontID = sFontID;
      cFont.m_sTTFName = sTTFName;
      cFont.m_iHeight = iHeight;
      m_vFonts.addElement(cFont);
   }

   static String GetDefaultFont() {
      int nFont = m_nDefaultFont;
      if (nFont < 0 || nFont >= m_vFonts.size()) {
         nFont = 0;
      }

      return m_vFonts.size() > 0 ? ((Fonts.Font)m_vFonts.elementAt(nFont)).m_sFontID : null;
   }

   static int GetFontVectorInd(String sFontInd) {
      for (int i = 0; i < m_vFonts.size(); i++) {
         Fonts.Font cFont = (Fonts.Font)m_vFonts.elementAt(i);
         if (cFont.m_sFontID.equals(sFontInd)) {
            return i;
         }
      }

      return -1;
   }

   Fonts() {
      m_vFonts = new java.util.Vector();
      AddFont("MSSansSerif10", "MS Sans Serif", 10);
      AddFont("MSSansSerif12", "MS Sans Serif", 12);
      this.SetDefaultFont("MSSansSerif10");
   }

   void Init(Module module) {
      if (Game._bDbg) {
         GameObject.CrashLog("Initializing fonts for " + module + "\n");
      }

      if (this.m_cModule != module) {
         this.m_cModule = module;
         if (this.m_cModule == null) {
            GameObject.CrashLog("[Font:AddFont] error: m_cModule==null");
         } else {
            for (int i = 0; i < m_vFonts.size(); i++) {
               Fonts.Font cFont = (Fonts.Font)m_vFonts.elementAt(i);
               this.m_cModule.LoadFont(cFont.m_sFontID, cFont.m_sTTFName, cFont.m_iHeight);
            }
         }
      }
   }

   void SetDefaultFont(String sFontId) {
      for (int i = 0; i < m_vFonts.size(); i++) {
         Fonts.Font cFont = (Fonts.Font)m_vFonts.elementAt(i);
         if (cFont.m_sFontID.equals(sFontId)) {
            m_nDefaultFont = i;
            break;
         }
      }
   }

   static class Font {
      String m_sFontID = null;
      String m_sTTFName = null;
      int m_iHeight = -1;
   }
}
