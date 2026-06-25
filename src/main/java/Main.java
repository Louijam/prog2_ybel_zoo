import java.util.logging.Level;
import java.util.logging.Logger;
import zoo.Zoo;
import zoo.tiere.*;
import zoo.gehege.*;

public class Main {
  public static void main(String[] args) {

    // 🔧 Logger Setup
    Logger root = Logger.getLogger("");
    root.setLevel(Level.INFO);
    for (var h : root.getHandlers()) {
      h.setLevel(Level.INFO);
    }

    Biber biber1 = new Biber("Biber 1");
    Biber biber2 = new Biber("Biber 2");
    Maus maus = new Maus("Maus");

    Krokodil krokodil = new Krokodil("Krokodil");
    Eidechse eidechse = new Eidechse("Eidechse");

    Hai hai = new Hai("Hai");
    Karpfen karpfen = new Karpfen("Karpfen");

    Loewe loewe = new Loewe("Loewe");
    Tiger tiger = new Tiger("Tiger");

    Papagei papagei = new Papagei("Papagei");
    Pinguin pinguin = new Pinguin("Pinguin");

    Schimpanse schimpanse = new Schimpanse("Schimpanse");
    Gorilla gorilla = new Gorilla("Gorilla");

    Enclosure<Fish> aquarium = new Aquarium("Haibecken");
    Enclosure<Reptile> terrarium = new Terrarium("Terrarium");
    MammalHouse mammalhouse = new MammalHouse("Nagetierhaus");
    CatHouse cathouse = new CatHouse("Katzengehege");

    aquarium.add(hai);
    aquarium.add(karpfen);
    aquarium.add(new Hai("Hammerhai"));

    terrarium.add(krokodil);
    terrarium.add(eidechse);

    mammalhouse.add(loewe);
    mammalhouse.add(tiger);
    mammalhouse.add(gorilla);

    cathouse.add(loewe);

    Zoo zoo1 = new Zoo("Louis Zoo");

    System.out.println("=== INFO LEVEL ===");

    zoo1.addEnclosure(aquarium);
    zoo1.addEnclosure(terrarium);
    zoo1.addEnclosure(cathouse);
    zoo1.addEnclosure(mammalhouse);

    System.out.println(zoo1.getEnclosures());
    System.out.println(zoo1.getAllAnimals());

    System.out.println("\n=== FINE LEVEL ===");

    root.setLevel(Level.FINE);
    for (var h : root.getHandlers()) {
      h.setLevel(Level.FINE);
    }

    zoo1.getAllAnimals();
    zoo1.summary();

    System.out.println("\n=== WARNING DEMO ===");

    zoo1.findEnclosureByName("ExistiertNicht")
        .ifPresentOrElse(
            e -> System.out.println(e.getName()), () -> System.out.println("nicht gefunden"));

    System.out.println("\n=== REMOVE TEST ===");

    zoo1.removeEnclosure(aquarium);
    zoo1.removeEnclosure(aquarium); // sollte WARNING triggern
  }
}
