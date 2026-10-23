public class ActionFreeTime extends Action {
   public void Inner() {
      float fRnd = GameObject.RandomFloat(100.0F);
      if (GameField.m_cBall.m_bWasGoal || SoccerModule.m_cMatch.m_bMatchEnding && SoccerModule.m_cMatch.m_nScoreLeft != SoccerModule.m_cMatch.m_nScoreRight) {
         if (!(fRnd > 10.0F) && GameField.m_cBall.m_bWasGoal) {
            super.m_cAIFootBaller.SetFreeTimeType("rozgladanie");
         } else if (GameField.m_cBall.m_bWasGoal) {
            if (GameField.m_cBall.m_nTeamGoal == super.m_cAIFootBaller.m_nTeam) {
               super.m_cAIFootBaller.SetFreeTimeType("sukces");
            } else {
               super.m_cAIFootBaller.SetFreeTimeType("pech");
            }
         } else {
            boolean bSocoreLeft = false;
            if ((super.m_cAIFootBaller.m_nTeam != 0 || SoccerModule.m_cMatch.m_nHalfNo != 0)
               && (super.m_cAIFootBaller.m_nTeam != 1 || SoccerModule.m_cMatch.m_nHalfNo != 1 || SoccerModule.m_cMatch.m_bGoldGoal)
               && (super.m_cAIFootBaller.m_nTeam != 0 || !SoccerModule.m_cMatch.m_bGoldGoal)) {
               bSocoreLeft = false;
            } else {
               bSocoreLeft = true;
            }

            if ((!bSocoreLeft || SoccerModule.m_cMatch.m_nScoreLeft <= SoccerModule.m_cMatch.m_nScoreRight)
               && (bSocoreLeft || SoccerModule.m_cMatch.m_nScoreLeft >= SoccerModule.m_cMatch.m_nScoreRight)) {
               super.m_cAIFootBaller.SetFreeTimeType("pech");
            } else {
               super.m_cAIFootBaller.SetFreeTimeType("sukces");
            }
         }
      } else if (fRnd > 65.0F) {
         super.m_cAIFootBaller.SetFreeTimeType("rozgladanie");
      } else if (fRnd > 50.0F) {
         super.m_cAIFootBaller.SetFreeTimeType(this.GetFreeTimeInStabilization("rozgrzewka_pajacyk"));
      } else if (fRnd > 35.0F) {
         super.m_cAIFootBaller.SetFreeTimeType(this.GetFreeTimeInStabilization("rozgrzewka_przysiady"));
      } else if (fRnd > 15.0F) {
         super.m_cAIFootBaller.SetFreeTimeType(this.GetFreeTimeInStabilization("rozgrzewka_sklony_boki"));
      } else {
         super.m_cAIFootBaller.SetFreeTimeType(this.GetFreeTimeInStabilization("rozgrzewka_sklony_przod"));
      }

      if (super.m_cAIFootBaller.IsReferee()) {
         if (GameObject.RandomFloat(100.0F) > 50.0F) {
            super.m_cAIFootBaller.SetFreeTimeType("rozgladanie");
         } else {
            super.m_cAIFootBaller.SetFreeTimeType("stoi_i_sapie");
         }
      }

      fRnd = GameObject.RandomFloat(super.m_cAIFootBaller.m_cStrategy.m_fFreeTime + 2.0F);
      super.m_cAIFootBaller.m_fFreeTimeLong = fRnd;
      if (super.m_cAIFootBaller.IsActivity("Czekaj_aktywnie")) {
         super.m_cAIFootBaller.ChangeContext();
      } else {
         super.m_cAIFootBaller.ChangeActivity("Czekaj_aktywnie");
      }
   }

   String GetFreeTimeInStabilization(String sType) {
      if (SoccerModule.m_cMatch.IsStabilizationNew()) {
         return sType;
      } else {
         float fRnd = GameObject.RandomFloat(100.0F);
         if (fRnd > 40.0F) {
            return "rozgladanie";
         } else {
            return fRnd > 20.0F ? "rozgrzewka_pajacyk" : "rozgrzewka_przysiady";
         }
      }
   }
}
