public class Transition extends GraphObject {
   float m_fProbability;
   String m_sPredecessor = null;
   Verb m_verb = null;
   MediaList m_animations = null;

   public Animation GetAnimation(int nIndex) {
      return (Animation)this.m_animations.GetObject(nIndex);
   }

   public int GetAnimCount() {
      return this.m_animations == null ? 0 : this.m_animations.GetSize();
   }

   public void SetVerb(Verb verb) {
      this.m_verb = verb;
   }

   public Verb GetVerb() {
      return this.m_verb;
   }

   public void SetPredecessor(String sName) {
      this.m_sPredecessor = sName;
   }

   public String GetPredecessor() {
      return this.m_sPredecessor;
   }

   public void SetAnimations(MediaList animationList) {
      this.m_animations = animationList;
   }

   void Show() {
      if (this.m_verb != null) {
         GameObject.LogLine("  Transition : " + this.m_sPredecessor + " -> " + this.m_verb.m_sName);
      } else {
         GameObject.LogLine("  Transition : " + this.m_sPredecessor + "  -> null");
      }

      GameObject.LogLine("    Animations: ");
      if (this.m_animations != null) {
         this.m_animations.Show();
      }

      super.Show();
   }

   public float GetProbability() {
      return this.m_fProbability;
   }

   void delete() {
      if (this.m_animations != null) {
         this.m_animations.delete();
      }

      this.m_animations = null;
      if (this.m_verb != null) {
         this.m_verb.delete();
      }

      this.m_verb = null;
      super.delete();
   }

   public void AddAnimation(Animation animation) {
      if (this.m_animations == null) {
         this.m_animations = new MediaList();
      }

      this.m_animations.AddObject(animation);
   }
}
