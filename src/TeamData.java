public class TeamData {
   UITexture m_cLogo = null;
   String m_sName = "";
   String m_sNameAbr = "";
   String m_sNameMin = "";
   String m_sInfo = "";
   String m_sPlayers = "";
   int m_nAnimalType = -1;
   int m_nAnimalClothes = 0;
   int m_nSkillStrength = 80;
   int m_nSkillAccuracy = 80;
   int m_nSkillTurning = 80;

   TeamData(String sName, String sNameAbr, String sNameMin, String sInfo, String sPlayers, UITexture cLogo, int nAnimal) {
      this.m_sName = sName;
      this.m_sNameAbr = sNameAbr;
      this.m_sNameMin = sNameMin;
      this.m_sInfo = sInfo;
      this.m_sPlayers = sPlayers;
      this.m_cLogo = cLogo;
      this.m_nAnimalType = nAnimal;
      this.m_nSkillStrength = ETeams.GetSkillStrength(nAnimal);
      this.m_nSkillAccuracy = ETeams.GetSkillAccuracy(nAnimal);
      this.m_nSkillTurning = ETeams.GetSkillTurning(nAnimal);
   }

   TeamData(TeamData cData) {
      this.m_sName = new String(cData.m_sName);
      this.m_sNameAbr = new String(cData.m_sNameAbr);
      this.m_sNameMin = new String(cData.m_sNameMin);
      this.m_sInfo = cData.m_sInfo;
      this.m_sPlayers = cData.m_sPlayers;
      this.m_cLogo = cData.m_cLogo;
      this.m_nAnimalType = cData.m_nAnimalType;
      this.m_nSkillStrength = cData.m_nSkillStrength;
      this.m_nSkillAccuracy = cData.m_nSkillAccuracy;
      this.m_nSkillTurning = cData.m_nSkillTurning;
   }

   void SetClothesId(int nClothes) {
      this.m_nAnimalClothes = nClothes;
   }

   boolean IsAvailable() {
      return CoreLogic.GetPlayer() != null ? CoreLogic.GetPlayer().IsTeamAvailable(this.m_nAnimalType) : true;
   }
}
