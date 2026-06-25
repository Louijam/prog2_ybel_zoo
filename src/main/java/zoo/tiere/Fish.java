package zoo.tiere;

public sealed interface Fish extends Animal permits Hai, Karpfen {}
