import java.io.IOException;

public class KbSettings {
   static final int _JOY_BTN_OFFSET = 1000;
   static final int _UP = 0;
   static final int _DOWN = 1;
   static final int _LEFT = 2;
   static final int _RIGHT = 3;
   static final int _PASS = 4;
   static final int _SHOT = 5;
   static final int _HEAD = 6;
   static final int _SUPER = 7;
   static final int _KEYS = 8;
   int[] m_Keys = new int[8];
   static final int _KEYBOARD = 0;
   static final int _JOYSTICK = 1;
   static final int _JOYPAD = 2;
   int m_Device = 0;
   int m_JoyNumber = 0;

   int GetShot() {
      return this.m_Keys[5];
   }

   int GetSuper() {
      return this.m_Keys[7];
   }

   int GetFire1Joy() {
      return 0;
   }

   static boolean CheckCollision(int key, KbSettings set) {
      for (int i = 0; i < set.m_Keys.length; i++) {
         if (key == set.m_Keys[i]) {
            return true;
         }
      }

      return false;
   }

   int GetDown() {
      return this.m_Keys[1];
   }

   KbSettings(int set) {
      if (set == 0) {
         this.m_Keys[0] = 200;
         this.m_Keys[1] = 208;
         this.m_Keys[2] = 203;
         this.m_Keys[3] = 205;
         this.m_Keys[4] = 31;
         this.m_Keys[5] = 32;
         this.m_Keys[6] = 30;
         this.m_Keys[7] = 33;
         this.m_Device = 0;
         this.m_JoyNumber = 0;
      } else {
         this.m_Keys[0] = -1;
         this.m_Keys[1] = -1;
         this.m_Keys[2] = -1;
         this.m_Keys[3] = -1;
         this.m_Keys[4] = -1;
         this.m_Keys[5] = -1;
         this.m_Keys[6] = -1;
         this.m_Keys[7] = -1;
         this.m_Device = 0;
         this.m_JoyNumber = 1;
      }
   }

   int GetHead() {
      return this.m_Keys[6];
   }

   boolean Load(Stream s) {
      if (!s.ReadMarker(1001)) {
         return false;
      }

      try {
         this.m_Device = s.in.readInt();
         this.m_Keys = new int[8];

         for (int i = 0; i < 8; i++) {
            this.m_Keys[i] = s.in.readInt();
         }

         this.m_JoyNumber = s.in.readInt();
      } catch (IOException e) {
         GameObject.CrashLog("KbSettings::Load() - IOException");
         return false;
      }

      return s.ReadMarker(1002);
   }

   static String GetKeyString(int key) {
      if (key >= 1000) {
         int nKey = key % 1000;
         int nJoy = key / 1000 + 1;
         return new String(Text.Get("&MenuOptionsControlsJoyFire&") + nKey);
      }

      switch (key) {
         case 2:
            return "1";
         case 3:
            return "2";
         case 4:
            return "3";
         case 5:
            return "4";
         case 6:
            return "5";
         case 7:
            return "6";
         case 8:
            return "7";
         case 9:
            return "8";
         case 10:
            return "9";
         case 11:
            return "0";
         case 12:
            return "-";
         case 13:
            return "=";
         case 15:
            return "Tab";
         case 16:
            return "Q";
         case 17:
            return "W";
         case 18:
            return "E";
         case 19:
            return "R";
         case 20:
            return "T";
         case 21:
            return "Y";
         case 22:
            return "U";
         case 23:
            return "I";
         case 24:
            return "O";
         case 25:
            return "P";
         case 26:
            return "[";
         case 27:
            return "]";
         case 28:
            return "Enter";
         case 29:
            return "LControl";
         case 30:
            return "A";
         case 31:
            return "S";
         case 32:
            return "D";
         case 33:
            return "F";
         case 34:
            return "G";
         case 35:
            return "H";
         case 36:
            return "J";
         case 37:
            return "K";
         case 38:
            return "L";
         case 39:
            return ";";
         case 40:
            return "'";
         case 42:
            return "LShift";
         case 43:
            return "/";
         case 44:
            return "Z";
         case 45:
            return "X";
         case 46:
            return "C";
         case 47:
            return "V";
         case 48:
            return "B";
         case 49:
            return "N";
         case 50:
            return "M";
         case 51:
            return ",";
         case 52:
            return ".";
         case 54:
            return Text.Get("&KeyRShift&");
         case 55:
            return "*";
         case 57:
            return Text.Get("&KeySpace&");
         case 59:
            return "F1";
         case 60:
            return "F2";
         case 61:
            return "F3";
         case 62:
            return "F4";
         case 63:
            return "F5";
         case 64:
            return "F6";
         case 65:
            return "F7";
         case 66:
            return "F8";
         case 67:
            return "F9";
         case 68:
            return "F10";
         case 71:
            return "Numpad7";
         case 72:
            return "Numpad8";
         case 73:
            return "Numpad9";
         case 75:
            return "Numpad4";
         case 76:
            return "Numpad5";
         case 77:
            return "Numpad6";
         case 78:
            return "+";
         case 79:
            return "Numpad1";
         case 80:
            return "Numpad2";
         case 81:
            return "Numpad3";
         case 82:
            return "Numpad0";
         case 83:
            return ".";
         case 141:
            return "Num =";
         case 146:
            return ":";
         case 156:
            return "Num Enter";
         case 157:
            return Text.Get("&KeyRControl&");
         case 181:
            return "/";
         case 199:
            return "Home";
         case 200:
            return Text.Get("&KeyUp&");
         case 201:
            return "PgUp";
         case 203:
            return Text.Get("&KeyLeft&");
         case 205:
            return Text.Get("&KeyRight&");
         case 207:
            return "End";
         case 208:
            return Text.Get("&KeyDown&");
         case 209:
            return "PgDown";
         case 210:
            return "Insert";
         case 211:
            return "Delete";
         default:
            return "";
      }
   }

