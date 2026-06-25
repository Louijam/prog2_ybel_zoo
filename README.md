Generics
Generics verhindern falsche Typkombinationen bereits zur Compile-Zeit.
Das System stellt sicher, dass nur passende Tiere in passende Gehege eingefügt werden können.
Fehler werden früher erkannt (bevor das Programm läuft), statt erst zur Laufzeit.

Beispiel:

MammalHouse extends Enclosure<Mammal>
Dadurch ist z.B. mammalhouse.add(new Hai("Hai")) nicht erlaubt und führt zu einem Compile-Fehler.
Nur Mammal-Subtypen dürfen eingefügt werden (z.B. Loewe, Gorilla).
Logging
Logger ist besser als System.out.println, weil:
unterschiedliche Wichtigkeitsstufen (INFO, WARNING, SEVERE)
gezielte Filterung der Ausgaben möglich
besser für Wartung und große Systeme geeignet
keine Änderung am Code nötig, um Ausgabeverhalten zu steuern

Log-Level Verwendung:

INFO: normale Aktionen (z.B. Gehege hinzugefügt, Methode aufgerufen)
WARNING: unerwartete Situationen (z.B. Gehege nicht gefunden)
SEVERE: kritische Fehler / inkonsistente Zustände im System

Streams
Streams helfen bei:
kompakter Darstellung von Filter-/Transformationslogik
weniger Boilerplate-Code als klassische Schleifen
bessere Lesbarkeit bei einfachen Abfragen (filter, map, groupingBy)

Hilfreich bei:

getAllAnimals()
countAnimalsByType()
getAnimalsByPredicate()

Eher unübersichtlich bei:

komplexer Logik mit vielen Bedingungen
verschachtelten Strukturen (z.B. mehrere flatMaps + if-Logik)
wenn Debugging notwendig ist (Schleifen sind dann leichter nachvollziehbar)