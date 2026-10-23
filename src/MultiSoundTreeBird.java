public class MultiSoundTreeBird extends MultiSoundDummy {
   public void InitSound() {
      super.fMinTime = 10.0F;
      super.fMaxTime = 25.0F;
      super.m_FileNames = new String[]{"Data/Sounds/bird01.wav", "Data/Sounds/bird02.wav", "Data/Sounds/bird03.wav"};
      super.InitSound();
   }
}
