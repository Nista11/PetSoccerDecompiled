public class ETeams {
   private static TeamData _TEAM_BEAR = null;
   private static TeamData _TEAM_BULL = null;
   private static TeamData _TEAM_CHICKEN = null;
   private static TeamData _TEAM_DINO = null;
   private static TeamData _TEAM_FROG = null;
   private static TeamData _TEAM_GIRAFFE = null;
   private static TeamData _TEAM_GORILLA = null;
   private static TeamData _TEAM_LION = null;
   private static TeamData _TEAM_PANTHER = null;
   private static TeamData _TEAM_SHARK = null;
   private static TeamData _TEAM_TURTLE = null;
   private static TeamData _TEAM_ROBO = null;
   private static int[] m_nSkillsStrength = new int[]{90, 100, 80, 95, 85, 95, 90, 90, 90, 95, 90, 80};
   private static int[] m_nSkillsAccuracy = new int[]{90, 90, 90, 85, 85, 95, 90, 100, 100, 90, 100, 95};
   private static int[] m_nSkillsTurning = new int[]{90, 80, 100, 90, 100, 80, 90, 80, 80, 85, 80, 95};
   private static TeamData[] tTeams = null;

   static int GetHomeField(int nAnimal) {
      switch (nAnimal) {
         case 0:
            return 0;
         case 1:
            return 1;
         case 2:
            return 2;
         case 3:
            return 3;
         case 4:
            return 4;
         case 5:
            return 5;
         case 6:
            return 6;
         case 7:
            return 7;
         case 8:
            return 8;
         case 9:
            return 9;
         case 10:
            return 10;
         case 11:
            return 11;
         default:
            return -1;
      }
   }

   static void InitTeamData() {
      _TEAM_BEAR = new TeamData(
         Text.Get("&TeamBears&"),
         Text.Get("&TeamBearsAbr&"),
         Text.Get("&TeamBearsMin&"),
         Text.Get("&TeamBearsInfo&"),
         Text.Get("&TeamBearsPlayers&"),
         ETeamLogos._LOGO_BEAR,
         0
      );
      _TEAM_BULL = new TeamData(
         Text.Get("&TeamBulls&"),
         Text.Get("&TeamBullsAbr&"),
         Text.Get("&TeamBullsMin&"),
         Text.Get("&TeamBullsInfo&"),
         Text.Get("&TeamBullsPlayers&"),
         ETeamLogos._LOGO_BULL,
         1
      );
      _TEAM_CHICKEN = new TeamData(
         Text.Get("&TeamChickens&"),
         Text.Get("&TeamChickensAbr&"),
         Text.Get("&TeamChickensMin&"),
         Text.Get("&TeamChickensInfo&"),
         Text.Get("&TeamChickensPlayers&"),
         ETeamLogos._LOGO_CHICKEN,
         2
      );
      _TEAM_DINO = new TeamData(
         Text.Get("&TeamDinos&"),
         Text.Get("&TeamDinosAbr&"),
         Text.Get("&TeamDinosMin&"),
         Text.Get("&TeamDinosInfo&"),
         Text.Get("&TeamDinosPlayers&"),
         ETeamLogos._LOGO_DINO,
         3
      );
      _TEAM_FROG = new TeamData(
         Text.Get("&TeamFrogs&"),
         Text.Get("&TeamFrogsAbr&"),
         Text.Get("&TeamFrogsMin&"),
         Text.Get("&TeamFrogsInfo&"),
         Text.Get("&TeamFrogsPlayers&"),
         ETeamLogos._LOGO_FROG,
         4
      );
      _TEAM_GIRAFFE = new TeamData(
         Text.Get("&TeamGiraffes&"),
         Text.Get("&TeamGiraffesAbr&"),
         Text.Get("&TeamGiraffesMin&"),
         Text.Get("&TeamGiraffesInfo&"),
         Text.Get("&TeamGiraffesPlayers&"),
         ETeamLogos._LOGO_GIRAFFE,
         5
      );
      _TEAM_GORILLA = new TeamData(
         Text.Get("&TeamGorillas&"),
         Text.Get("&TeamGorillasAbr&"),
         Text.Get("&TeamGorillasMin&"),
         Text.Get("&TeamGorillasInfo&"),
         Text.Get("&TeamGorillasPlayers&"),
         ETeamLogos._LOGO_GORILLA,
         6
      );
      _TEAM_LION = new TeamData(
         Text.Get("&TeamLions&"),
         Text.Get("&TeamLionsAbr&"),
         Text.Get("&TeamLionsMin&"),
         Text.Get("&TeamLionsInfo&"),
         Text.Get("&TeamLionsPlayers&"),
         ETeamLogos._LOGO_LION,
         7
      );
      _TEAM_PANTHER = new TeamData(
         Text.Get("&TeamPanthers&"),
         Text.Get("&TeamPanthersAbr&"),
         Text.Get("&TeamPanthersMin&"),
         Text.Get("&TeamPanthersInfo&"),
         Text.Get("&TeamPanthersPlayers&"),
         ETeamLogos._LOGO_PANTHER,
         8
      );
      _TEAM_SHARK = new TeamData(
         Text.Get("&TeamSharks&"),
         Text.Get("&TeamSharksAbr&"),
         Text.Get("&TeamSharksMin&"),
         Text.Get("&TeamSharksInfo&"),
         Text.Get("&TeamSharksPlayers&"),
         ETeamLogos._LOGO_SHARK,
         9
      );
      _TEAM_TURTLE = new TeamData(
         Text.Get("&TeamTurtles&"),
         Text.Get("&TeamTurtlesAbr&"),
         Text.Get("&TeamTurtlesMin&"),
         Text.Get("&TeamTurtlesInfo&"),
         Text.Get("&TeamTurtlesPlayers&"),
         ETeamLogos._LOGO_TURTLE,
         10
      );
      _TEAM_ROBO = new TeamData(
         Text.Get("&TeamRobos&"),
         Text.Get("&TeamRobosAbr&"),
         Text.Get("&TeamRobosMin&"),
         Text.Get("&TeamRobosInfo&"),
         Text.Get("&TeamRobosPlayers&"),
         ETeamLogos._LOGO_ROBO,
         11
      );
      tTeams = new TeamData[]{
         _TEAM_BEAR,
         _TEAM_BULL,
         _TEAM_CHICKEN,
         _TEAM_DINO,
         _TEAM_FROG,
         _TEAM_GIRAFFE,
         _TEAM_GORILLA,
         _TEAM_LION,
         _TEAM_PANTHER,
         _TEAM_SHARK,
         _TEAM_TURTLE,
         _TEAM_ROBO
      };
   }

   static TeamData GetTeamData(int nAnimal) {
      if (tTeams == null) {
         InitTeamData();
      }

      if (nAnimal >= tTeams.length || nAnimal < 0) {
         Tools.CrashLogWarning("ETeams proba pobrania zespolu spoza zakresu " + nAnimal);
         nAnimal %= tTeams.length;
      }

      return tTeams[nAnimal];
   }

   static TeamData[] GetTeamDataTab() {
      if (tTeams == null) {
         InitTeamData();
      }

      return tTeams;
   }

   static int GetSkillStrength(int nAnimal) {
      return m_nSkillsStrength[nAnimal];
   }

   static int GetSkillTurning(int nAnimal) {
      return m_nSkillsTurning[nAnimal];
   }

   static int GetSkillAccuracy(int nAnimal) {
      return m_nSkillsAccuracy[nAnimal];
   }
}
