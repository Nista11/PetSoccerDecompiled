public class MediaList {
   protected java.util.Vector m_objects = new java.util.Vector();

   public int GetMatching(int nIndex, Context currContext) {
      return this.GetObject(nIndex).CheckContext(currContext);
   }

   MediaList() {
   }

   public void AddObject(MediaObject object) {
      this.m_objects.addElement(object);
   }

   public MediaObject GetObject(int nIndex) {
      return (MediaObject)this.m_objects.elementAt(nIndex);
   }

   public int GetSize() {
      return this.m_objects.size();
   }

   public MediaObject FindBest(Context currContext) {
      int nIndMax = 0;
      int nValueMax = -1;
      int nSize = this.m_objects.size();

      for (int i = 0; i < nSize; i++) {
         MediaObject object = (MediaObject)this.m_objects.elementAt(i);
         int nTmp = object.CheckContext(currContext);
         if (nValueMax < nTmp) {
            nValueMax = nTmp;
            nIndMax = i;
         }
      }

      return nValueMax == -1 ? null : (MediaObject)this.m_objects.elementAt(nIndMax);
   }

   void Show() {
      if (this.m_objects == null) {
         GameObject.LogLine("   - null ");
      } else {
         for (int i = 0; i < this.m_objects.size(); i++) {
            MediaObject cBuffer = (MediaObject)this.m_objects.elementAt(i);
            GameObject.LogLine("       - " + cBuffer.m_sName + "  Context: ");
            cBuffer.m_pattContext.Show();
         }
      }
   }

   void delete() {
      if (this.m_objects != null) {
         for (int i = 0; i < this.m_objects.size(); i++) {
            ((MediaObject)this.m_objects.elementAt(i)).delete();
         }

         this.m_objects.removeAllElements();
         this.m_objects = null;
      }
   }
}
