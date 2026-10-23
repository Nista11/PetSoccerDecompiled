public class FieldObstacle extends FieldObject {
   float m_fRadius = -1.0F;
   float m_fHeight = -1.0F;

   public void OnCreate() {
      super.OnCreate();
      if (super.MeshName.toLowerCase().endsWith("pienmaly.3da")) {
         this.m_fRadius = 90.0F;
         this.m_fHeight = 90.0F;
         this.SetEllipsoid(this.m_fRadius, this.m_fHeight, this.m_fHeight / 2.0F);
      }

      if (super.MeshName.toLowerCase().endsWith("krzakmaly.3da")) {
         this.m_fRadius = 70.0F;
         this.m_fHeight = 180.0F;
         this.SetEllipsoid(this.m_fRadius, this.m_fHeight, this.m_fHeight / 2.0F);
      }
   }
}
