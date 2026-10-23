class EKey {
   static final int _NONE = 0;
   static final int _ESCAPE = 1;
   static final int _1 = 2;
   static final int _2 = 3;
   static final int _3 = 4;
   static final int _4 = 5;
   static final int _5 = 6;
   static final int _6 = 7;
   static final int _7 = 8;
   static final int _8 = 9;
   static final int _9 = 10;
   static final int _0 = 11;
   static final int _MINUS = 12;
   static final int _EQUALS = 13;
   static final int _BACK = 14;
   static final int _TAB = 15;
   static final int _Q = 16;
   static final int _W = 17;
   static final int _E = 18;
   static final int _R = 19;
   static final int _T = 20;
   static final int _Y = 21;
   static final int _U = 22;
   static final int _I = 23;
   static final int _O = 24;
   static final int _P = 25;
   static final int _LBRACKET = 26;
   static final int _RBRACKET = 27;
   static final int _RETURN = 28;
   static final int _LCONTROL = 29;
   static final int _A = 30;
   static final int _S = 31;
   static final int _D = 32;
   static final int _F = 33;
   static final int _G = 34;
   static final int _H = 35;
   static final int _J = 36;
   static final int _K = 37;
   static final int _L = 38;
   static final int _SEMICOLON = 39;
   static final int _APOSTROPHE = 40;
   static final int _GRAVE = 41;
   static final int _LSHIFT = 42;
   static final int _BACKSLASH = 43;
   static final int _Z = 44;
   static final int _X = 45;
   static final int _C = 46;
   static final int _V = 47;
   static final int _B = 48;
   static final int _N = 49;
   static final int _M = 50;
   static final int _COMMA = 51;
   static final int _PERIOD = 52;
   static final int _SLASH = 53;
   static final int _RSHIFT = 54;
   static final int _MULTIPLY = 55;
   static final int _LMENU = 56;
   static final int _SPACE = 57;
   static final int _CAPITAL = 58;
   static final int _F1 = 59;
   static final int _F2 = 60;
   static final int _F3 = 61;
   static final int _F4 = 62;
   static final int _F5 = 63;
   static final int _F6 = 64;
   static final int _F7 = 65;
   static final int _F8 = 66;
   static final int _F9 = 67;
   static final int _F10 = 68;
   static final int _NUMLOCK = 69;
   static final int _SCROLL = 70;
   static final int _NUMPAD7 = 71;
   static final int _NUMPAD8 = 72;
   static final int _NUMPAD9 = 73;
   static final int _SUBTRACT = 74;
   static final int _NUMPAD4 = 75;
   static final int _NUMPAD5 = 76;
   static final int _NUMPAD6 = 77;
   static final int _ADD = 78;
   static final int _NUMPAD1 = 79;
   static final int _NUMPAD2 = 80;
   static final int _NUMPAD3 = 81;
   static final int _NUMPAD0 = 82;
   static final int _DECIMAL = 83;
   static final int _OEM_102 = 86;
   static final int _F11 = 87;
   static final int _F12 = 88;
   static final int _F13 = 100;
   static final int _F14 = 101;
   static final int _F15 = 102;
   static final int _KANA = 112;
   static final int _ABNT_C1 = 115;
   static final int _CONVERT = 121;
   static final int _NOCONVERT = 123;
   static final int _YEN = 125;
   static final int _ABNT_C2 = 126;
   static final int _NUMPADEQUALS = 141;
   static final int _PREVTRACK = 144;
   static final int _AT = 145;
   static final int _COLON = 146;
   static final int _UNDERLINE = 147;
   static final int _KANJI = 148;
   static final int _STOP = 149;
   static final int _AX = 150;
   static final int _UNLABELED = 151;
   static final int _NEXTTRACK = 153;
   static final int _NUMPADENTER = 156;
   static final int _RCONTROL = 157;
   static final int _MUTE = 160;
   static final int _CALCULATOR = 161;
   static final int _PLAYPAUSE = 162;
   static final int _MEDIASTOP = 164;
   static final int _VOLUMEDOWN = 174;
   static final int _VOLUMEUP = 176;
   static final int _WEBHOME = 178;
   static final int _NUMPADCOMMA = 179;
   static final int _DIVIDE = 181;
   static final int _SYSRQ = 183;
   static final int _RMENU = 184;
   static final int _PAUSE = 197;
   static final int _HOME = 199;
   static final int _UP = 200;
   static final int _PRIOR = 201;
   static final int _LEFT = 203;
   static final int _RIGHT = 205;
   static final int _END = 207;
   static final int _DOWN = 208;
   static final int _NEXT = 209;
   static final int _INSERT = 210;
   static final int _DELETE = 211;
   static final int _LWIN = 219;
   static final int _RWIN = 220;
   static final int _APPS = 221;
   static final int _POWER = 222;
   static final int _SLEEP = 223;
   static final int _WAKE = 227;
   static final int _WEBSEARCH = 229;
   static final int _WEBFAVORITES = 230;
   static final int _WEBREFRESH = 231;
   static final int _WEBSTOP = 232;
   static final int _WEBFORWARD = 233;
   static final int _WEBBACK = 234;
   static final int _MYCOMPUTER = 235;
   static final int _MAIL = 236;
   static final int _MEDIASELECT = 237;
   static final int _MOUSE_BUTTON1 = 238;
   static final int _MOUSE_BUTTON2 = 239;
   static final int _MOUSE_BUTTON3 = 240;

   String GetName(int nKey) {
      String sName = "";
      switch (nKey) {
         case 0:
            sName = "";
            break;
         case 1:
            sName = "ESC";
            break;
         case 2:
            sName = "1";
            break;
         case 3:
            sName = "2";
            break;
         case 4:
            sName = "3";
            break;
         case 5:
            sName = "4";
            break;
         case 6:
            sName = "5";
            break;
         case 7:
            sName = "6";
            break;
         case 8:
            sName = "7";
            break;
         case 9:
            sName = "8";
            break;
         case 10:
            sName = "9";
            break;
         case 11:
            sName = "0";
            break;
         case 12:
            sName = "-";
            break;
         case 13:
            sName = "=";
            break;
         case 14:
            sName = "BACKSPACE";
            break;
         case 15:
            sName = "TAB";
            break;
         case 16:
            sName = "Q";
            break;
         case 17:
            sName = "W";
            break;
         case 18:
            sName = "E";
            break;
         case 19:
            sName = "R";
            break;
         case 20:
            sName = "T";
            break;
         case 21:
            sName = "Y";
            break;
         case 22:
            sName = "U";
            break;
         case 23:
            sName = "I";
            break;
         case 24:
            sName = "O";
            break;
         case 25:
            sName = "P";
            break;
         case 26:
            sName = "<";
            break;
         case 27:
            sName = ">";
            break;
         case 28:
            sName = "ENTER";
            break;
         case 29:
            sName = "LCONTROL";
            break;
         case 30:
            sName = "A";
            break;
         case 31:
            sName = "S";
            break;
         case 32:
            sName = "D";
            break;
         case 33:
            sName = "F";
            break;
         case 34:
            sName = "G";
            break;
         case 35:
            sName = "H";
            break;
         case 36:
            sName = "J";
            break;
         case 37:
            sName = "K";
            break;
         case 38:
            sName = "L";
            break;
         case 39:
            sName = ":";
            break;
         case 40:
            sName = "'";
            break;
         case 41:
            sName = "";
            break;
         case 42:
            sName = "LSHIFT";
            break;
         case 43:
            sName = "\\";
            break;
         case 44:
            sName = "Z";
            break;
         case 45:
            sName = "X";
            break;
         case 46:
            sName = "C";
            break;
         case 47:
            sName = "V";
            break;
         case 48:
            sName = "B";
            break;
         case 49:
            sName = "N";
            break;
         case 50:
            sName = "M";
            break;
         case 51:
            sName = ",";
            break;
         case 52:
            sName = ".";
            break;
         case 53:
            sName = "/";
            break;
         case 54:
            sName = "RSHIFT";
            break;
         case 55:
            sName = "NUMPAD*";
            break;
         case 56:
            sName = "LMENU";
            break;
         case 57:
            sName = "SPACE";
            break;
         case 58:
            sName = "CAPITAL";
            break;
         case 59:
            sName = "F1";
            break;
         case 60:
            sName = "F2";
            break;
         case 61:
            sName = "F3";
            break;
         case 62:
            sName = "F4";
            break;
         case 63:
            sName = "F5";
            break;
         case 64:
            sName = "F6";
            break;
         case 65:
            sName = "F7";
            break;
         case 66:
            sName = "F8";
            break;
         case 67:
            sName = "F9";
            break;
         case 68:
            sName = "F10";
            break;
         case 69:
            sName = "NUMLOCK";
            break;
         case 70:
            sName = "SCROLL";
            break;
         case 71:
            sName = "NUMPAD7";
            break;
         case 72:
            sName = "NUMPAD8";
            break;
         case 73:
            sName = "NUMPAD9";
            break;
         case 74:
            sName = "NUMPAD-";
            break;
         case 75:
            sName = "NUMPAD4";
            break;
         case 76:
            sName = "NUMPAD5";
            break;
         case 77:
            sName = "NUMPAD6";
            break;
         case 78:
            sName = "NUMPAD+";
            break;
         case 79:
            sName = "NUMPAD1";
            break;
         case 80:
            sName = "NUMPAD2";
            break;
         case 81:
            sName = "NUMPAD3";
            break;
         case 82:
            sName = "NUMPAD0";
            break;
         case 83:
            sName = "NUMPAD.";
            break;
         case 86:
            sName = "OEM102";
            break;
         case 87:
            sName = "F11";
            break;
         case 88:
            sName = "F12";
            break;
         case 100:
            sName = "F13";
            break;
         case 101:
            sName = "F14";
            break;
         case 102:
            sName = "F15";
            break;
         case 112:
            sName = "";
            break;
         case 115:
            sName = "";
            break;
         case 121:
            sName = "";
            break;
         case 123:
            sName = "";
            break;
         case 125:
            sName = "";
            break;
         case 126:
            sName = "";
            break;
         case 141:
            sName = "";
            break;
         case 144:
            sName = "";
            break;
         case 145:
            sName = "";
            break;
         case 146:
            sName = "";
            break;
         case 147:
            sName = "";
            break;
         case 148:
            sName = "";
            break;
         case 149:
            sName = "";
            break;
         case 150:
            sName = "";
            break;
         case 151:
            sName = "";
            break;
         case 153:
            sName = "";
            break;
         case 156:
            sName = "";
            break;
         case 157:
            sName = "";
            break;
         case 160:
            sName = "";
            break;
         case 161:
            sName = "";
            break;
         case 162:
            sName = "";
            break;
         case 164:
            sName = "";
            break;
         case 174:
            sName = "";
            break;
         case 176:
            sName = "";
            break;
         case 178:
            sName = "";
            break;
         case 179:
            sName = "";
            break;
         case 181:
            sName = "NUMPAD/";
            break;
         case 183:
            sName = "";
            break;
         case 184:
            sName = "";
            break;
         case 197:
            sName = "";
            break;
         case 199:
            sName = "";
            break;
         case 200:
            sName = "";
            break;
         case 201:
            sName = "";
            break;
         case 203:
            sName = "LEFT";
            break;
         case 205:
            sName = "RIGHT";
            break;
         case 207:
            sName = "END";
            break;
         case 208:
            sName = "DOWN";
            break;
         case 209:
            sName = "PGDN";
            break;
         case 210:
            sName = "INSERT";
            break;
         case 211:
            sName = "DELETE";
            break;
         case 219:
            sName = "LEFTWIN";
            break;
         case 220:
            sName = "RIGHTWIN";
            break;
         case 221:
            sName = "";
            break;
         case 222:
            sName = "";
            break;
         case 223:
            sName = "";
            break;
         case 227:
            sName = "";
            break;
         case 229:
            sName = "";
            break;
         case 230:
            sName = "";
            break;
         case 231:
            sName = "";
            break;
         case 232:
            sName = "";
            break;
         case 233:
            sName = "";
            break;
         case 234:
            sName = "";
            break;
         case 235:
            sName = "";
            break;
         case 236:
            sName = "";
            break;
         case 237:
            sName = "";
            break;
         case 238:
            sName = "";
            break;
         case 239:
            sName = "";
            break;
         case 240:
            sName = "";
      }

      return sName;
   }
}
