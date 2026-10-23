import java.io.IOException;

public class AIPatroler extends MeshObject {
   static final byte SPEED_STILL = 0;
   static final byte SPEED_CRAWL = 1;
   static final byte SPEED_DUCK = 2;
   static final byte SPEED_WALK = 3;
   static final byte SPEED_RUN = 4;
   public int nPathType = 0;
   public PatrolNode[] aPatrolPath = null;
   int nCurrentNode = -1;
   int nNextSkip = 1;
   boolean bEndOfPathReached = false;
   static final int _PATROLPATH_ONCE = 0;
   static final int _PATROLPATH_LOOPED = 1;
   static final int _PATROLPATH_BACK = 2;
   static final int CHK_JAVA_AI_PATROL_POINTS = 10010;
   static final int CHK_JAVA_AI_PATROL_POINTS_EXT = 10011;
   static final int CHK_JAVA_AI_PATROL_POINTS_EXT2 = 10012;

   void Initialize() {
      this.nCurrentNode = -1;
      this.nNextSkip = 1;
      this.bEndOfPathReached = false;
   }

   public void PlaySound(String s) {
      super.PlaySound(s);
   }

   public void OnLoadChunk(int nChkID, int nDataSize, MapInputStream cMapStream) {
      if (nChkID == 10010) {
         try {
            int nPoints = cMapStream.readInt();
            if (nPoints > 0) {
               this.aPatrolPath = new PatrolNode[nPoints];

               for (int i = 0; i < nPoints; i++) {
                  this.aPatrolPath[i] = new PatrolNode(cMapStream);
               }
            }
         } catch (IOException e) {
            GameObject.LogD("File error while reading AI map data (CHK_JAVA_AI_PATROL_POINTS)\n");
         }
      } else if (nChkID == 10011) {
         try {
            int nPoints = cMapStream.readInt();
            if (this.aPatrolPath != null) {
               if (nPoints != this.aPatrolPath.length) {
                  GameObject.LogD("Incorrect number of points in chunk: CHK_JAVA_AI_PATROL_POINTS_EXT!!!\n");
               }

               for (int i = 0; i < nPoints; i++) {
                  this.aPatrolPath[i].fRadius = cMapStream.readFloat();
                  this.aPatrolPath[i].fStopTimeInterval = cMapStream.readFloat();
                  this.aPatrolPath[i].iSpeed = (byte)(1 + cMapStream.readInt());
                  String sFnName = cMapStream.readString();
                  if (sFnName.compareTo("") == 0) {
                     this.aPatrolPath[i].sFunctionName = null;
                  } else {
                     this.aPatrolPath[i].sFunctionName = sFnName;

                     try {
                        this.getClass().getMethod(sFnName, null);
                     } catch (NoSuchMethodException e) {
                        GameObject.LogD("ERROR: public method \"" + sFnName + "\" doesn't exist!\n");
                     } catch (SecurityException e) {
                        GameObject.LogD("###Security exception###\n");
                     }
                  }
               }
            }

            int nPathFlags = cMapStream.readInt();
            this.nPathType = nPathFlags;
         } catch (IOException e) {
            GameObject.LogD("File error while reading AI map data (CHK_JAVA_AI_PATROL_POINTS_EXT)\n");
         }
      } else if (nChkID == 10012) {
         try {
            int nPoints = cMapStream.readInt();
            if (this.aPatrolPath != null) {
               if (nPoints != this.aPatrolPath.length) {
                  GameObject.LogD("Incorrect number of points in chunk: CHK_JAVA_AI_PATROL_POINTS_EXT2!!!\n");
               }

               for (int i = 0; i < nPoints; i++) {
                  this.aPatrolPath[i].nFlags = cMapStream.readInt();
               }
            }
         } catch (IOException e) {
            GameObject.LogD("File error while reading AI map data (CHK_JAVA_AI_PATROL_POINTS_EXT2)\n");
         }
      }

      String s = null;
   }
}
