public class _Info {
   void ShowInfo() {
      GameObject.CrashLog("!!! 2002.01.12: Zapoznaj sie z opisem klasy _Info !!!\n");
      GameObject.CrashLog(
         "!!! 2002.01.12: Nowy ficzer: po ustawieniu w klasie Game statycznej zmiennej 'bCanShowObjectNames' na true, wcisniecie klawisza 'n' spowoduje wyswietlenie sprite'ow z nazwami widocznych MeshObjectow (metoda jest wolana w Camera.java) !!!\n"
      );
      GameObject.CrashLog("!!! 2002.01.15: Nowy ficzer cd.: j.w. + wcisniecie klawisza 'm' spowoduje wyswietlenie dodatkowo pozycji obiektu w swiecie !!!\n");
      GameObject.CrashLog(
         "Zostala usunieta metoda OnInit() a metoda OnCreate() bedzie wolana po wczytaniu calego levelu zamiast po kazdym utworzeniu obiektu podczas wczytywania levelu.\n"
      );
   }
}
