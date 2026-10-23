class SGObject {
   int nID = -1;
   GameObject cObj = null;
   String sClassName = null;

   SGObject(GameObject go) {
      this.cObj = go;
      this.nID = this.cObj.GetUniqueID();
      this.sClassName = this.cObj.getClass().getName();
   }

   SGObject(int id, String cl) {
      this.nID = id;
      this.cObj = null;
      this.sClassName = new String(cl);
   }
}
