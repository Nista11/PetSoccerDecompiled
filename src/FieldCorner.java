public class FieldCorner extends FieldObject {
   void OnCreate() {
      super.OnCreate();
      this.SetFlag(1);
      this.ClearFlag(4);
      this.ClearFlag(256);
      this.SetFlag(32);
      this.SetCollAction(0);
      this.SetCollType(2);
      this.SetPhysicsType(0);
      this.ClearFlag(4096);
   }
}
