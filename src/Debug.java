import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Debug {
   private static void GetClassFieldsNames(Class cClass, String sMethodToComplete, java.util.Vector aNames) {
      Field[] aFields = cClass.getDeclaredFields();
      int nMethodLen = sMethodToComplete.length();

      for (int i = 0; i < aFields.length; i++) {
         if (sMethodToComplete.regionMatches(true, 0, aFields[i].getName(), 0, nMethodLen)) {
            aNames.addElement(new String(aFields[i].getName()));
         }
      }

      Class cSuperClass = cClass.getSuperclass();
      if (cClass != Object.class) {
         GetClassFieldsNames(cSuperClass, sMethodToComplete, aNames);
      }
   }

   private static void GetClassMethodsNames(Class cClass, String sMethodToComplete, java.util.Vector aNames) {
      Method[] aMethods = cClass.getDeclaredMethods();
      int nMethodLen = sMethodToComplete.length();

      for (int i = 0; i < aMethods.length; i++) {
         if (sMethodToComplete.regionMatches(true, 0, aMethods[i].getName(), 0, nMethodLen)) {
            aNames.addElement(new String(aMethods[i].getName()));
         }
      }

      Class cSuperClass = cClass.getSuperclass();
      if (cClass != Object.class) {
         GetClassMethodsNames(cSuperClass, sMethodToComplete, aNames);
      }
   }

   public static String[] GetMethodParameters(Class cClass, String sName, int iNumParams) {
      Method[] aMethods = cClass.getDeclaredMethods();

      for (int i = 0; i < aMethods.length; i++) {
         if (aMethods[i].getName().equals(sName)) {
            Class[] aParams = aMethods[i].getParameterTypes();
            if (aParams.length == iNumParams) {
               Class cRetVal = aMethods[i].getReturnType();
               String[] aRet = new String[aParams.length + 1];
               aRet[aParams.length] = cRetVal.toString();

               for (int j = 0; j < aParams.length; j++) {
                  aRet[j] = aParams[j].toString();
               }

               return aRet;
            }
         }
      }

      Class cSuperClass = cClass.getSuperclass();
      return cClass != Object.class
         ? GetMethodParameters(cSuperClass, sName, iNumParams)
         : null;
   }

   public static boolean CheckClassMember(String sClassName, String sMemberName) {
      try {
         Class cClass = Class.forName(sClassName);
         return CheckClassMember(cClass, sMemberName);
      } catch (ClassNotFoundException e) {
         GameObject.LogD("No such class <" + sClassName + ">\n");
         return false;
      }
   }

   public static boolean CheckClassMember(Class cClass, String sMemberName) {
      try {
         Field field = cClass.getDeclaredField(sMemberName);
         return true;
      } catch (NoSuchFieldException e) {
         Class cSuperClass = cClass.getSuperclass();
         return cClass != Object.class
            ? CheckClassMember(cSuperClass, sMemberName)
            : false;
      } catch (SecurityException e) {
         GameObject.LogD("Security exception\n");
         return false;
      }
   }

   public static String[] CompleteFieldMember(String sClassName, String sMethodToComplete) {
      try {
         Class cClass = Class.forName(sClassName);
         return CompleteFieldMember(cClass, sMethodToComplete);
      } catch (ClassNotFoundException e) {
         GameObject.LogD("No such class <" + sClassName + ">\n");
         return null;
      }
   }

   public static String[] CompleteFieldMember(Class cClass, String sMethodToComplete) {
      java.util.Vector aNames = new java.util.Vector(0);
      GetClassFieldsNames(cClass, sMethodToComplete, aNames);
      String[] aRet = new String[aNames.size()];
      aNames.copyInto(aRet);
      return aRet;
   }

   public static String[] CompleteMethodMember(String sClassName, String sMethodToComplete) {
      try {
         Class cClass = Class.forName(sClassName);
         return CompleteMethodMember(cClass, sMethodToComplete);
      } catch (ClassNotFoundException e) {
         GameObject.LogD("No such class <" + sClassName + ">\n");
         return null;
      }
   }

   public static String[] CompleteMethodMember(Class cClass, String sMethodToComplete) {
      java.util.Vector aNames = new java.util.Vector(0);
      GetClassMethodsNames(cClass, sMethodToComplete, aNames);
      String[] aRet = new String[aNames.size()];
      aNames.copyInto(aRet);
      return aRet;
   }
}
