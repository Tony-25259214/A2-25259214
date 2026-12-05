# A2-25259214 — PROG2004 Assessment 2

A theme park ride, show and guest management backbone, built with Java. The
system models staff and patrons, coasters and performances, waiting queues,
visit histories, park-wide reporting, file backup/restore, and concurrent
operation of multiple venues. There is no UI; the `main` method runs a
scripted simulation that prints normal and refusal/error cases to the console.

- Name: Tony
- SCU account: 25259214

## Project structure

```
A2-25259214/
└── src/
    ├── AssignmentTwo.java                  # main method: scripted demonstration (Parts 1–8)
    ├── Employee.java                       # staff member with department (Part 1)
    ├── Patron.java                         # guest, Comparable by age, preference label (Part 1)
    ├── InspectableItem.java                # contract for safety-inspectable items (Part 2)
    ├── Venue.java                          # abstract common supertype for all venues (Part 2)
    ├── RideAttraction.java                 # subclass: ride, inspectable (Parts 2, 5)
    ├── ShowAttraction.java                 # subclass: show, runs to an empty house (Parts 2, 5)
    ├── Washroom.java                       # facility, inspectable, not a venue (Part 2)
    ├── NameThenPreferenceComparator.java   # second ordering: name then preference (Part 4)
    ├── ThemePark.java                      # registry: HashMap lookup, HashSet distinct count (Part 6)
    └── ArchiveStore.java                   # text backup/restore with error handling (Part 7)
```

## How to compile and run

From the project root (`A2-25259214`):

```
javac -encoding UTF-8 -d out src\*.java
java -cp out AssignmentTwo
```

Or open the folder in VS Code with the Java extension pack and run
`AssignmentTwo` directly.

## Concept map (Modules 3–6)

| Part | Module | Key concept |
| --- | --- | --- |
| 1 People | M3 | Encapsulation, `Comparable`, `equals`/`hashCode`, overloaded constructors |
| 2 Venues | M3 | Abstract class, inheritance, polymorphism, interface |
| 3 Waiting line | M3–M4 | `ArrayDeque` FIFO queue |
| 4 History | M3–M4 | `ArrayList`, `contains`, `Comparator`, `Collections.sort` |
| 5 Operating | M3–M4 | Template method, per-cycle capacity, cycle count |
| 6 ThemePark | M3–M4 | `HashMap` lookup, `HashSet` distinct guests |
| 7 Backup/restore | M5 | File I/O, exception handling, try-with-resources |
| 8 Concurrency | M6 | `ExecutorService` thread pool, `synchronized`, `awaitTermination` |

## Submission checklist

- [x] Java project with all source files (`src/`)
- [x] GitHub repository: https://github.com/Tony-25259214/A2-25259214
- [ ] WakaTime report / screenshots attached as `A2-25259214-WakaTime.png/jpg/pdf`
- [x] Short demonstration video link: https://scuonline-my.sharepoint.com/:v:/g/personal/t_shan_10_student_scu_edu_au/IQBspYKIC7_IRaTF7ib3waVRAWRX93B5CEv1lLqn9i_lCn8?nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJPbmVEcml2ZUZvckJ1c2luZXNzIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXciLCJyZWZlcnJhbFZpZXciOiJNeUZpbGVzTGlua0NvcHkifX0&e=FwFXBj
- [ ] GenAI declaration statement included in the submission comments
