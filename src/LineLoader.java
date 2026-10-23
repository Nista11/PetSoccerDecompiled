import java.io.IOException;

public class LineLoader {
   boolean bLoop = false;
   java.util.Vector vLines = new java.util.Vector();
   int nPointsCount = -1;
   int nMainLineIndex = -1;

   void LoadMainPoints(MapInputStream cMapStream, Vector vLeft, Vector vMiddle, Vector vRight) {
      try {
         vMiddle.fX = cMapStream.readFloat();
         vMiddle.fY = cMapStream.readFloat();
         vMiddle.fZ = cMapStream.readFloat();
         vLeft.fX = cMapStream.readFloat();
         vLeft.fY = cMapStream.readFloat();
         vLeft.fZ = cMapStream.readFloat();
         vRight.fX = cMapStream.readFloat();
         vRight.fY = cMapStream.readFloat();
         vRight.fZ = cMapStream.readFloat();
      } catch (IOException e) {
         GameObject.LogD("Blad czytania trasy z pliku\n");
      }
   }

   int GetLinesCount() {
      return this.vLines.size();
   }

   void Load(MapInputStream cMapStream) {
      try {
         if (cMapStream.readInt() != 0) {
            this.bLoop = true;
         } else {
            this.bLoop = false;
         }

         int iPoints = cMapStream.readInt();
         this.nPointsCount = iPoints;
         Line LineLeft = new Line();
         this.vLines.addElement(LineLeft);
         Line LineMiddle = new Line();
         this.vLines.addElement(LineMiddle);
         Line LineRight = new Line();
         this.vLines.addElement(LineRight);
         Vector vLeft = null;
         Vector vMiddle = null;
         Vector vRight = null;
         this.nMainLineIndex = 1;

         for (int i = 0; i < iPoints; i++) {
            vLeft = new Vector();
            vMiddle = new Vector();
            vRight = new Vector();
            this.LoadMainPoints(cMapStream, vLeft, vMiddle, vRight);
            LineLeft.AddPoint(new LinePoint(vLeft));
            LineMiddle.AddPoint(new LinePoint(vMiddle));
            LineRight.AddPoint(new LinePoint(vRight));
         }
      } catch (IOException e) {
         GameObject.LogD("Blad czytania trasy z pliku\n");
      }
   }

   Line GetLine(int nLine) {
      return nLine >= 0 && nLine < this.vLines.size() ? (Line)this.vLines.elementAt(nLine) : null;
   }

   void PropagateBools() {
      Line mainLine = this.GetLine(this.nMainLineIndex);
      Line Line = null;

      for (int j = 0; j < this.GetLinesCount(); j++) {
         Line = this.GetLine(j);
         if (j != this.nMainLineIndex) {
            for (int i = 0; i < mainLine.GetPointsCount(); i++) {
               Line.GetPoint(i).bStartPoint = mainLine.GetPoint(i).bStartPoint;
            }
         }
      }
   }

   void LoadBools(MapInputStream cMapStream) {
      try {
         int iPoints = cMapStream.readInt();
         Line mainLine = this.GetLine(this.nMainLineIndex);
         if (iPoints != mainLine.GetPointsCount()) {
            GameObject.CrashLog("Error: LineManager.LoadBools() - liczba zapisanych booli jest rozna od liczby punktow");
         }

         for (int i = 0; i < iPoints; i++) {
            if (cMapStream.readInt() > 0) {
               mainLine.GetPoint(i).bStartPoint = true;
            }
         }
      } catch (IOException e) {
         GameObject.LogLine("Line.Load: Blad czytania trasy z pliku\n");
      }
   }

   int GetMainLineIndex() {
      return this.nMainLineIndex;
   }

   void delete() {
      if (this.vLines != null) {
         for (int i = 0; i < this.vLines.size(); i++) {
            ((Line)this.vLines.elementAt(i)).delete();
         }

         this.vLines.removeAllElements();
      }

      this.vLines = null;
   }

   void LoadAddLayers(MapInputStream cMapStream) {
      try {
         int iAddLayers = cMapStream.readInt();
         GameObject.LogLine("Laduje " + iAddLayers + " dodatkowe warstwy dla trasy");
         Line newLineLeft = null;
         Line newLineRight = null;

         for (int i = 0; i < iAddLayers; i++) {
            newLineLeft = new Line();
            newLineRight = new Line();
            this.vLines.insertElementAt(newLineLeft, 0);
            this.nMainLineIndex++;
            this.vLines.addElement(newLineRight);
         }

         Vector vLeft = null;
         Vector vRight = null;

         for (int j = 0; j < this.nPointsCount; j++) {
            for (int k = 0; k < iAddLayers; k++) {
               newLineLeft = (Line)this.vLines.elementAt(this.nMainLineIndex - 2 - k);
               newLineRight = (Line)this.vLines.elementAt(this.nMainLineIndex + 2 + k);
               vLeft = new Vector(cMapStream.readFloat(), cMapStream.readFloat(), cMapStream.readFloat());
               vRight = new Vector(cMapStream.readFloat(), cMapStream.readFloat(), cMapStream.readFloat());
               newLineLeft.AddPoint(new LinePoint(vLeft));
               newLineRight.AddPoint(new LinePoint(vRight));
            }
         }

         this.PropagateBools();
      } catch (IOException e) {
         GameObject.LogD("Blad czytania trasy z pliku\n");
      }
   }
}
