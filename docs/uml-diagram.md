# UML Class Diagram

```mermaid
classDiagram
    direction LR

    class Student {
        +double MIN_GPA$
        +double MAX_GPA$
        +double HONORS_THRESHOLD$
        -String name
        -String id
        -String major
        -double gpa
        -int credits
        +Student(String name, String id, String major)
        +getName() String
        +getId() String
        +getMajor() String
        +getGpa() double
        +getCredits() int
        +setName(String name) void
        +setId(String id) void
        +setMajor(String major) void
        +setGpa(double gpa) void
        +setCredits(int credits) void
        +addCredits(int c) void
        +updateGPA(double newGPA) void
        +isHonors() boolean
        +toString() String
    }

    class Course {
        -String courseName
        -String instructor
        -Student[] students
        +Course(String courseName, String instructor, int size)
        +getCourseName() String
        +setCourseName(String courseName) void
        +getInstructor() String
        +setInstructor(String instructor) void
        +getCapacity() int
        +getStudents() Student[]
        +getEnrolledCount() int
        +addStudent(Student s, int index) void
        +courseAverageGPA() double
        +highestCreditStudent() Student
        +toString() String
    }

    class Main {
        +main(String[] args)$ void
        +getTopStudent(Student[] arr)$ Student
        +countHonors(Student[] arr)$ int
        +totalCredits(Student[] arr)$ int
    }

    Course "1" *-- "0..size" Student : students[]
    Main ..> Course : creates
    Main ..> Student : creates
```

- `-` private, `+` public, `$` static.
- The filled diamond shows that a `Course` is composed of an array of `Student` objects.
