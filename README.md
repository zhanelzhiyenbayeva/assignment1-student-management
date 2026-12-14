# Assignment 1 - Student Management System

## 1. Project Description

This project is a simple Student Management System developed using Java. It stores student information, manages courses, calculates GPA, and processes student credits.

## 2. Classes

### Student.java

This class stores student information using private fields:

- Name
- ID
- Major
- GPA
- Credits

Methods:
- Getters and setters
- `addCredits()`
- `updateGPA()`
- `isHonors()`
- `toString()`

### Course.java

This class manages course information and students using a Student array.

Methods:
- `addStudent()`
- `courseAverageGPA()`
- `highestCreditStudent()`
- `toString()`

### Main.java

This class contains the main method. It creates students, updates their GPA and credits, creates a course, and tests the program methods.

Additional methods:
- `getTopStudent()`
- `countHonors()`
- `totalCredits()`

## 3. Java Concepts Used

- Classes and Objects
- Encapsulation
- Private Fields
- Constructors
- Getters and Setters
- Methods
- Arrays
- For Loops
- If/Else Statements

## 4. How to Run

1. Open the project in IntelliJ IDEA.
2. Open `Main.java`.
3. Click the Run button.
4. Check the output in the Run window.

## 5. Project Structure

```text
Assignment 1 Zhanel/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
├── README.md
└── .gitignore
```

## 6. Screenshots

Screenshots of the program execution and project structure are available in the `docs/screenshots/` folder.

## 7. Reflection

In this assignment, I learned how to create classes and objects in Java. I practiced constructors, methods, arrays, loops, and getters and setters.

One challenge was connecting different classes. I learned that encapsulation protects data using private fields, while OOP makes code more organized and reusable.

## Author

Zhiyenbayeva Zhanel BDA-2605

