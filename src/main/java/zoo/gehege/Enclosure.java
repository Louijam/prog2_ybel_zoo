package zoo.gehege;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import zoo.tiere.Animal;

public class Enclosure<T extends Animal> {
  private final String name;
  private final Set<T> tierliste = new HashSet<>();

  public Enclosure(String name) {
    this.name = name;
  }

  public boolean add(T animal) {
    return tierliste.add(animal);
  }

  public boolean remove(T animal) {
    return tierliste.remove(animal);
  }

  public String getName() {
    return name;
  }

  public List<T> getInhabitants() {
    return List.copyOf(tierliste);
  }
}
