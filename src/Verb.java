public class Verb extends GraphObject {
   boolean m_bStable = true;
   float m_AngleSpeed;
   MediaList m_startAnims = null;
   MediaList m_innerAnims = null;
   MediaList m_endAnims = null;
   protected java.util.Vector m_successors = new java.util.Vector();

   public void SetStartAnimations(MediaList animationList) {
      this.m_startAnims = animationList;
   }

   public void AddInnerAnimation(Animation animation) {
      if (this.m_innerAnims == null) {
         this.m_innerAnims = new MediaList();
      }

      this.m_innerAnims.AddObject(animation);
   }

   public Animation GetInnerAnimation(int nIndex) {
      return (Animation)this.m_innerAnims.GetObject(nIndex);
   }

   public void AddEndAnimation(Animation animation) {
      if (this.m_endAnims == null) {
         this.m_endAnims = new MediaList();
      }

      this.m_endAnims.AddObject(animation);
   }

   public Animation GetEndAnimation(int nIndex) {
      return (Animation)this.m_endAnims.GetObject(nIndex);
   }

   Verb() {
   }

   public int GetInnerAnimCount() {
      return this.m_innerAnims == null ? 0 : this.m_innerAnims.GetSize();
   }

   public Transition GetSuccessor(int nIndex) {
      return (Transition)this.m_successors.elementAt(nIndex);
   }

   public Transition GetSuccessor(String sName) {
      int nIndex = -1;
      int nSize = this.m_successors.size();

      for (int i = 0; i < nSize; i++) {
         Transition trans = (Transition)this.m_successors.elementAt(i);
         if (sName.equals(trans.m_sName)) {
            nIndex = i;
            break;
         }
      }

      return nIndex == -1 ? null : (Transition)this.m_successors.elementAt(nIndex);
   }

   public int GetEndAnimCount() {
      return this.m_endAnims == null ? 0 : this.m_endAnims.GetSize();
   }

   public void AddTransition(Transition trans) {
      this.m_successors.addElement(trans);
   }

   public void AddStartAnimation(Animation animation) {
      if (this.m_startAnims == null) {
         this.m_startAnims = new MediaList();
      }

      this.m_startAnims.AddObject(animation);
   }

   public Animation GetStartAnimation(int nIndex) {
      return (Animation)this.m_startAnims.GetObject(nIndex);
   }

   public Animation GetStartAnimation(String sName) {
      int nIndex = -1;
      int nSize = this.m_startAnims.m_objects.size();

      for (int i = 0; i < nSize; i++) {
         Animation cAnimation = (Animation)this.m_startAnims.m_objects.elementAt(i);
         if (sName.equals(cAnimation.GetName())) {
            nIndex = i;
            break;
         }
      }

      return nIndex == -1 ? null : (Animation)this.m_startAnims.m_objects.elementAt(nIndex);
   }

   public int GetStartAnimCount() {
      return this.m_startAnims == null ? 0 : this.m_startAnims.GetSize();
   }

   public void SetInnerAnimations(MediaList animationList) {
      this.m_innerAnims = animationList;
   }

   public void SetEndAnimations(MediaList animationList) {
      this.m_endAnims = animationList;
   }

   public int GetSuccCount() {
      return this.m_successors.size();
   }

   void Show() {
      GameObject.LogLine("  Verb: " + super.m_sName);
      GameObject.LogLine("    StartAnims: ");
      if (this.m_startAnims != null) {
         this.m_startAnims.Show();
      }

      GameObject.LogLine("    InnerAnims: ");
      if (this.m_innerAnims != null) {
         this.m_innerAnims.Show();
      }

      GameObject.LogLine("    EndAnims: ");
      if (this.m_endAnims != null) {
         this.m_endAnims.Show();
      }

      super.Show();
   }

   void delete() {
      if (this.m_startAnims != null) {
         this.m_startAnims.delete();
      }

      this.m_startAnims = null;
      if (this.m_innerAnims != null) {
         this.m_innerAnims.delete();
      }

      this.m_innerAnims = null;
      if (this.m_endAnims != null) {
         this.m_endAnims.delete();
      }

      this.m_endAnims = null;
      if (this.m_successors != null) {
         this.m_successors.removeAllElements();
      }

      super.delete();
   }
}
