public class MenuAnimal extends MeshObject {
   boolean m_bHappiness = false;
   Vector m_vStartPos = new Vector(510.0F, 430.0F, 220.0F);
   Vector m_vDestinationPos = null;
   Vector m_vADestinationPos = new Vector(490.0F, 400.0F, 560.0F);
   Vector m_vQDestinationPos = new Vector(430.0F, 390.0F, 530.0F);
   Vector m_vDestinationPosCup = new Vector(450.0F, 420.0F, 540.0F);
   float fSpeed = 0.0F;
   float fASpeed = 250.0F;
   float fQSpeed = 400.0F;
   boolean bQuestionMark = false;
   String[] m_sIdleAnims = new String[]{
      "stoi_rozglada_sie",
      "rozgrzewka_pajacyk",
      "rozgrzewka_przysiady",
      "rozgrzewka_sklony_boki",
      "rozgrzewka_sklony_przod",
      "publicznosc_przeciaganie_sie1",
      "publicznosc_przeciaganie_sie2",
      "publicznosc_zlosc",
      "publicznosc_stoi_nuda",
      "publicznosc_dawajdawaj"
   };
   String[] m_sHappyIdleAnims = new String[]{"publicznosc_radosc", "publicznosc_dawajdawaj"};
   float fAngSpeed = 55.0F;
   float fMinTime = 4.0F;
   float fMaxTime = 8.0F;
   float m_fAnimMorphTime = 0.5F;
   int m_nRandomAnim = -1;

   void SetHappiness(boolean bHappy) {
      this.m_bHappiness = true;
   }

   void GotoPointInstant(Vector vDestination) {
      this.SetPosition(this.m_vStartPos);
      this.GotoPoint(vDestination);
      this.SetSpeed(Vector.Zero);
      this.SetPosition(vDestination);
   }

   void OnAnimEnd(int nID) {
      if (nID == this.m_nRandomAnim) {
         this.CallMethodIn("PlayRandomIdleAnim", SoccerGame.GetRandom(this.fMinTime / 2.0F, this.fMaxTime / 2.0F));
         this.SetAnimMorphTime(this.m_fAnimMorphTime);
         this.PlayAnim("stoi_i_sapie", -1);
      }
   }

   void PlayRandomIdleAnim() {
      if (this.m_bHappiness) {
         this.PlayRandomAnim(this.m_sHappyIdleAnims);
      } else {
         this.PlayRandomAnim(this.m_sIdleAnims);
      }
   }

   void Reset() {
      this.m_bHappiness = false;
      this.DisableCallMethods();
      this.SetSpeed(Vector.Zero);
      this.SetPosition(this.m_vStartPos);
   }

   public void OnDestinationPos() {
      this.SetSpeed(new Vector());
      if (!this.bQuestionMark) {
         this.SetAnimMorphTime(this.m_fAnimMorphTime);
         this.PlayAnim("stoi_i_sapie", -1);
         this.StartAnims();
         this.SetPhysicsType(0);
      } else {
         this.SetAngSpeed(this.fAngSpeed);
      }
   }

   public void OnCreate() {
      this.SetFlag(512);
      this.ClearFlag(4);
      this.ClearFlag(2);
      this.SetMass(0.0F);
      this.SetLighting(true);
      this.SetPosition(this.m_vStartPos);
      this.SetAnimMorphTime(0.5F);
      this.SetLODCoeff(0.01F);
   }

   public void GotoPoint(Vector vDestination) {
      this.DisableCallMethod("PlayRandomIdleAnim");
      Vector vDir = new Vector(vDestination);
      vDir.Sub(this.GetPosition());
      vDir.Normalize();
      if (!this.bQuestionMark) {
         this.SetDir(vDir);
         this.PlayAnim("bieganie", -1);
         this.SetPhysicsType(6);
      } else {
         this.SetPhysicsType(1);
      }

      this.SetDestination(vDestination, 10.0F);
      this.SetSpeed(vDir);
      this.SetSpeedValue(this.fSpeed);
      this.SetAngSpeed(0.0F);
   }

   public void LoadMesh(String sName) {
      super.LoadMesh(sName);
      if (super.MeshName.toLowerCase().endsWith("unavail.3da")) {
         this.bQuestionMark = true;
         this.m_vDestinationPos = this.m_vQDestinationPos;
         this.fSpeed = this.fQSpeed;
      } else {
         this.bQuestionMark = false;
         this.m_vDestinationPos = this.m_vADestinationPos;
         this.fSpeed = this.fASpeed;
      }
   }

   void StartAnims() {
      this.DisableCallMethod("PlayRandomIdleAnim");
      if (!this.m_bHappiness) {
         this.CallMethodIn("PlayRandomIdleAnim", SoccerGame.GetRandom(this.fMinTime / 2.0F, this.fMaxTime / 2.0F));
      } else {
         this.CallMethodIn("PlayRandomIdleAnim", SoccerGame.GetRandom(this.fMinTime / 4.0F, this.fMaxTime / 4.0F));
      }
   }

   void PlayRandomAnim(String[] sAnims) {
      if (sAnims != null) {
         int rnd = SoccerGame.GetRandom(0, 100);
         if (sAnims.length > 0) {
            rnd %= sAnims.length;
            if (sAnims[rnd] != null) {
               this.SetAnimMorphTime(this.m_fAnimMorphTime);
               this.m_nRandomAnim = this.PlayAnim(sAnims[rnd], 1);
            }
         }
      }
   }
}
