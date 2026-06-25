package zoo.tiere;

public sealed interface Mammal extends Animal permits Primate, Rodent, Cat {}
