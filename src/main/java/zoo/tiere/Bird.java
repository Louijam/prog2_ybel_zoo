package zoo.tiere;

public sealed interface Bird extends Animal permits Pinguin, Papagei {}
