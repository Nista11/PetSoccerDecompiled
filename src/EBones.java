public class EBones {
   static final byte _NON_BONE = -1;
   static final byte _PELVIS = 0;
   static final byte _SPINE = 1;
   static final byte _SPINE1 = 2;
   static final byte _SPINE2 = 3;
   static final byte _NECK = 4;
   static final byte _HEAD = 5;
   static final byte _L_CLAVICLE = 6;
   static final byte _L_UPPERARM = 7;
   static final byte _L_FOREARM = 8;
   static final byte _L_HAND = 9;
   static final byte _R_CLAVICLE = 10;
   static final byte _R_UPPERARM = 11;
   static final byte _R_FOREARM = 12;
   static final byte _R_HAND = 13;
   static final byte _L_THIGH = 14;
   static final byte _R_THIGH = 15;
   static final byte _L_FINGER2 = 16;
   static final byte _R_FINGER2 = 17;
   static final byte _L_CALF = 18;
   static final byte _R_CALF = 19;
   static final byte _L_FOOT = 20;
   static final byte _R_FOOT = 21;

   static String GetNameFromID(byte iID) {
      String sResult = "Unknown";
      switch (iID) {
         case 0:
            sResult = "Pelvis";
            break;
         case 1:
            sResult = "Spine";
            break;
         case 2:
            sResult = "Spine1";
            break;
         case 3:
            sResult = "Spine2";
            break;
         case 4:
            sResult = "Neck";
            break;
         case 5:
            sResult = "Head";
            break;
         case 6:
            sResult = "L Clavicle";
            break;
         case 7:
            sResult = "L UpperArm";
            break;
         case 8:
            sResult = "L Forearm";
            break;
         case 9:
            sResult = "L Hand";
            break;
         case 10:
            sResult = "R Clavicle";
            break;
         case 11:
            sResult = "R UpperArm";
            break;
         case 12:
            sResult = "R Forearm";
            break;
         case 13:
            sResult = "R Hand";
            break;
         case 14:
            sResult = "L Thigh";
            break;
         case 15:
            sResult = "R Thigh";
            break;
         case 16:
            sResult = "L Finger2";
            break;
         case 17:
            sResult = "R Finger2";
            break;
         case 18:
            sResult = "L Calf";
            break;
         case 19:
            sResult = "R Calf";
            break;
         case 20:
            sResult = "L Foot";
            break;
         case 21:
            sResult = "R Foot";
      }

      return sResult;
   }
}
