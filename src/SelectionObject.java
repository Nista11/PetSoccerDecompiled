public class SelectionObject extends MeshObject {
   static final int _COLOR_RED = 0;
   static final int _COLOR_WHITE = 1;
   static final int _COLOR_BLACK = 2;
   static final int _COLOR_BLUE = 3;
   static final int _COLOR_YELLOW = 4;
   static final int _COLOR_GREEN = 5;
   FootBaller cAI = null;
   final String sAnim = "anim";
   final String sAnimUp = "animUp";
   MeshObject m_cUpCursor = null;
   float m_fUpDelta = 20.0F;

   void AttachTo(FootBaller cObj) {
      this.cAI = cObj;
      this.AttachAsChildTo(this.cAI);
      this.SetPosition(new Vector(0.0F, 1.0F, 0.0F));
      this.m_cUpCursor.AttachAsChildTo(this.cAI);
      this.m_cUpCursor.SetPosition(new Vector(0.0F, this.cAI.fHeight + this.m_fUpDelta, 0.0F));
      int nTeam = 0;
      if (CoreLogic.m_bChampionships) {
         if (Match.m_cMatchData.IsPlayerHost()) {
            nTeam = this.cAI.m_nTeam;
         } else {
            nTeam = this.cAI.m_nTeam == 0 ? 1 : 0;
         }
      } else {
         nTeam = this.cAI.m_nTeam;
      }

      if (nTeam == 0) {
         this.SetColor(5);
      } else {
         this.SetColor(0);
      }

      this.Hide();
   }

   void SetColor(int nColor) {
      String sTex = "";
      String sTexUp = "";
      switch (nColor) {
         case 0:
            sTex = "data/textures/KursorZiemny2.png";
            sTexUp = "T_strzalkaD2.png";
            break;
         case 1:
            sTex = "data/interface/ER_T_White.png";
            break;
         case 2:
            sTex = "data/textures/black.png";
            break;
         case 3:
            sTex = "data/interface/ER_T_Blue.png";
            break;
         case 4:
            sTex = "data/interface/ER_T_Yellow.png";
            break;
         case 5:
            sTex = "data/textures/KursorZiemny.png";
            sTexUp = "T_strzalkaD1.png";
      }

      this.SetSkinElement(sTex, 0);
      this.m_cUpCursor.SetSkinElement(sTexUp, 0);
   }

   void Hide() {
      this.StopAnim("");
      this.m_cUpCursor.StopAnim("");
      this.EnableRendering(false);
      this.m_cUpCursor.EnableRendering(false);
   }

   void Show() {
      this.EnableRendering(true);
      this.PlayAnim("anim", -1);
      this.m_cUpCursor.EnableRendering(true);
      this.m_cUpCursor.PlayAnim("animUp", -1);
   }

   void OnCreate() {
      super.MeshName = "data/meshes/animals/KursorZiemny.3DA";
      super.OnCreate();
      this.LoadMesh();
      this.ClearFlag(1);
      this.ClearFlag(4);
      this.ClearFlag(2);
      this.SetPhysicsType(0);
      this.SetPhysicsActive(false);
      this.ClearFlag(4096);
      this.m_cUpCursor = (MeshObject)this.CreateObject("MeshObject");
      this.m_cUpCursor.LoadMesh("data/meshes/animals/KursorGorny.3DA");
      this.GetModule().AddControlObject(this.m_cUpCursor);
      this.m_cUpCursor.ClearFlag(1);
      this.m_cUpCursor.ClearFlag(4);
      this.m_cUpCursor.ClearFlag(2);
      this.m_cUpCursor.SetPhysicsType(0);
      this.m_cUpCursor.SetPhysicsActive(false);
      this.m_cUpCursor.ClearFlag(4096);
      this.InitAnimSeq("anim", 0, 19);
      this.SetAnimFreq("anim", 20.0F);
      this.m_cUpCursor.InitAnimSeq("animUp", 0, 19);
      this.m_cUpCursor.SetAnimFreq("animUp", 20.0F);
   }

   public void OnDestroy() {
      this.cAI = null;
      this.m_cUpCursor = null;
   }
}