   void SetJoyButton(int val, int pos, KbSettings set, int joyno) {
      int p1 = this.FindButton(val);
      if (joyno > 1) {
         joyno = 1;
      }

      if (joyno < 0) {
         int var6 = 0; //false;
      }

      if (p1 > -1) {
         if (p1 != pos) {
            ;
         }
      }
   }

   static String GetJoyButtonString(int i, int joyno, boolean bPad) {
      String joy = null;
      switch (i) {
         case 0:
            joy = new String("&KeyB0&");
            break;
         case 1:
            joy = new String("&KeyB1&");
            break;
         case 2:
            joy = new String("&KeyB2&");
            break;
         case 3:
            joy = new String("&KeyB3&");
            break;
         case 4:
            joy = new String("&KeyB4&");
            break;
         case 5:
            joy = new String("&KeyB5&");
            break;
         case 6:
            joy = new String("&KeyB6&");
            break;
         case 7:
            joy = new String("&KeyB7&");
            break;
         case 8:
            joy = new String("&KeyB8&");
            break;
         case 9:
            joy = new String("&KeyB9&");
      }

      if (joy != null) {
         if (bPad) {
            if (joyno == 1) {
               joy = joy.concat("&OnPad1&");
            } else {
               joy = joy.concat("&OnPad0&");
            }
         } else if (joyno == 1) {
            joy = joy.concat("&OnJoy1&");
         } else {
            joy = joy.concat("&OnJoy0&");
         }
      }

      return joy;
   }

   int GetPass() {
      return this.m_Keys[4];
   }

   int GetFire2Joy() {
      return 0;
   }

   int FindButton(int val) {
      return -1;
   }

   int FindKey(int key) {
      for (int i = 0; i < this.m_Keys.length; i++) {
         if (key == this.m_Keys[i]) {
            return i;
         }
      }

      return -1;
   }

   int GetRight() {
      return this.m_Keys[3];
   }

   static String GetDeviceName(int nDevice) {
      switch (nDevice) {
         case 0:
            return Text.Get("&MenuControlsKeyboard&");
         case 1:
            return Text.Get("&MenuControlsJoystick&");
         case 2:
            return Text.Get("&MenuControlsGamepad&");
         default:
            return "UNKNOWN";
      }
   }

   int GetUp() {
      return this.m_Keys[0];
   }

   boolean Save(Stream s) {
      s.WriteMarker(1001);

      try {
         s.out.writeInt(this.m_Device);

         for (int i = 0; i < 8; i++) {
            s.out.writeInt(this.m_Keys[i]);
         }

         s.out.writeInt(this.m_JoyNumber);
      } catch (IOException e) {
         GameObject.CrashLog("KbSettings::Save() - IOException");
         return false;
      }

      s.WriteMarker(1002);
      return true;
   }

   int GetLeft() {
      return this.m_Keys[2];
   }
}
