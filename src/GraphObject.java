public class GraphObject {
   String m_sName;
   boolean m_bPhysic = false;
   int m_nPhysicType = 0;
   float m_fMorphTime = 0.0F;
   MediaList m_sounds;

   public boolean IsName(String sName) {
      return this.m_sName.equals(sName);
   }

   public void SetPhysicType(int nPhysicType) {
      this.m_nPhysicType = nPhysicType;
   }

   public void SetMorphTime(float fMorphTime) {
      this.m_fMorphTime = fMorphTime;
   }

   GraphObject() {
   }

   public void AddSound(Sound sound) {
      if (this.m_sounds == null) {
         this.m_sounds = new MediaList();
      }

      this.m_sounds.AddObject(sound);
   }

   public Sound GetSound(int nIndex) {
      return (Sound)this.m_sounds.GetObject(nIndex);
   }

   public int GetSoundCount() {
      return this.m_sounds == null ? 0 : this.m_sounds.GetSize();
   }

   public String GetName() {
      return this.m_sName;
   }

   public void SetSounds(MediaList soundList) {
      this.m_sounds = soundList;
   }

   public void SetPhysic(boolean bActive) {
      this.m_bPhysic = bActive;
   }

   void Show() {
      GameObject.LogLine("    Sounds: ");
      if (this.m_sounds != null) {
         this.m_sounds.Show();
      }
   }

   void delete() {
      if (this.m_sounds != null) {
         this.m_sounds.delete();
      }

      this.m_sounds = null;
   }

   public void SetName(String sName) {
      this.m_sName = sName;
   }
}
