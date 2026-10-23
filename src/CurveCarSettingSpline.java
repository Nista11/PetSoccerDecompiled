import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

class CurveCarSettingSpline extends CurveSpline {
   String m_varName = "m_fSpeed";

   byte GetType() {
      return 2;
   }

   void Write(DataOutputStream s) {
      try {
         super.Write(s);
         s.writeUTF(this.m_varName);
      } catch (IOException e) {
         GameObject.CrashLog("Error writing curve data: curve spline\n");
      }
   }

   void Read(DataInputStream s) {
      try {
         super.Read(s);
         this.m_varName = s.readUTF();
      } catch (IOException e) {
         GameObject.CrashLog("Error writing curve data: curve spline\n");
      }
   }
}
