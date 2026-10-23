public class FieldGate extends FieldObject {
   void OnCreate() {
      super.OnCreate();
      this.SetFlag(1);
      this.SetFlag(4);
      this.ClearFlag(256);
      this.SetFlag(32);
      this.SetCollAction(0);
      this.SetCollType(2);
      this.SetCollHandler(1024);
      this.SetPhysicsType(0);
      this.ClearFlag(4096);
   }
}
