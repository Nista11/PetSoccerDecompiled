public class Collision {
   public Vector vNormal;
   public float fDistance;
   public ControlObject Obstacle;
   public int ObstacleElement;
   public int nMaterial;

   public String toString() {
      return "Coll(" + this.Obstacle + ":" + this.fDistance + ")";
   }
}
