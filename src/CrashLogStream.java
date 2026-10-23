import java.io.OutputStream;

public class CrashLogStream extends OutputStream {
   int nPos = 0;
   byte[] aStream = new byte[255];

   public native void WriteToCrashLog(byte[] var1, int var2);

   public void write(int b) {
      this.aStream[this.nPos++] = (byte)b;
      if (this.nPos == 255) {
         this.flush();
      }
   }

   public void WriteToCrashLog2(byte[] tab, int nPos) {
      StringBuffer sTextToWrite = new StringBuffer(nPos);

      for (int i = 0; i < nPos; i++) {
         sTextToWrite.append(tab[i]);
      }

      GameObject.CrashLog(sTextToWrite.toString() + "\n");
   }

   public void flush() {
      if (this.nPos != 0) {
         this.WriteToCrashLog(this.aStream, this.nPos);
         this.nPos = 0;
      }
   }
}
