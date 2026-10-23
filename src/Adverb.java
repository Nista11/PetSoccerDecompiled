public class Adverb {
   public String m_sName;
   protected java.util.Vector m_values;

   Adverb(String sName) {
      this.m_sName = sName;
      this.m_values = new java.util.Vector();
   }

   public int GetSize() {
      return this.m_values.size();
   }

   public boolean IsValue(String sValue) {
      boolean bIsValue = false;
      int nSize = this.m_values.size();

      for (int i = 0; i < nSize; i++) {
         String sBuffer = (String)this.m_values.elementAt(i);
         if (sBuffer.equals(sValue)) {
            bIsValue = true;
            break;
         }
      }

      return bIsValue;
   }

   public void AddValue(String sValue) {
      this.m_values.addElement(sValue);
   }

   public String GetValue(int nIndex) {
      return (String)this.m_values.elementAt(nIndex);
   }

   void Show() {
      if (this.m_values == null) {
         GameObject.LogLine("   - null ");
      } else {
         for (int i = 0; i < this.m_values.size(); i++) {
            String sBuffer = (String)this.m_values.elementAt(i);
            GameObject.LogLine("   - " + sBuffer);
         }
      }
   }

   void delete() {
      if (this.m_values != null) {
         this.m_values.removeAllElements();
      }

      this.m_values = null;
   }
}
