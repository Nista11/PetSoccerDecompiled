public class MediaObject {
   String m_sName;
   Context m_pattContext = null;

   MediaObject(String sName) {
      this.m_sName = sName;
   }

   public String GetName() {
      return this.m_sName;
   }

   public void SetPattContext(Context context) {
      int nSize = context.GetDimension();
      this.m_pattContext = new Context(nSize);

      for (int i = 0; i < nSize; i++) {
         this.m_pattContext.SetValue(i, context.GetValue(i));
      }
   }

   public Context GetContext() {
      return this.m_pattContext;
   }

   void delete() {
      if (this.m_pattContext != null) {
         this.m_pattContext.delete();
      }

      this.m_pattContext = null;
   }

   public int CheckContext(Context context) {
      int nCount = 0;
      int nSize = context.GetDimension();

      for (int i = 0; i < nSize; i++) {
         String sValueContext = context.GetValue(i);
         String sValuePattern = this.m_pattContext.GetValue(i);
         if (!sValuePattern.equals("Any")) {
            if (sValuePattern.equals("No_defined")) {
               if (!sValueContext.equals("No_defined")) {
                  nCount = -1;
                  break;
               }
            } else {
               if (!sValuePattern.equals(sValueContext)) {
                  nCount = -1;
                  break;
               }

               nCount++;
            }
         }
      }

      return nCount;
   }
}
