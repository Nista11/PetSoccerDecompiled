public class FileChunk {
   public int nCPPID;

   public native float LoadFloat();

   public native void SaveBool(boolean var1);

   public native void SaveInt(int var1);

   public native void SaveVector(Vector var1);

   public native void SaveString(String var1);

   public native Vector LoadVector();

   public native void LockSave();

   public native boolean LoadBool();

   public native int GetID();

   public native void delete();

   public native void SaveFloat(float var1);

   public native int LoadInt();

   public native int GetDataToRead();

   public native String LoadString();
}
