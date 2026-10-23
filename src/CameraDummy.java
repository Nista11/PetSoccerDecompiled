class CameraDummy extends MeshObject {
   boolean m_bDynamic = false;
   Vector m_vDynamicPos = new Vector(100.0F, 100.0F, 100.0F);

   void SetDynamicPos(Vector vDist) {
      this.m_vDynamicPos.Set(vDist);
      this.m_bDynamic = true;
   }

   void SetDynamicPos(float fX, float fY, float fZ) {
      this.m_vDynamicPos.Set(fX, fY, fZ);
      this.m_bDynamic = true;
   }

   public void OnCreate() {
      super.OnCreate();
      this.ClearFlag(32);
      this.ClearFlag(8);
      this.ClearFlag(1);
      this.ClearFlag(256);
      this.ClearFlag(4096);
      this.EnableRendering(false);
   }
}
