import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class MapInputStream extends FilterInputStream {
   public float readFloat() throws IOException {
      return Float.intBitsToFloat(this.readInt());
   }

   MapInputStream(InputStream cInputStream) {
      super(cInputStream);
   }

   public int readUnsignedShort() throws IOException {
      int ch1 = this.read();
      int ch2 = this.read();
      if ((ch1 | ch2) < 0) {
         throw new EOFException();
      } else {
         return (ch1 << 8) + ch2;
      }
   }

   public int readInt() throws IOException {
      int a = this.read();
      int b = this.read();
      int c = this.read();
      int d = this.read();
      return (d << 24) + (c << 16) + (b << 8) + a;
   }

   String readString() throws IOException {
      StringBuffer str = new StringBuffer();

      for (int nextchar = this.read(); nextchar != 0 && nextchar != -1; nextchar = this.read()) {
         str.append((char)nextchar);
      }

      return new String(str);
   }
}
