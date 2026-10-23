import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ClassReloader extends ClassLoader {
   public ClassReloader() {
      System.out.println("[ClassReloader.ClassReloader]\n");
   }

   private byte[] getType(String typeName) {
      String fileName = "Java" + File.separatorChar + typeName.replace('.', File.separatorChar) + ".class";

      FileInputStream fis;
      try {
         fis = new FileInputStream(fileName);
      } catch (FileNotFoundException e) {
         System.out.println("file not found");
         return null;
      }

      BufferedInputStream bis = new BufferedInputStream(fis);
      ByteArrayOutputStream out = new ByteArrayOutputStream();

      try {
         for (int c = bis.read(); c != -1; c = bis.read()) {
            out.write(c);
         }
      } catch (IOException e) {
         System.out.println("io exception");
         return null;
      }

      return out.toByteArray();
   }

   public synchronized Class loadClass(String typeName, boolean resolveIt) throws ClassNotFoundException {
      System.out.println("[ClassReloader.loadClass] Loading class <" + typeName + ">\n");
      Class result = this.findLoadedClass(typeName);
      if (result != null) {
         return result;
      }

      if (!typeName.endsWith("Special")) {
         try {
            return super.findSystemClass(typeName);
         } catch (ClassNotFoundException e) {
         }
      }

      byte[] typeData = this.getType(typeName);
      if (typeData == null) {
         throw new ClassNotFoundException();
      }

      result = this.defineClass(typeName, typeData, 0, typeData.length);
      if (result == null) {
         throw new ClassFormatError();
      }

      if (resolveIt) {
         this.resolveClass(result);
      }

      return result;
   }
}
