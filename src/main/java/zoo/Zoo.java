package zoo;

import java.util.*;
import java.util.function.Predicate;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import zoo.tiere.*;
import zoo.gehege.*;

public class Zoo {
  private final String name;
  private final Set<Enclosure<? extends Animal>> gehegeListe = new HashSet<>();

  private static final Logger logger = Logger.getLogger(Zoo.class.getName());

  public Zoo(String name) {

    logger.info("Zoo erstellt: " + name);
    this.name = name;
  }

  public boolean addEnclosure(Enclosure<? extends Animal> enclosure) {

    logger.info("addEnclosure aufgerufen: " + enclosure.getName());

    boolean result = gehegeListe.add(enclosure);


    logger.fine("Gehegeanzahl: " + gehegeListe.size());

    return result;
  }

  public boolean removeEnclosure(Enclosure<? extends Animal> enclosure) {

    logger.info("removeEnclosure aufgerufen: " + enclosure.getName());

    boolean result = gehegeListe.remove(enclosure);

    if (!result) {

      logger.warning("Gehege nicht gefunden zum Entfernen: " + enclosure.getName());
    }


    logger.fine("Gehegeanzahl: " + gehegeListe.size());

    return result;
  }

  public List<Enclosure<? extends Animal>> getEnclosures() {

    logger.info("getEnclosures aufgerufen");


    logger.fine("Anzahl Gehege: " + gehegeListe.size());

    return List.copyOf(gehegeListe);
  }

  public Optional<Enclosure<? extends Animal>> findEnclosureByName(String name) {

    logger.info("findEnclosureByName aufgerufen: " + name);

    return gehegeListe.stream()
        .filter(e -> e.getName().equals(name))
        .findFirst()
        .or(
            () -> {

              logger.warning("Gehege nicht gefunden: " + name);
              return Optional.empty();
            });
  }

  public List<Animal> getAllAnimals() {

    logger.info("getAllAnimals aufgerufen");

    List<Animal> result =
        gehegeListe.stream()
            .flatMap(e -> e.getInhabitants().stream())
            .map(a -> (Animal) a)
            .toList();


    logger.fine("Anzahl Tiere: " + result.size());

    return result;
  }

  public List<Mammal> getAllMammals() {

    logger.info("getAllMammals aufgerufen");

    List<Mammal> result =
        getAllAnimals().stream().filter(Mammal.class::isInstance).map(Mammal.class::cast).toList();


    logger.fine("Anzahl Mammals: " + result.size());

    return result;
  }

  public List<Animal> getAnimalsByPredicate(Predicate<Animal> predicate) {

    logger.info("getAnimalsByPredicate aufgerufen");

    List<Animal> result = getAllAnimals().stream().filter(predicate).toList();


    logger.fine("Gefilterte Tiere: " + result.size());

    return result;
  }

  public Map<Class<? extends Animal>, Long> countAnimalsByType() {

    logger.info("countAnimalsByType aufgerufen");

    Map<Class<? extends Animal>, Long> result =
        getAllAnimals().stream()
            .collect(Collectors.groupingBy(Animal::getClass, Collectors.counting()));


    logger.fine("Anzahl Typen: " + result.size());

    return result;
  }

  public List<Enclosure<? extends Animal>> getOvercrowdedEnclosures(int limit) {

    logger.info("getOvercrowdedEnclosures aufgerufen mit limit: " + limit);

    List<Enclosure<? extends Animal>> result =
        gehegeListe.stream().filter(e -> e.getInhabitants().size() > limit).toList();

    if (result.isEmpty()) {

      logger.warning("Keine überfüllten Gehege gefunden (limit: " + limit + ")");
    }


    logger.fine("Overcrowded Gehege: " + result.size());

    return result;
  }

  public String summary() {

    logger.info("summary aufgerufen");

    String typeSummary =
        countAnimalsByType().entrySet().stream()
            .map(e -> e.getKey().getSimpleName() + ": " + e.getValue())
            .collect(Collectors.joining(", "));

    String result =
        "Zoo mit "
            + gehegeListe.size()
            + " Gehegen und "
            + getAllAnimals().size()
            + " Tieren: "
            + typeSummary;


    logger.fine("Summary erstellt");

    return result;
  }

  public String getName() {
    return name;
  }
}
