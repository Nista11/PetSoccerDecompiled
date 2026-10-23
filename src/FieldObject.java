public class FieldObject extends AIPatroler {
   public Vector GetPositionLog() {
      Vector vFieldPos = super.GetPosition();
      return GameField.WorldToField(vFieldPos);
   }

   GameField GetGameField() {
      SoccerModule cModule = (SoccerModule)this.GetModule();
      if (cModule == null) {
         GameObject.CrashLog("[FieldObject.GetModule]Brak modulu\n");
         return null;
      }

      if (SoccerModule.cField == null) {
         GameObject.CrashLog("[FieldObject.GetModule]brak cField w module\n");
      }

      return SoccerModule.cField;
   }

   public void SetPositionLog(Vector vFieldPos) {
      Vector vWorldPos = GameField.FieldToWorld(vFieldPos);
      vWorldPos.fY += 50.0F;
      super.SetPosition(vWorldPos);
   }

   void SetDirTo(FieldObject obj) {
      Vector p = obj.GetPosition();
      p.Sub(this.GetPosition());
      p.fY = 0.0F;
      if (p.Len() > 0.0F) {
         p.Normalize();
         this.SetDir(p);
      }
   }

   void OnCreate() {
      super.OnCreate();
      SoccerGame.IncFO();
   }

   public Vector GetPositionLogVolatile() {
      Vector vFieldPos = super.GetPositionVectorVolatile();
      return GameField.WorldToFieldSet(vFieldPos);
   }

   public void SetPosition(Vector vPos) {
      if (this instanceof Ball && !((Ball)this).HasOwner() && vPos.Len() < 500.0F) {
         GameObject.CrashLog(" WARNING: FieldObject, SetPosition is very small ");
         GameObject.printStackTrace(" TRACE: ");
      }

      super.SetPosition(vPos);
   }
}
