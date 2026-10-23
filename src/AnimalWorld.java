public class AnimalWorld {
   static Module m_currModule = null;

   static void SetModule(Module mod) {
      m_currModule = mod;
   }

   static Module GetModule() {
      return m_currModule;
   }
}
