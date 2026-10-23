public class Context {
   protected java.util.Vector m_advVector = new java.util.Vector();

   public int GetDimension() {
      return this.m_advVector.size();
   }

   Context(int nDimension) {
      String sInitValue = new String("No_defined");

      for (int i = 0; i < nDimension; i++) {
         this.m_advVector.addElement(sInitValue);
      }
   }

   public void SetValue(int nInd, String sValue) {
      this.m_advVector.setElementAt(sValue, nInd);
   }

   public void SetValue(String sAdverb, String sValue, AdverbSpace advSpace) {
      int nInd = advSpace.GetIndex(sAdverb);
      if (nInd != -1) {
         this.SetValue(nInd, sValue);
      }
   }

   public String GetValue(int nInd) {
      return (String)this.m_advVector.elementAt(nInd);
   }

   public String GetValue(String sAdverb, AdverbSpace advSpace) {
      int nInd = advSpace.GetIndex(sAdverb);
      return this.GetValue(nInd);
   }

   public boolean IsValue(String sAdverb, String sValue, AdverbSpace advSpace) {
      int nInd = advSpace.GetIndex(sAdverb);
      return nInd == -1 ? false : ((String)this.m_advVector.elementAt(nInd)).equals(sValue);
   }

   void Show() {
      if (this.m_advVector == null) {
         GameObject.LogLine("             + null ");
      } else {
         for (int i = 0; i < this.m_advVector.size(); i++) {
            String sBuffer = (String)this.m_advVector.elementAt(i);
            GameObject.LogLine("                        + " + sBuffer);
         }
      }
   }

   void delete() {
      if (this.m_advVector != null) {
         this.m_advVector.removeAllElements();
      }

      this.m_advVector = null;
   }
}
