public class Species {
   String m_sName = null;
   AdverbSpace m_advSpace;
   String m_sMeshFileName;
   java.util.Vector m_verbs = null;
   java.util.Vector m_transitions = null;

   public boolean LoadData(String sFileName) {
      ParseKeyword root = GameObject.ParseFile(sFileName);
      if (root == null) {
         GameObject.CrashLog("No file !\n");
         return false;
      }

      for (ParseKeyword key = root; key != null; key = key.GetNext()) {
         if (key.Equals("Name")) {
            this.m_sName = key.GetSParam(0);
         }

         if (key.Equals("Mesh")) {
            this.m_sMeshFileName = key.GetSParam(0);
         }

         if (key.Equals("AdverbSpace")) {
            this.LoadAdverbSpace(key);
         }

         if (key.Equals("ActivityGraph")) {
            this.LoadActivityGraph(key);
         }
      }

      return true;
   }

   public void LoadAdverbSpace(ParseKeyword adverbSpace) {
      for (ParseKeyword adverb = adverbSpace.GetChild(); adverb != null; adverb = adverb.GetNext()) {
         if (adverb.Equals("Adverb")) {
            this.m_advSpace.AddAdverb(adverb.GetSParam(0));

            for (ParseKeyword value = adverb.GetChild(); value != null; value = value.GetNext()) {
               if (value.Equals("Value")) {
                  this.m_advSpace.AddValue(adverb.GetSParam(0), value.GetSParam(0));
               }
            }
         }
      }
   }

   public void LoadActivityGraph(ParseKeyword actGraph) {
      for (ParseKeyword object = actGraph.GetChild(); object != null; object = object.GetNext()) {
         if (object.Equals("Verb")) {
            Verb verb = new Verb();
            String sName = object.GetSParam(0);
            verb.SetName(sName);

            for (ParseKeyword attrib = object.GetChild(); attrib != null; attrib = attrib.GetNext()) {
               if (attrib.Equals("StartAnimations")) {
                  verb.SetStartAnimations(this.ReadAnims(attrib));
               }

               if (attrib.Equals("InnerAnimations")) {
                  verb.SetInnerAnimations(this.ReadAnims(attrib));
               }

               if (attrib.Equals("EndAnimations")) {
                  verb.SetEndAnimations(this.ReadAnims(attrib));
               }

               if (attrib.Equals("Sounds")) {
                  verb.SetSounds(this.ReadSounds(attrib));
               }

               if (attrib.Equals("Stable")) {
                  verb.m_bStable = attrib.GetIParam(0) != 0;
               }

               if (attrib.Equals("MorphTime")) {
                  verb.m_fMorphTime = attrib.GetFParam(0);
               }

               if (attrib.Equals("AngleSpeed")) {
                  verb.m_AngleSpeed = attrib.GetFParam(0);
               }

               if (attrib.Equals("Physics")) {
                  verb.m_bPhysic = attrib.GetIParam(0) != 0;
                  verb.m_nPhysicType = attrib.GetIParam(1);
               }
            }

            this.AddVerb(verb);
         }

         if (object.Equals("Transition")) {
            Transition trans = new Transition();
            String sSource = object.GetSParam(0);
            String var11 = object.GetSParam(1);
            trans.SetVerb(this.GetVerb(var11));
            trans.SetName(var11);
            trans.SetPredecessor(sSource);

            for (ParseKeyword var9 = object.GetChild(); var9 != null; var9 = var9.GetNext()) {
               if (var9.Equals("Animations")) {
                  trans.SetAnimations(this.ReadAnims(var9));
               }

               if (var9.Equals("Sounds")) {
                  trans.SetSounds(this.ReadSounds(var9));
               }

               if (var9.Equals("Probability")) {
                  trans.m_fProbability = var9.GetFParam(0);
               }

               if (var9.Equals("MorphTime")) {
                  trans.m_fMorphTime = var9.GetFParam(0);
               }

               if (var9.Equals("Physics")) {
                  trans.m_bPhysic = var9.GetIParam(0) != 0;
                  trans.m_nPhysicType = var9.GetIParam(1);
               }
            }

            this.AddTransition(trans);
            Verb var10 = this.GetVerb(sSource);
            var10.AddTransition(trans);
         }
      }
   }

