import java.util.Locale;

/**
 * Driver program for the Student Management System.
 *
 * Part 1 - creates students, updates their GPAs and credits, enrolls them in a
 *          course and prints the course statistics.
 * Part 2 - processes an array of students with static helper methods.
 * It also shows how invalid data and bad indexes are handled.
 */
public class Main {

    public static void main(String[] args) {
        // ===================== Part 1: Students and Course =====================
        printHeader("PART 1: Creating students");

        Student[] students = {
            new Student("Aruzhan Bekova", "S1001", "Computer Science"),
            new Student("Nursultan Omarov", "S1002", "Mathematics"),
            new Student("Dana Seitkali", "S1003", "Information Systems"),
            new Student("Timur Akhmetov", "S1004", "Software Engineering"),
            new Student("Madina Zhunusova", "S1005", "Data Science"),
            new Student("Alikhan Serikov", "S1006", "Cybersecurity")
        };

        System.out.println("New students start with GPA 0.0 and 0 credits:");
        printStudents(students);

        printHeader("Updating GPAs and credits");
        double[] newGpas = {3.85, 3.20, 3.60, 2.75, 3.95, 3.10};
        int[] earnedCredits = {45, 60, 30, 75, 52, 18};

        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(newGpas[i]);
            students[i].addCredits(earnedCredits[i]);
        }
        // A second semester of credits for one student, to show addCredits accumulates
        students[2].addCredits(15);

        System.out.println("Students after updates:");
        printStudents(students);

        printHeader("Creating course and enrolling students");
        Course course = new Course("Object-Oriented Programming", "Dr. Askar Nurlanov", 6);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        System.out.println(course);

        Student topCredits = course.highestCreditStudent();
        System.out.println();
        System.out.println("Highest-credit student: " + topCredits);
        System.out.printf(Locale.US, "Course average GPA: %.2f%n", course.courseAverageGPA());

        // ===================== Error handling demo =====================
        printHeader("Error handling (invalid data and indexes)");

        try {
            course.addStudent(students[0], 10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught index error:   " + e.getMessage());
        }

        try {
            course.addStudent(null, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid data:  " + e.getMessage());
        }

        try {
            students[1].updateGPA(4.7);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid GPA:   " + e.getMessage());
        }

        try {
            students[1].addCredits(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid input: " + e.getMessage());
        }

        try {
            new Student("", "S9999", "Physics");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid name:  " + e.getMessage());
        }

        try {
            new Course("Empty Course", "Nobody", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid size:  " + e.getMessage());
        }

        System.out.println("State unchanged after errors: " + students[1]);

        // ===================== Part 2: Array processing =====================
        printHeader("PART 2: Student array processing");

        Student top = getTopStudent(students);
        int honors = countHonors(students);
        int total = totalCredits(students);

        System.out.println("Highest GPA student:     " + top);
        System.out.println("Number of honors students (GPA >= " + Student.HONORS_THRESHOLD + "): " + honors);
        System.out.println("Total credits earned:    " + total);

        System.out.println();
        System.out.println("Honors list:");
        for (Student s : students) {
            if (s.isHonors()) {
                System.out.printf(Locale.US, "  - %s (%s), GPA %.2f%n", s.getName(), s.getId(), s.getGpa());
            }
        }
    }

    // ===================== Part 2 static methods =====================

    /**
     * Finds the student with the highest GPA.
     *
     * @param arr array of students (null elements are skipped)
     * @return the top student, or null if the array is null or has no students
     */
    public static Student getTopStudent(Student[] arr) {
        if (arr == null) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /**
     * Counts how many students have honors status (GPA >= 3.5).
     *
     * @param arr array of students (null elements are skipped)
     * @return number of honors students, 0 if the array is null
     */
    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Adds up the credits of all students.
     *
     * @param arr array of students (null elements are skipped)
     * @return sum of credits, 0 if the array is null
     */
    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    // ===================== Output helpers =====================

    private static void printStudents(Student[] arr) {
        for (Student s : arr) {
            System.out.println("  " + s);
        }
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("==================================================================");
        System.out.println(" " + title);
        System.out.println("==================================================================");
    }
}
