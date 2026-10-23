public class AdverbSpace {
   java.util.Vector m_adverbs = new java.util.Vector();

   public int GetDimension() {
      return this.m_adverbs.size();
   }

   AdverbSpace() {
   }

   public boolean IsAdverb(String sVerb) {
      return this.GetIndex(sVerb) != -1;
   }

   public int GetAdverbSize(String sAdverb) {
      Adverb adverb = this.GetAdverb(sAdverb);
      return adverb == null ? -1 : adverb.GetSize();
   }

   public int GetAdverbSize(int nIndex) {
      return this.GetAdverb(nIndex).GetSize();
   }

   public boolean IsValue(String sAdverb, String sValue) {
      Adverb adverb = this.GetAdverb(sAdverb);
      return adverb == null ? false : adverb.IsValue(sValue);
   }

   public void AddValue(String sAdverb, String sValue) {
      Adverb adverb = this.GetAdverb(sAdverb);
      adverb.AddValue(sValue);
   }

   public String GetValue(int nIndAdverb, int nIndValue) {
      return this.GetAdverb(nIndAdverb).GetValue(nIndValue);
   }

   public Adverb GetAdverb(String sName) {
      int nInd = this.GetIndex(sName);
      return nInd == -1 ? null : (Adverb)this.m_adverbs.elementAt(nInd);
   }

   public Adverb GetAdverb(int nIndex) {
      return (Adverb)this.m_adverbs.elementAt(nIndex);
   }

   public void AddAdverb(String sName) {
      Adverb adverb = new Adverb(sName);
      this.m_adverbs.addElement(adverb);
   }

   void Show() {
      GameObject.LogLine(" ADVERB_SPACE: ");
      if (this.m_adverbs == null) {
         GameObject.LogLine(" = null ");
      } else {
         for (int i = 0; i < this.m_adverbs.size(); i++) {
            Adverb cBuffer = (Adverb)this.m_adverbs.elementAt(i);
            GameObject.LogLine(" = " + cBuffer.m_sName);
            cBuffer.Show();
         }
      }
   }

   void delete() {
      if (this.m_adverbs != null) {
         for (int i = 0; i < this.m_adverbs.size(); i++) {
            ((Adverb)this.m_adverbs.elementAt(i)).delete();
         }

         this.m_adverbs.removeAllElements();
      }

      this.m_adverbs = null;
   }

   public int GetIndex(String sName) {
      int nIndex = -1;
      int nSize = this.m_adverbs.size();

      for (int i = 0; i < nSize; i++) {
         Adverb adverb = (Adverb)this.m_adverbs.elementAt(i);
         if (sName.equals(adverb.m_sName)) {
            nIndex = i;
            break;
         }
      }

      return nIndex;
   }
}