   MediaList ReadSounds(ParseKeyword soundNode) {
      MediaList sounds = new MediaList();
      int nSizeContext = this.m_advSpace.GetDimension();

      for (ParseKeyword node = soundNode.GetChild(); node != null; node = node.GetNext()) {
         if (node.Equals("Sound")) {
            Sound sound = new Sound(node.GetSParam(0));
            Context context = new Context(nSizeContext);

            for (ParseKeyword subnode = node.GetChild(); subnode != null; subnode = subnode.GetNext()) {
               if (subnode.Equals("Context")) {
                  for (int c = 0; c < nSizeContext; c++) {
                     context.SetValue(subnode.GetSParam(0), subnode.GetSParam(1), this.m_advSpace);
                  }
               }

               if (subnode.Equals("Length")) {
                  sound.m_fLength = subnode.GetFParam(0);
               }

               if (subnode.Equals("RangeMin")) {
                  sound.m_fRangeMin = subnode.GetFParam(0);
               }

               if (subnode.Equals("RangeMax")) {
                  sound.m_fRangeMax = subnode.GetFParam(0);
               }

               if (subnode.Equals("Pause")) {
                  sound.m_fPause = subnode.GetFParam(0);
               }

               if (subnode.Equals("Cyclic")) {
                  sound.m_bIsCyclic = subnode.GetIParam(0) != 0;
               }
            }

            sound.SetPattContext(context);
            sounds.AddObject(sound);
         }
      }

      return sounds;
   }

   public int GetVerbCount() {
      return this.m_verbs.size();
   }

   Species() {
      this.m_advSpace = new AdverbSpace();
      this.m_verbs = new java.util.Vector();
      this.m_transitions = new java.util.Vector();
   }

   public String GetName() {
      return this.m_sName;
   }

   public void AddVerb(Verb verb) {
      this.m_verbs.addElement(verb);
   }

   public Verb GetVerb(String sName) {
      int nIndex = -1;
      int nSize = this.m_verbs.size();

      for (int i = 0; i < nSize; i++) {
         Verb verb = (Verb)this.m_verbs.elementAt(i);
         if (sName.equals(verb.GetName())) {
            nIndex = i;
            break;
         }
      }

      return nIndex == -1 ? null : (Verb)this.m_verbs.elementAt(nIndex);
   }

   public Verb GetVerb(int nIndex) {
      return this.m_verbs.size() > 0 ? (Verb)this.m_verbs.elementAt(nIndex) : null;
   }

   public void AddTransition(Transition trans) {
      this.m_transitions.addElement(trans);
   }

   public Transition GetTransition(String sSource, String sDest) {
      int nIndex = -1;
      int nSize = this.m_transitions.size();

      for (int i = 0; i < nSize; i++) {
         Transition trans = (Transition)this.m_transitions.elementAt(i);
         String sSourceName = trans.GetPredecessor();
         String sDestName = trans.GetName();
         if (sSourceName.equals(sSourceName) && sDest.equals(sDestName)) {
            nIndex = i;
            break;
         }
      }

      return nIndex == -1 ? null : (Transition)this.m_transitions.elementAt(nIndex);
   }

   public Transition GetTransition(int nIndex) {
      return this.m_transitions.size() > 0 ? (Transition)this.m_transitions.elementAt(nIndex) : null;
   }

   public int GetTransCount() {
      return this.m_transitions.size();
   }

   MediaList ReadAnims(ParseKeyword animNode) {
      MediaList animations = new MediaList();
      int nSizeContext = this.m_advSpace.GetDimension();

      for (ParseKeyword node = animNode.GetChild(); node != null; node = node.GetNext()) {
         if (node.Equals("Animation")) {
            Animation anim = new Animation(node.GetSParam(0));
            Context context = new Context(nSizeContext);

            for (ParseKeyword subnode = node.GetChild(); subnode != null; subnode = subnode.GetNext()) {
               if (subnode.Equals("Context")) {
                  context.SetValue(subnode.GetSParam(0), subnode.GetSParam(1), this.m_advSpace);
               }

               if (subnode.Equals("Speed")) {
                  anim.m_fSpeed = subnode.GetFParam(0);
               }

               if (subnode.Equals("Frequency")) {
                  anim.m_fFrequency = subnode.GetFParam(0);
               }
            }

            anim.SetPattContext(context);
            animations.AddObject(anim);
         }
      }

      return animations;
   }

   void Show() {
      if (this.m_advSpace != null) {
         this.m_advSpace.Show();
      } else {
         GameObject.LogLine(" No adverb space ");
      }

      GameObject.LogLine("VERBS : ");

      for (int i = 0; i < this.m_verbs.size(); i++) {
         Verb cVerb = (Verb)this.m_verbs.elementAt(i);
         cVerb.Show();
      }

      GameObject.LogLine("TRANSITIONS : ");

      for (int i = 0; i < this.m_transitions.size(); i++) {
         Transition cTrans = (Transition)this.m_transitions.elementAt(i);
         cTrans.Show();
      }
   }

   void delete() {
      if (this.m_advSpace != null) {
         this.m_advSpace.delete();
      }

      this.m_advSpace = null;
      if (this.m_transitions != null) {
         for (int i = 0; i < this.m_transitions.size(); i++) {
            ((Transition)this.m_transitions.elementAt(i)).delete();
         }

         this.m_transitions.removeAllElements();
         this.m_transitions = null;
      }

      if (this.m_verbs != null) {
         for (int i = 0; i < this.m_verbs.size(); i++) {
            ((Verb)this.m_verbs.elementAt(i)).delete();
         }

         this.m_verbs.removeAllElements();
         this.m_verbs = null;
      }
   }
}
