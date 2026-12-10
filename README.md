# Immutable Point – OOP with Java

**Course:** OOP with Java (1BCS302)  
**Micro-Project Number:** 23  
**Project Title:** Immutable Point  
**Difficulty:** Advanced

## 1. Student Details

| Role | Name | USN | GitHub Username |
|---|---|---|---|
| Individual Developer | Abhishek Hirekodi | 2BL25CS004 | AbhishekHirekodi |

**Project Type:** Individual Submission (subject to instructor approval).

## 2. Problem Statement

Develop a Java class named `Point` with two final fields, `x` and `y`, initialized through a constructor. The class demonstrates immutability by ensuring that the original point cannot be modified. The `translate()` and `scale()` methods return new Point objects instead of changing the existing object.

## 3. Objectives

- Understand final fields in Java.
- Implement an immutable class.
- Understand constructors and object creation.
- Demonstrate methods that return objects.
- Verify that the original object remains unchanged.

## 4. OOP Concepts Used

| Concept | Implementation |
|---|---|
| Classes and Objects | `Point` and `Main` classes |
| Constructors | Initialize coordinates in `Point` |
| Final Fields | `x` and `y` are declared final |
| Immutability | Original coordinates cannot be reassigned |
| Returning Objects | `translate()` and `scale()` return new Point objects |

## 5. Project Structure

```text
oopj-microproject-23/
├── README.md
├── .gitignore
├── src/
│   ├── Main.java
│   └── Point.java
├── output/
│   └── sample-output.txt
└── report/
    └── report.pdf
```

## 6. How to Compile and Run

Open the terminal in the project root directory.

**Compile:**

```bash
javac -d . src/*.java
```

**Run:**

```bash
java Main
```

## 7. Sample Input

The program uses the following values directly in `Main.java`:

- Original coordinates: x = 10, y = 20
- Translation values: dx = 5, dy = 3
- Scaling factor: 2

## 8. Sample Output

```text
Original Point: (10.0, 20.0)
Translated Point: (15.0, 23.0)
Scaled Point: (20.0, 40.0)
Original Point After Operations: (10.0, 20.0)
```

## 9. Conclusion

This project demonstrates immutability in Java using final fields and constructors. The `translate()` and `scale()` methods return new Point objects without modifying the original object. It provides a practical understanding of classes, objects, final fields, immutability, and returning objects.