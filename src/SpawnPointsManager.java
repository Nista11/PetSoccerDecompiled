public class SpawnPointsManager {
   static final int FB_NUMBER = 7;
   static SpawnPoint[] tTeamLeftSpawnPoints = new SpawnPoint[7];
   static SpawnPoint[] tTeamRightSpawnPoints = new SpawnPoint[7];
   static SpawnPoint[] tTeamLeftStartSpawnPoints = new SpawnPoint[7];
   static SpawnPoint[] tTeamRightStartSpawnPoints = new SpawnPoint[7];
   static SpawnPoint[] tTeamLeftPresentationSpawnPoints = new SpawnPoint[7];
   static SpawnPoint[] tTeamRightPresentationSpawnPoints = new SpawnPoint[7];
   static SpawnPoint cReferee = null;
   static SpawnPoint cRefereeStart = null;
   static SpawnPoint cRefereePresentation = null;
   static boolean bShown = false;

   static void AddRefereeSpawnPoint(SpawnPoint cPoint) {
      if (cPoint.bStart) {
         cRefereeStart = cPoint;
      } else if (cPoint.bPresentation) {
         cRefereePresentation = cPoint;
      } else {
         cReferee = cPoint;
      }
   }

   static void AddSpawnPoint(SpawnPoint cPoint) {
      if (cPoint instanceof SpawnPointRight) {
         if (cPoint.nNumber == -1) {
            Tools.CrashLogWarning("[SpawnPointManager.AddSpawnPoint] Spawnpoint " + cPoint.GetName() + " nie ma numeru");
         }

         if (cPoint.bStart) {
            AddToTab(cPoint, tTeamRightStartSpawnPoints);
         } else if (cPoint.bPresentation) {
            AddToTab(cPoint, tTeamRightPresentationSpawnPoints);
         } else {
            AddToTab(cPoint, tTeamRightSpawnPoints);
         }
      } else if (cPoint instanceof SpawnPointLeft) {
         if (cPoint.nNumber == -1) {
            Tools.CrashLogWarning("[SpawnPointManager.AddSpawnPoint] Spawnpoint " + cPoint.GetName() + " nie ma numeru");
         }

         if (cPoint.bStart) {
            AddToTab(cPoint, tTeamLeftStartSpawnPoints);
         } else if (cPoint.bPresentation) {
            AddToTab(cPoint, tTeamLeftPresentationSpawnPoints);
         } else {
            AddToTab(cPoint, tTeamLeftSpawnPoints);
         }
      } else if (cPoint instanceof SpawnPoint && cPoint.bReferee) {
         AddRefereeSpawnPoint(cPoint);
      }

      cPoint.DeactivateOnModule();
   }

   static void GetRefereeSpawnPoints(SpawnPoint[] tSP) {
      tSP[0] = cReferee;
      tSP[1] = cRefereeStart;
      tSP[2] = cRefereePresentation;
      if (tSP[0] == null) {
         Tools.CrashLogWarning("[SpawnPointManager.GetRefereeSpawnPoints] brak spawnpointa dla sedziego");
      }

      if (tSP[1] == null) {
         Tools.CrashLogWarning("[SpawnPointManager.GetRefereeSpawnPoints] brak spawnpointa startowego dla sedziego");
         tSP[1] = tSP[0];
      }

      if (tSP[2] == null) {
         Tools.CrashLogWarning("[SpawnPointManager.GetRefereeSpawnPoints] brak spawnpointa prezentacji dla sedziego");
         tSP[2] = tSP[0];
      }
   }

   static void Reset() {
      ResetTab(tTeamLeftSpawnPoints);
      ResetTab(tTeamRightSpawnPoints);
      ResetTab(tTeamLeftStartSpawnPoints);
      ResetTab(tTeamRightStartSpawnPoints);
      ResetTab(tTeamLeftPresentationSpawnPoints);
      ResetTab(tTeamRightPresentationSpawnPoints);
      cReferee = null;
      cRefereeStart = null;
      cRefereePresentation = null;
   }

   static void GetSpawnPoints(int nTeam, int nIndex, SpawnPoint[] tSP) {
      if (!bShown) {
         bShown = true;
      }

      if (nIndex >= 7) {
         tSP[0] = null;
         tSP[1] = null;
         tSP[2] = null;
      } else {
         if (nTeam == 0) {
            tSP[0] = tTeamLeftSpawnPoints[nIndex];
            if (tSP[0] == null) {
               Tools.CrashLogWarning("[SpawnPointManager.GetSpawnPoints] brak spawnpointa startowego");
            }

            tSP[1] = tTeamLeftStartSpawnPoints[nIndex];
            if (tSP[1] == null) {
               tSP[1] = tSP[0];
               Tools.CrashLogWarning("[SpawnPointManager.GetSpawnPoints] brak spawnpointa startowego");
            }

            tSP[2] = tTeamLeftPresentationSpawnPoints[nIndex];
            if (tSP[2] == null) {
               tSP[2] = tSP[0];
               Tools.CrashLogWarning("[SpawnPointManager.GetSpawnPoints] brak spawnpointa do prezentacji");
            }
         } else {
            tSP[0] = tTeamRightSpawnPoints[nIndex];
            if (tSP[0] == null) {
               Tools.CrashLogWarning("[SpawnPointManager.GetSpawnPoints] brak spawnpointa startowego");
            }

            tSP[1] = tTeamRightStartSpawnPoints[nIndex];
            if (tSP[1] == null) {
               tSP[1] = tSP[0];
               Tools.CrashLogWarning("[SpawnPointManager.GetSpawnPoints] brak spawnpointa startowego");
            }

            tSP[2] = tTeamRightPresentationSpawnPoints[nIndex];
            if (tSP[2] == null) {
               tSP[2] = tSP[0];
               Tools.CrashLogWarning("[SpawnPointManager.GetSpawnPoints] brak spawnpointa do prezentacji");
            }
         }
      }
   }

   static void ResetTab(SpawnPoint[] tab) {
      for (int i = 0; i < 7; i++) {
         tab[i] = null;
      }

      tab = new SpawnPoint[7];
   }

   static void AddToTab(SpawnPoint cPoint, SpawnPoint[] tTab) {
      int nIndex = cPoint.nNumber;
      if (nIndex == -1) {
         do {
            nIndex++;
         } while (nIndex < 7 && tTab[nIndex] != null);
      }

      if (tTab[nIndex] != null) {
         Tools.CrashLogWarning(
            "\n\n[SpawnPointManager.AddToTab] proba nadpisania spawnpointa \n"
               + cPoint
               + "\n na spawnpoint \n"
               + tTab[nIndex]
               + "\n  (mozliwe, ze czesc jest z numerkami czesc bez)\n\n"
         );
      } else {
         tTab[nIndex] = cPoint;
      }
   }

   void ShowTabs() {
   }

   String TabToString(SpawnPoint[] t) {
      int i = 0;

      while (i < t.length) {
         i++;
      }

      return null;
   }
}
