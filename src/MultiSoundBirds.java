public class MultiSoundBirds extends MultiSoundDummy {
   public void InitSound() {
      super.fMinTime = 5.0F;
      super.fMaxTime = 15.0F;
      super.m_FileNames = new String[]{"Data/Sounds/birds02.wav", "Data/Sounds/birds03.wav", "Data/Sounds/birds04.wav", "Data/Sounds/birds05.wav"};
      super.InitSound();
   }
}
