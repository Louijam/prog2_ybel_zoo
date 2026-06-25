package zoo.tiere;

public sealed interface Cat extends Mammal permits Loewe, Tiger {}
