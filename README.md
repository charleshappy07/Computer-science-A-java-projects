# AP Computer Science A — Java Projects

Java coursework from **AP Computer Science A** completed through FLVS (Florida Virtual School).  
**Author:** Charles Goncharov-Pitts

Covers seven modules progressing from primitive types and basic OOP through ArrayLists, 2D arrays, and recursion.

---

## Highlighted Projects

### Magpie Chatbot Lab
`Magpie.java` · `MagpieRunner.java`

A conversational chatbot that uses arrays and string processing to generate context-aware responses. Handles patterns like "I want", "I dislike", "Would you like to", and custom keyword detection using a `findPhrase()` method that searches for whole-word matches.

**Concepts:** String manipulation, arrays, conditionals, OOP

---

### Hurricane Data Analyzer
`Hurricane.java` · `HurricaneTester.java` · `hurricanedata.txt`

Models Atlantic hurricane records with name, year, category, pressure, and windspeed. Reads from a data file and supports sorting and analysis across multiple storm records.

**Concepts:** OOP, constructors, getters/setters, file I/O, formatted output

---

### Mondrian Recursive Art Generator
`Mod07 Assignments/07.03 Introduction to Recursion Project/MondrianRecursion.java`

Generates Mondrian-style abstract art by recursively dividing a 600×600 canvas into rectangles and filling regions with primary colors and neutrals. The base case stops dividing when rectangles reach a minimum size of 50px.

**Concepts:** Recursion, Java Swing/Graphics2D, BufferedImage, base case design

---

### Word Checker
`WordChecker.java` · `WordCheckerTester.java`

Validates a phrase stored as a String array. Checks if a target word exists, verifies the expected word count, and counts total characters. Demonstrates array traversal and encapsulation.

**Concepts:** Arrays, OOP, encapsulation, array traversal

---

### Pet Services 2D Array Project
`Mod07 Common 2D Array Algorithms Project/PetServices.java`

Uses a 2D array to manage pet service bookings. Applies common 2D array algorithms including row/column calculations, element searches, and subset detection.

**Concepts:** 2D arrays, nested loops, algorithms

---

### Fibonacci Calculator
`Mod07 Assignments/07.05 Fibonacci/FibonacciCalculator.java` · `FibonacciRunner.java`

Computes Fibonacci numbers both iteratively and recursively, comparing performance and output between the two approaches.

**Concepts:** Recursion, iteration, method design

---

### Election System
`Mod06 Assignments/06.04 Assignment/Candidate.java` · `ElectionTester.java`

Manages a list of election candidates using an ArrayList. Supports adding, removing, and searching candidates with traversal and replacement algorithms.

**Concepts:** ArrayList, traversal, insertion/deletion

---

### Student Grade Tracker
`Student.java` · `StudentTester.java`

Stores and calculates quiz scores for a student. Demonstrates constructors, getters/setters, and score computation.

**Concepts:** OOP, encapsulation, instance variables

---

## Module Breakdown

| Module | Topic | Key Files |
|---|---|---|
| 1 | Primitive Types, Variables, Expressions, Casting | `MathTrick.java`, `MPG.java` |
| 2 | Classes, Strings, Scanner, Methods, Booleans | `CityWeather.java`, `StringExplorer.java`, `SecretPasscode.java` |
| 3 | If/Else, Loops, File I/O | `Hurricane.java`, `GradeBook.java`, `WordChecker.java` |
| 4 | OOP, Constructors, Overloading, Encapsulation | `Student.java`, `Avatar.java`, `VideoGame.java`, `Magpie.java` |
| 5 | Arrays, Traversal, Arrays of Objects, Wrapper Classes | `WordChecker.java`, `Tournament.java` |
| 6 | ArrayLists, Traversals, Insertions, Deletions | `Candidate.java`, `InventoryItem.java`, `PlanetV11.java` |
| 7 | 2D Arrays, Recursion | `PetServices.java`, `MondrianRecursion.java`, `FibonacciCalculator.java` |

---

## Concepts Covered

- Object-Oriented Programming (classes, constructors, encapsulation, getters/setters)
- Primitive and reference types, casting, wrapper classes
- Control flow: if/else, nested if, while loops, for loops
- String methods and manipulation
- File I/O with Scanner and PrintWriter
- Arrays — creation, traversal, algorithms (search, sort, reverse)
- ArrayLists — add, remove, replace, traverse
- 2D arrays — row/column operations, element checks, subset detection
- Recursion — factorial, Fibonacci, GCD, string recursion, Mondrian art
- Java Swing & Graphics2D (recursive visual art)

---

## Running a Project

Any `.java` file can be compiled and run with:

```bash
javac FileName.java
java FileName
```

For projects with a tester class:

```bash
javac Hurricane.java HurricaneTester.java
java HurricaneTester
```

For the Mondrian art project:

```bash
javac MondrianRecursion.java
java MondrianRecursion
```

Requires **Java 11+**.
