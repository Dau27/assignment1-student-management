import java.util.Arrays;
import java.util.Locale;

/**
 * Represents a course taught by an instructor with a fixed number of seats.
 *
 * Composition: a Course "has" an array of Student objects. The array is private,
 * created by the course itself, and can only be changed through addStudent(),
 * so outside code cannot break the course's internal state.
 */
public class Course {

    private String courseName;
    private String instructor;
    private Student[] students;

    /**
     * Creates a course with an empty roster.
     *
     * @param courseName name of the course
     * @param instructor instructor name
     * @param size       number of seats (length of the student array)
     * @throws IllegalArgumentException if a name is blank or size is not positive
     */
    public Course(String courseName, String instructor, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive, but was " + size);
        }
        setCourseName(courseName);
        setInstructor(instructor);
        this.students = new Student[size];
    }

    // ---------- Getters and setters ----------

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = requireText(courseName, "Course name");
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = requireText(instructor, "Instructor");
    }

    /** @return total number of seats in the course */
    public int getCapacity() {
        return students.length;
    }

    /** @return a copy of the roster, so callers cannot modify the internal array */
    public Student[] getStudents() {
        return Arrays.copyOf(students, students.length);
    }

    /** @return number of seats that currently hold a student */
    public int getEnrolledCount() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }

    // ---------- Required methods ----------

    /**
     * Puts a student into the given seat of the roster.
     * If the seat is already taken, the previous student is replaced.
     *
     * @param s     the student to add
     * @param index seat position, from 0 to size - 1
     * @throws IllegalArgumentException  if s is null
     * @throws IndexOutOfBoundsException if index is outside the array
     */
    public void addStudent(Student s, int index) {
        if (s == null) {
            throw new IllegalArgumentException("Cannot add a null student");
        }
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " is out of range; valid range is 0 to " + (students.length - 1));
        }
        students[index] = s;
    }

    /**
     * @return average GPA of all enrolled students, or 0.0 if no one is enrolled
     */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /**
     * @return the enrolled student with the most credits, or null if no one is enrolled
     *         (if several students tie, the first one in the roster is returned)
     */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "Course: %s | Instructor: %s | Enrolled: %d/%d | Average GPA: %.2f",
                courseName, instructor, getEnrolledCount(), students.length, courseAverageGPA()));
        for (int i = 0; i < students.length; i++) {
            sb.append(System.lineSeparator());
            sb.append("  [").append(i).append("] ");
            sb.append(students[i] == null ? "(empty seat)" : students[i].toString());
        }
        return sb.toString();
    }

    /** Checks that a text value is not null or blank and returns it trimmed. */
    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty");
        }
        return value.trim();
    }
}
