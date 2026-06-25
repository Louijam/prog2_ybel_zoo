package zoo.tiere;

public sealed interface Animal permits Mammal, Fish, Reptile, Bird {}
