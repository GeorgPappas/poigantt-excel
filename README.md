# PoiGantt – Διαχείριση Έργων & Παραγωγή Διαγραμμάτων Gantt

Εφαρμογή σε Java για τη φόρτωση, οργάνωση και οπτικοποίηση εργασιών έργου σε μορφή διαγράμματος Gantt (αρχεία Excel `.xls` / `.xlsx`) με χρήση της βιβλιοθήκης **Apache POI**.

## Δυνατότητες
* **Φόρτωση δεδομένων:** Υποστήριξη ανάγνωσης εργασιών από αρχεία `.tsv`, `.xls` και `.xlsx`.
* **Ιεραρχία εργασιών:** Αυτόματη ομαδοποίηση σε top-level tasks και subtasks (`TaskManager`, `TaskAbstract`, `Task`) με υπολογισμό συνολικού κόστους, προσπάθειας (effort) και διάρκειας.
* **Φιλτράρισμα & ανάκτηση:** Ανάκτηση όλων των εργασιών, μόνο των top-level tasks ή εργασιών εντός συγκεκριμένου εύρους IDs (`getTasksInRange`).
* **Παραγωγή Excel & Gantt Charts:** Δημιουργία φύλλων εργασίας με προσαρμοσμένη μορφοποίηση (`Formatting`, `IntermediateRepresentation`) και οπτική αναπαράσταση χρονοδιαγράμματος Gantt.

## Δομή Έργου
* `src/main/java/app/` – Κύρια κλάση εκκίνησης (`Main`) και `ApplicationController`.
* `src/main/java/service/` – Λογική ελέγχου και εξαγωγής (`MainController`).
* `src/main/java/dom/gantt/` – Μοντέλο δεδομένων (`TaskAbstract`, `Task`, `TaskManager`) και μορφοποίηση Excel (`Formatting`).
* `src/main/java/midRepresentation/` – Ενδιάμεση αναπαράσταση και παραγωγή Excel (`IntermediateRepresentation`).
* `src/main/java/util/` – Βοηθητικοί τύποι (`FileTypes`).
* `src/test/java/Tests/` – JUnit 4 tests (`AllTests`, `TestLoadData`, `TaskRetrievalTest`, `IntermediateRepresentationTest`, `FormattingTest`, `OutputFileCreationTest`, `GanttChartTest`).
* `src/test/resources/input/` – Δείγματα αρχείων εισόδου (`EggsScrambled.tsv`, `.xls`, `.xlsx`).

## Τεχνολογίες & Απαιτήσεις
* **Java:** JDK 17 ή JDK 21 (συνιστάται)
* **Βιβλιοθήκες:** Apache POI (Excel `.xls` / `.xlsx`), JUnit 4
* **IDE:** Eclipse IDE for Java Developers

## Οδηγίες Εκτέλεσης
1. Κάντε clone το repository ή import το project στο Eclipse (`File → Import → Existing Projects into Workspace`).
2. Βεβαιωθείτε ότι οι βιβλιοθήκες στον φάκελο `lib/` βρίσκονται στο Java Build Path.
3. Για να τρέξετε την εφαρμογή, εκτελέστε τη `Main.java` (`Run As → Java Application`).

## Εκτέλεση Tests
Για να εκτελέσετε όλη τη σουίτα ελέγχων:
1. Μεταβείτε στο `src/test/java/Tests/AllTests.java`.
2. Κάντε δεξί κλικ → **Run As → JUnit Test**.

## Μέλη Ομάδας
* Όνομα Επώνυμο – Παππάς Γεώργιος
* Όνομα Επώνυμο – Φώτιος Λισγάρας
