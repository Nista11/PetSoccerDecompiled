import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class CurveManager {
   protected static java.util.Vector s_curves = new java.util.Vector();
   protected static String s_curvefilename = "Data\\curve.dat";
   protected static CurveManager instance;

   Curve GetCurve(int i) {
      return i >= 0 && i <= s_curves.size() - 1 ? (Curve)s_curves.get(i) : null;
   }

   void AddCurve(Curve curve) {
      for (int i = 0; i < s_curves.size(); i++) {
         if (curve == s_curves.elementAt(i)) {
            return;
         }
      }

      s_curves.add(curve);
   }

   int GetCurvesCount() {
      return s_curves.size();
   }

   protected CurveManager() {
      DataInputStream s = null;

      try {
         s = new DataInputStream(new FileInputStream(s_curvefilename));
      } catch (FileNotFoundException e) {
         GameObject.CrashLog("Curve definition file " + s_curvefilename + " not found\n");
         return;
      }

      try {
         GameObject.LogLine("loading");
         Curve c = null;

         while (s.available() > 0) {
            GameObject.LogLine("new");
            byte b;
            switch (b = s.readByte()) {
               case 1:
                  c = new CurveSpline();
                  break;
               case 2:
                  c = new CurveCarSettingSpline();
                  break;
               default:
                  GameObject.LogLine("unknown type " + b);
            }

            GameObject.LogLine("curve " + c);
            c.name = s.readUTF();
            c.samples = s.readUnsignedShort();
            c.minx = s.readFloat();
            c.maxx = s.readFloat();
            if (c.minx > c.maxx) {
               GameObject.CrashLog("Error reading curve data: minx >= maxx");
               return;
            }

            c.Read(s);
            s_curves.add(c);
            c.Build(c.samples);
         }

         s.close();
      } catch (IOException e) {
         GameObject.CrashLog("Error reading file: " + s_curvefilename + "\n");
      }
   }

   void DeleteCurve(int idx) {
      if (idx >= 0 && idx <= s_curves.size()) {
         s_curves.removeElementAt(idx);
      }
   }

   public static CurveManager GetInstance() {
      if (instance == null) {
         instance = new CurveManager();
      }

      return instance;
   }

   int GetCurveId(String name) {
      for (int i = 0; i < s_curves.size(); i++) {
         if (((Curve)s_curves.get(i)).name.compareTo(name) == 0) {
            return i;
         }
      }

      return -1;
   }

   void Rebuild() {
      for (int i = 0; i < s_curves.size(); i++) {
         Curve c = (Curve)s_curves.elementAt(i);
         c.Build(c.samples);
      }
   }

   protected java.util.Vector GetCurves() {
      return s_curves;
   }

   void Save() {
      DataOutputStream s = null;

      try {
         s = new DataOutputStream(new FileOutputStream(s_curvefilename));
      } catch (FileNotFoundException e) {
         GameObject.CrashLog("Curve definition file " + s_curvefilename + " not created\n");
         return;
      }

      try {
         for (int i = 0; i < s_curves.size(); i++) {
            Curve c = (Curve)s_curves.get(i);
            s.writeByte(c.GetType());
            s.writeUTF(c.name);
            s.writeShort(c.samples);
            s.writeFloat(c.minx);
            s.writeFloat(c.maxx);
            c.Write(s);
         }

         s.close();
      } catch (IOException e) {
         GameObject.CrashLog("Error writing file: " + s_curvefilename + "\n");
      }
   }

   Curve GetCurve(String name) {
      return this.GetCurve(this.GetCurveId(name));
   }
}
