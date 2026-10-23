import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Stream {
   static final int _SAVE_STREAM = 0;
   static final int _LOAD_STREAM = 1;
   int iType = -1;
   String filename = null;
   DataOutputStream out = null;
   DataInputStream in = null;

   boolean ReadMarker(int marker) {
      try {
         int i = this.in.readInt() - 100000;
         GameObject.LogLine("Markery: " + i + " " + marker);
         if (i == marker) {
            return true;
         }

         GameObject.LogLine("SimStream::ReadMarker() - Blad, jest " + i + ", a powinno byc: " + marker);
         return false;
      } catch (IOException e) {
         GameObject.LogLine("SimStream::ReadMarker() - blad!!!");
         return false;
      }
   }

   boolean OpenStream(int iType) {
      boolean bRet = false;
      switch (iType) {
         case 0:
            this.iType = iType;
            bRet = this.PrepareSave(this.filename);
            break;
         case 1:
            this.iType = iType;
            bRet = this.PrepareLoad(this.filename);
            break;
         default:
            GameObject.LogLine("Blad w tworzeniu strumienia!!!");
      }

      return bRet;
   }

   Stream(String filename) {
      this.filename = filename;
   }

   boolean PrepareLoad(String filename) {
      boolean ret = true;

      try {
         this.in = new DataInputStream(new BufferedInputStream(new FileInputStream(filename)));
      } catch (IOException e) {
         ret = false;
      }

      return ret;
   }

   void WriteMarker(int marker) {
      try {
         this.out.writeInt(marker + 100000);
      } catch (IOException e) {
         GameObject.LogLine("SimStream::WriteMarker() - blad!!!");
      }
   }

   boolean Close() {
      boolean ret = true;
      if (this.out != null) {
         try {
            this.out.close();
            this.out = null;
         } catch (IOException e) {
            ret = false;
         }
      }

      if (this.in != null) {
         try {
            this.in.close();
            this.in = null;
         } catch (IOException e) {
            ret = false;
         }
      }

      return ret;
   }

   boolean PrepareSave(String filename) {
      boolean ret = true;

      try {
         this.out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(filename)));
      } catch (IOException e) {
         ret = false;
      }

      return ret;
   }
}
