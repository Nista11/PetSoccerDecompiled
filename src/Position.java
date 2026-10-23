public class Position {
   Vector vPos = null;
   MeshObject cMeshObject = null;
   int nElementID = -1;
   byte nMode = -1;

   Position() {
      this.Set(new Vector(0.0F, 0.0F, 0.0F));
   }

   Position(float fX, float fY, float fZ) {
      this.Set(new Vector(fX, fY, fZ));
   }

   Position(MeshObject cMesh) {
      this.Set(cMesh);
   }

   Position(MeshObject cMesh, int nElem) {
      this.Set(cMesh, nElem);
   }

   public void Set(Vector vPos) {
      this.vPos = vPos;
      this.nMode = 0;
   }

   public void Set(float fX, float fY, float fZ) {
      this.vPos = new Vector(fX, fY, fZ);
      this.nMode = 0;
   }

   public void Set(MeshObject cMesh) {
      this.cMeshObject = cMesh;
      this.nMode = 1;
   }

   public void Set(MeshObject cMesh, int nElem) {
      this.cMeshObject = cMesh;
      this.nElementID = nElem;
      this.nMode = 2;
   }

   public Vector Get() {
      if (this.nMode == 0) {
         return new Vector(this.vPos);
      } else if (this.nMode == 1) {
         return this.cMeshObject.GetPosition();
      } else {
         return this.nMode == 2 ? this.cMeshObject.GetElementPos(this.nElementID) : new Vector(0.0F, 0.0F, 0.0F);
      }
   }
}
