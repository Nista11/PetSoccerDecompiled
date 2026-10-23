public class ReplayData {
   Vector vPos = null;
   Vector vDir = null;
   Vector vSpeed = null;
   String sAnimName = null;
   String sFxName = null;
   int nAnimRep = 0;
   static final String sEmpty = "";

   public String toString() {
      return new String("anim " + this.sAnimName + " r " + this.nAnimRep + " fx " + this.sFxName);
   }

   ReplayData(Vector vP, Vector vD, Vector vS) {
      this.vPos = vP;
      this.vDir = vD;
      this.vSpeed = vS;
   }

   ReplayData(Vector vP, Vector vD, Vector vS, String sA, int nAr, String sFx) {
      this.vPos = vP;
      this.vDir = vD;
      this.vSpeed = vS;
      if (sA == null) {
         this.sAnimName = "";
      } else {
         this.sAnimName = new String(sA);
      }

      if (sFx == null) {
         this.sFxName = "";
      } else {
         this.sFxName = new String(sFx);
      }

      this.nAnimRep = nAr;
   }

   void Set(Vector vP, Vector vD, Vector vS, String sA, int nAr, String sFx) {
      if (vP != null) {
         this.vPos.Set(vP);
      } else {
         this.vPos.Zero();
      }

      if (vD != null) {
         this.vDir.Set(vD);
      } else {
         this.vDir.Zero();
      }

      if (vS != null) {
         this.vSpeed.Set(vS);
      } else {
         this.vSpeed.Zero();
      }

      if (sA == null) {
         this.sAnimName = "";
      } else {
         this.sAnimName = new String(sA);
      }

      if (sFx == null) {
         this.sFxName = "";
      } else {
         this.sFxName = new String(sFx);
      }

      this.nAnimRep = nAr;
   }

   void Set(Vector vP, Vector vD, Vector vS, String sFx) {
      if (vP != null) {
         this.vPos.Set(vP);
      } else {
         this.vPos.Zero();
      }

      if (vD != null) {
         this.vDir.Set(vD);
      } else {
         this.vDir.Zero();
      }

      if (vS != null) {
         this.vSpeed.Set(vS);
      } else {
         this.vSpeed.Zero();
      }

      if (sFx == null) {
         this.sFxName = "";
      } else {
         this.sFxName = new String(sFx);
      }
   }

   void SetFxName(String sFx) {
      if (sFx == null) {
         this.sFxName = "";
      } else {
         this.sFxName = new String(sFx);
      }
   }

   void delete() {
      this.vPos = null;
      this.vDir = null;
      this.vSpeed = null;
      this.sAnimName = null;
      this.sFxName = null;
   }
}
