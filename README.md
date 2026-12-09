# Assignment 1: Object-Oriented Student Management System

A console Java program that manages students and courses. It shows the core ideas of
object-oriented programming: classes and objects, constructors, encapsulation, data hiding,
arrays of objects and composition.

**Version:** 1.0

## Table of Contents

- [A. Project Overview](#a-project-overview)
- [B. Class Descriptions](#b-class-descriptions)
- [C. Instructions to Compile and Run](#c-instructions-to-compile-and-run)
- [D. Screenshots](#d-screenshots)
- [E. Reflection](#e-reflection)
- [Repository Structure](#repository-structure)

---

## A. Project Overview

### Purpose

The program keeps track of students (name, ID, major, GPA, credits) and the courses they
are enrolled in. It can update a student's GPA and credits, decide whether a student has
honors status, enroll students in a course, and calculate statistics such as the course
average GPA, the student with the most credits, the student with the highest GPA, the number
of honors students and the total credits earned.

### Classes

| Class | Role |
|-------|------|
| `Student` | Stores one student's data in private fields and gives controlled access through getters, setters and utility methods. |
| `Course` | Stores a course name, an instructor and an array of `Student` objects (composition). Calculates course statistics. |
| `Main` | Driver program. Creates students and a course, updates data, prints results, shows error handling and runs the Part 2 array processing methods. |

### Goals

1. Model real-world entities (students and courses) as Java classes.
2. Protect each object's data with `private` fields and validated `public` methods.
3. Use arrays of objects, loops and conditions to calculate statistics.
4. Handle invalid input (bad GPA, negative credits, wrong array index, empty names) without
   crashing and without corrupting an object's state.

### How the project uses the learned topics

| Topic | Where it is used |
|-------|------------------|
| Data types and variables | `String` for name/ID/major, `double` for GPA, `int` for credits, `boolean` for honors status. |
| Conditions | GPA range checks, `isHonors()`, finding the maximum in `highestCreditStudent()` and `getTopStudent()`. |
| Loops | `for` and for-each loops over the student arrays in `Course` and `Main`. |
| Arrays | `Student[] students` inside `Course`; the `Student[]` array processed in `Main`; parallel `double[]` / `int[]` arrays for updates. |
| Classes, objects, constructors | `Student(name, id, major)` and `Course(courseName, instructor, size)`. |
| Encapsulation and data hiding | All fields are `private`; values change only through methods that validate them. |
| Abstraction | Callers use simple methods like `isHonors()` or `courseAverageGPA()` without knowing how they are calculated. |
| Composition | A `Course` owns a `Student[]` array that it creates in its constructor. |
| Static methods | `getTopStudent`, `countHonors`, `totalCredits` in `Main`. |
| Error handling | `IllegalArgumentException` and `IndexOutOfBoundsException` are thrown for invalid data and caught in `Main`. |

---

## B. Class Descriptions

A UML class diagram is in [docs/uml-diagram.md](docs/uml-diagram.md).

### `Student`

**Private fields**

| Field | Type | Meaning |
|-------|------|---------|
| `name` | `String` | Full name |
| `id` | `String` | Student ID |
| `major` | `String` | Academic program |
| `gpa` | `double` | Current GPA (0.0 to 4.0) |
| `credits` | `int` | Total earned credits (never negative) |

The class also has three public constants: `MIN_GPA = 0.0`, `MAX_GPA = 4.0` and
`HONORS_THRESHOLD = 3.5`. They replace "magic numbers" in the code.

**Constructor**

```java
public Student(String name, String id, String major)
```

Sets the name, ID and major through the setters, so they are validated. It sets
`gpa = 0.0` and `credits = 0`.

**Methods**

| Method | Description |
|--------|-------------|
| `getName()`, `getId()`, `getMajor()`, `getGpa()`, `getCredits()` | Return the field values. |
| `setName()`, `setId()`, `setMajor()` | Reject `null` or blank text and trim spaces. |
| `setGpa(double)` | Accepts only values from 0.0 to 4.0. |
| `setCredits(int)` | Rejects negative values. |
| `addCredits(int c)` | Adds `c` credits to the total. `c` must be positive. |
| `updateGPA(double newGPA)` | Replaces the GPA. Uses `setGpa`, so the same range check applies. |
| `isHonors()` | Returns `true` if GPA is at least 3.5. |
| `toString()` | Returns a one-line description, for example `Student[ID=S1001, Name=Aruzhan Bekova, Major=Computer Science, GPA=3.85, Credits=45, Honors=Yes]`. |

If a method gets invalid data it throws an `IllegalArgumentException` and the object
keeps its old values.

### `Course`

**Private fields**

| Field | Type | Meaning |
|-------|------|---------|
| `courseName` | `String` | Name of the course |
| `instructor` | `String` | Instructor name |
| `students` | `Student[]` | Array of enrolled students; empty seats are `null` |

**Constructor**

```java
public Course(String courseName, String instructor, int size)
```

Validates the names, rejects a size of zero or less, and creates a new `Student[size]` array.

**Methods**

| Method | Description |
|--------|-------------|
| `addStudent(Student s, int index)` | Puts a student in the given seat. Throws `IndexOutOfBoundsException` if the index is outside `0..size-1` and `IllegalArgumentException` if the student is `null`. A taken seat is replaced. |
| `courseAverageGPA()` | Average GPA of all enrolled students. Empty seats are skipped. Returns 0.0 if nobody is enrolled. |
| `highestCreditStudent()` | Student with the most credits, or `null` if the course is empty. |
| `toString()` | Course summary: name, instructor, enrolled count, average GPA and every seat. |
| `getCourseName()`, `getInstructor()` and their setters | Read and change the course details (with validation). |
| `getCapacity()`, `getEnrolledCount()` | Number of seats and number of filled seats. |
| `getStudents()` | Returns a **copy** of the array, so outside code cannot change the real roster. |

**Composition relationship**

`Course` and `Student` have a **has-a** relationship: a course *has* students. The
`Course` constructor creates the `Student[]` array, keeps it `private`, and is the only class
that can change it (through `addStudent`). `getStudents()` returns a copy instead of the
real array, so the roster can't be changed from outside. The course uses its students'
public methods (`getGpa()`, `getCredits()`) to calculate statistics, and never touches their
private fields.

### `Main` (driver program)

1. Creates six `Student` objects in an array and prints them (GPA 0.0, 0 credits).
2. Updates their GPAs with `updateGPA` and credits with `addCredits`, then prints them again
   with `toString()`.
3. Creates a `Course`, enrolls all students, prints the course summary, the highest-credit
   student and the average GPA.
4. Tries invalid operations (index 10, `null` student, GPA 4.7, negative credits, empty name,
   course size 0), catches each exception and shows that the student's data did not change.
5. **Part 2:** calls the static methods below on the student array and prints the results.

```java
static Student getTopStudent(Student[] arr); // student with the highest GPA
static int countHonors(Student[] arr);       // number of students with GPA >= 3.5
static int totalCredits(Student[] arr);      // sum of all credits
```

All three methods handle a `null` array and skip `null` elements.

---

## C. Instructions to Compile and Run

Requirements: JDK 8 or newer (`javac` and `java` must be on your PATH).

```bash
git clone https://github.com/Dau27/assignment1-student-management.git
cd assignment1-student-management/src
javac *.java
java Main
```

To keep the compiled `.class` files out of `src`, you can compile into a separate folder
from the project root instead:

```bash
javac -d out src/*.java
java -cp out Main
```

---

## D. Screenshots

**1. Creating students and updating GPAs and credits**

New students start with GPA 0.0 and 0 credits. After `updateGPA` and `addCredits` the values
change, and students with GPA ≥ 3.5 show `Honors=Yes`.

![Creating and updating students](docs/screenshots/01-students.png)

**2. Course enrollment, highest-credit student and average GPA**

![Course summary](docs/screenshots/02-course.png)

**3. Error handling and Part 2 array processing**

Every invalid operation is caught with a clear message, and the student's data stays the same.
Part 2 prints the highest-GPA student, the number of honors students and the total credits.

![Error handling and array processing](docs/screenshots/03-errors-and-part2.png)

---

## E. Reflection

This assignment helped me see how encapsulation works in practice instead of only in theory.
At first, making every field `private` and writing a getter and setter for each one looked
like extra work. When I added validation to the setters and called them from the constructor
and from `updateGPA`, I saw the benefit: there is only one place that decides what a valid GPA
or credit value is, and no other part of the program can skip that check. I also learned how
composition works: `Course` owns its `Student[]` array and only changes it through
`addStudent`, and `getStudents()` returns a copy so the roster can't be changed from outside.
Writing `getTopStudent`, `countHonors` and `totalCredits` gave me practice with loops,
conditions and the "find the maximum" pattern on arrays of objects.

The main challenges were the edge cases. An array of objects can contain `null` elements, so
every loop over the roster has to skip empty seats, otherwise the program throws a
`NullPointerException`. I also had to decide what to do with wrong input: I chose to throw an
exception with a clear message instead of silently ignoring the value, and to catch these
exceptions in `Main` so the program keeps running. Another decision was what
`courseAverageGPA()` should return for an empty course; returning 0.0 avoids dividing by zero.
Overall, OOP made the program easier to understand and change. Each class has one clear job,
its data is protected from invalid changes, and the driver program reads like a description of
what happens instead of a list of low-level operations.

---

## Repository Structure

```
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   │   ├── 01-students.png
│   │   ├── 02-course.png
│   │   └── 03-errors-and-part2.png
│   └── uml-diagram.md
├── README.md
└── .gitignore
```
