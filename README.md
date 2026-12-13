# Student Record System (Java)

A console-based application to manage student records: add students, record subject-wise marks, calculate averages and grades, search, update, delete and rank students. Records are saved to a CSV file so data persists between runs.

## Features
- Add, view, update and delete student records
- Subject-wise marks with automatic average and grade (A–F)
- Search students by name
- Ranking of students by average marks
- Data saved to and loaded from `students.csv`
- Input validation and error handling (duplicate IDs, invalid marks, missing students, non-numeric input)

## OOP concepts used
| Concept | Where |
|---|---|
| Abstraction | `Person` is an abstract class with abstract method `getRole()` |
| Inheritance | `Student extends Person` |
| Encapsulation | Private fields with validated getters/setters |
| Polymorphism | `getRole()`, `toString()`, `generateReport()` and `compareTo()` are overridden |
| Interfaces | `Student` implements `Reportable` and `Comparable<Student>` |
| Custom exceptions | `StudentNotFoundException` |
| Collections | `ArrayList` of students, `LinkedHashMap` of marks, `Collections.sort` |
| File I/O | `BufferedReader` / `BufferedWriter` with try-with-resources |

## Project structure
```
Person.java                    abstract base class
Reportable.java                interface
Student.java                   student model
StudentNotFoundException.java  custom exception
StudentManager.java            business logic + file storage
Main.java                      console menu
```

## How to run
Requires Java 17 or later.
```
javac *.java
java Main
```

## Sample output
```
===== STUDENT RECORD SYSTEM =====
1. Add student
2. Add / update marks
3. View student report
4. List all students
5. Search by name
6. Update student details
7. Delete student
8. Show ranking (by average)
0. Save and exit
```
