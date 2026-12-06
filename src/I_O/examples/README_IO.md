# Java I/O — Ευρετήριο παραδειγμάτων (μαθήματα 1–7)

Χρησιμοποίησε το σχετικό παράδειγμα όταν κολλάς σε άσκηση, όχι ως έτοιμη λύση. Τα νέα παραδείγματα έχουν ξεχωριστό main και package I_O.examples. Εκτέλεσέ τα από τη ρίζα του repository (Java 16+ για Stream.toList()). Δημιουργούν/τροποποιούν μόνο τα δικά τους δεδομένα στο src/I_O/examples/demo-data. Μην αποθηκεύεις προσωπικά αρχεία εκεί. Τα αποτελέσματα με διαδρομές και σειρά καταλόγου εξαρτώνται από το λειτουργικό σύστημα. Τα αναμενόμενα μεγέθη/πλήθη προϋποθέτουν καθαρούς demo φακέλους.

| Αν κολλάς σε... | Παράδειγμα |
|---|---|
| read(), write(int), -1, 0..255, try-with-resources | [Example2_1_ByteStreams](Example2_1_ByteStreams.java) |
| Αντιγραφή/φιλτράρισμα byte προς byte | [Example3_1_CopyAndFilter](Example3_1_CopyAndFilter.java) |
| int, double, boolean, UTF, σειρά, μέγεθος | [Example4_1_DataTypes](Example4_1_DataTypes.java) |
| Header, validation, EOFException, ελλιπή/επιπλέον δεδομένα | [Example4_2_HeaderAndValidation](Example4_2_HeaderAndValidation.java) |
| Buffering, flush, close, Data Streams | [Example5_1_BufferedStreams](Example5_1_BufferedStreams.java) |
| File: metadata, paths, mkdir, mkdirs, createNewFile, delete | [Example6_6_FileOperations](Example6_6_FileOperations.java) |
| File: listFiles, αναδρομή, μέγεθος, null | [Example6_7_RecursiveFiles](Example6_7_RecursiveFiles.java) |
| Path: name, parent, resolve, normalize, relativize | [Example7_3_PathOperations](Example7_3_PathOperations.java) |
| Files: exists, isRegularFile, isDirectory, size, create | [Example7_4_FilesBasics](Example7_4_FilesBasics.java) |
| Files: copy, move, delete, deleteIfExists, REPLACE_EXISTING | [Example7_5_CopyMoveDelete](Example7_5_CopyMoveDelete.java) |
| Files.list/walk, maxDepth, filter, count, toList, method refs | [Example7_6_ListAndWalk](Example7_6_ListAndWalk.java) |
| newInputStream/newOutputStream, όλα τα διδαγμένα OpenOptions | [Example7_7_OpenOptions](Example7_7_OpenOptions.java) |
| IOException και ειδικές εξαιρέσεις | [Example7_8_Exceptions](Example7_8_Exceptions.java) |

## Υπάρχοντα παραδείγματα
- [Example6_1](Example6_1.java), [Example6_3](Example6_3.java), [Example6_5](Example6_5.java), [example7_2](example7_2.java): διατηρούνται αμετάβλητα.

## Κανόνες επανάληψης
- Δυαδική ανάγνωση/εγγραφή μόνο byte προς byte ή με τους διδαγμένους Data Streams.
- Το -1 σημαίνει EOF μόνο για read(), όχι για readInt().
- Διατήρησε την ίδια σειρά και τύπο εγγραφής/ανάγνωσης.
- Κλείνε streams με try-with-resources, συμπεριλαμβανομένων των Files.list/walk.
- Ξεχώρισε CREATE, CREATE_NEW, APPEND, TRUNCATE_EXISTING και WRITE.
- Δεν περιλαμβάνονται byte arrays, serialization, character streams ή άλλες αδίδακτες ενότητες.
