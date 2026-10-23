import java.io.IOException;

public class MatchData {
   int m_nTeamHost = -1;
   int m_nTeamGuest = -1;
   int m_nGoalsHost = 0;
   int m_nGoalsGuest = 0;
   int _MAX_RANDOM_SCORE = 10;

   int GetWinner() {
      if (this.m_nGoalsHost > this.m_nGoalsGuest) {
         return this.m_nTeamHost;
      } else {
         return this.m_nGoalsGuest > this.m_nGoalsHost ? this.m_nTeamGuest : -1;
      }
   }

   void RandomizeSides() {
      int nSide1 = this.m_nTeamGuest;
      int nSide2 = this.m_nTeamHost;
      if (SoccerGame.GetRandom() < 0.5F) {
         this.m_nTeamGuest = nSide2;
         this.m_nTeamHost = nSide1;
      }
   }

   void SwitchResults() {
      int nTemp = this.m_nGoalsGuest;
      this.m_nGoalsGuest = this.m_nGoalsHost;
      this.m_nGoalsHost = nTemp;
   }

   public String toStringMin() {
      return ETeams.GetTeamData(this.m_nTeamHost).m_sNameMin
         + " "
         + this.m_nGoalsHost
         + " : "
         + this.m_nGoalsGuest
         + " "
         + ETeams.GetTeamData(this.m_nTeamGuest).m_sNameMin;
   }

   public String toStringAbbr() {
      String sTeam1 = ETeams.GetTeamData(this.m_nTeamHost).m_sNameAbr;
      String sTeam2 = ETeams.GetTeamData(this.m_nTeamGuest).m_sNameAbr;
      if (sTeam1.length() >= sTeam2.length()) {
         sTeam1 = ETeams.GetTeamData(this.m_nTeamHost).m_sNameMin;
      } else {
         sTeam2 = ETeams.GetTeamData(this.m_nTeamGuest).m_sNameMin;
      }

      return sTeam1 + " " + this.m_nGoalsHost + " : " + this.m_nGoalsGuest + " " + sTeam2;
   }

   public String toString() {
      return ETeams.GetTeamData(this.m_nTeamHost).m_sNameAbr
         + " "
         + this.m_nGoalsHost
         + " : "
         + this.m_nGoalsGuest
         + " "
         + ETeams.GetTeamData(this.m_nTeamGuest).m_sNameAbr;
   }

   MatchData(int nTeamHost, int nTeamGuest) {
      this.m_nTeamGuest = nTeamGuest;
      this.m_nTeamHost = nTeamHost;
   }

   MatchData() {
   }

   void RandomizeResultNoDraw() {
      for (this.m_nGoalsHost = this.m_nGoalsGuest = 0;
         this.m_nGoalsHost == this.m_nGoalsGuest;
         this.m_nGoalsGuest = SoccerGame.GetRandom(0, this._MAX_RANDOM_SCORE)
      ) {
         this.m_nGoalsHost = SoccerGame.GetRandom(0, this._MAX_RANDOM_SCORE);
      }
   }

   boolean Load(Stream s) {
      try {
         if (!s.ReadMarker(8000)) {
            return false;
         }

         this.m_nTeamHost = s.in.readInt();
         this.m_nTeamGuest = s.in.readInt();
         this.m_nGoalsHost = s.in.readInt();
         this.m_nGoalsGuest = s.in.readInt();
         return s.ReadMarker(8100);
      } catch (IOException e) {
         GameObject.LogLine("MatchData::Load() - IOException");
         return false;
      }
   }

   boolean Equals(MatchData cMatch) {
      return cMatch.m_nGoalsGuest == this.m_nGoalsGuest
         && cMatch.m_nGoalsHost == this.m_nGoalsHost
         && cMatch.m_nTeamGuest == this.m_nTeamGuest
         && cMatch.m_nTeamHost == this.m_nTeamHost;
   }

   public String toStringBeforeMatch() {
      return ETeams.GetTeamData(this.m_nTeamHost).m_sNameAbr + Text.Get("&NowPlayingAnd&") + ETeams.GetTeamData(this.m_nTeamGuest).m_sNameAbr;
   }

   boolean IsPlaying(int nTeam) {
      return nTeam == this.m_nTeamGuest || nTeam == this.m_nTeamHost;
   }

   int GetLooser() {
      if (this.m_nGoalsHost > this.m_nGoalsGuest) {
         return this.m_nTeamGuest;
      } else {
         return this.m_nGoalsGuest > this.m_nGoalsHost ? this.m_nTeamHost : -1;
      }
   }

   void SwitchSides() {
      int nTemp = this.m_nTeamGuest;
      this.m_nTeamGuest = this.m_nTeamHost;
      this.m_nTeamHost = nTemp;
   }

   boolean IsBigDifference() {
      int nDifference = Math.abs(this.m_nGoalsGuest - this.m_nGoalsHost);
      return nDifference >= 2;
   }

   boolean IsPlayerHost() {
      return this.m_nTeamHost == CoreLogic.GetPlayer().m_cChampionships.m_nPlayerTeam;
   }

   boolean IsWinner(int nTeam) {
      if (nTeam == this.m_nTeamGuest) {
         return this.m_nGoalsGuest > this.m_nGoalsHost;
      } else {
         return nTeam == this.m_nTeamHost ? this.m_nGoalsHost > this.m_nGoalsGuest : false;
      }
   }

   public String toStringBeforeMatchAbr() {
      String sTeam1 = ETeams.GetTeamData(this.m_nTeamHost).m_sNameAbr;
      String sTeam2 = ETeams.GetTeamData(this.m_nTeamGuest).m_sNameAbr;
      if (sTeam1.length() >= sTeam2.length()) {
         sTeam1 = ETeams.GetTeamData(this.m_nTeamHost).m_sNameMin;
      } else {
         sTeam2 = ETeams.GetTeamData(this.m_nTeamGuest).m_sNameMin;
      }

      return sTeam1 + Text.Get("&NowPlayingAnd&") + sTeam2;
   }

   void ResetResults() {
      this.m_nGoalsHost = this.m_nGoalsGuest = 0;
   }

   boolean IsDraw() {
      return this.m_nGoalsGuest == this.m_nGoalsHost;
   }

   void RandomizeResult(int nMax) {
      this.m_nGoalsHost = SoccerGame.GetRandom(0, nMax);
      this.m_nGoalsGuest = SoccerGame.GetRandom(0, nMax);
   }

   void Save(Stream s) {
      try {
         s.WriteMarker(8000);
         s.out.writeInt(this.m_nTeamHost);
         s.out.writeInt(this.m_nTeamGuest);
         s.out.writeInt(this.m_nGoalsHost);
         s.out.writeInt(this.m_nGoalsGuest);
         s.WriteMarker(8100);
         s.out.flush();
      } catch (IOException e) {
         GameObject.LogLine("MatchData::Save() - IOException");
      }
   }
}
