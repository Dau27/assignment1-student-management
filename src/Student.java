import java.util.Locale;

/**
 * Represents a single student with personal and academic information.
 *
 * All fields are private (data hiding). Other classes can only read or change
 * a student's state through the public getters, setters and utility methods,
 * which validate every value before it is stored (encapsulation).
 */
public class Student {

    /** Lowest GPA a student can have. */
    public static final double MIN_GPA = 0.0;

    /** Highest GPA a student can have (4.0 scale). */
    public static final double MAX_GPA = 4.0;

    /** Minimum GPA required to be an honors student. */
    public static final double HONORS_THRESHOLD = 3.5;

    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    /**
     * Creates a new student. GPA starts at 0.0 and credits start at 0.
     *
     * @param name  full name of the student
     * @param id    student ID
     * @param major academic program
     * @throws IllegalArgumentException if any argument is null or blank
     */
    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    // ---------- Getters ----------

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    // ---------- Setters (with validation) ----------

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public void setId(String id) {
        this.id = requireText(id, "Student ID");
    }

    public void setMajor(String major) {
        this.major = requireText(major, "Major");
    }

    /**
     * Sets the GPA.
     *
     * @throws IllegalArgumentException if gpa is outside the range 0.0 - 4.0
     */
    public void setGpa(double gpa) {
        if (Double.isNaN(gpa) || gpa < MIN_GPA || gpa > MAX_GPA) {
            throw new IllegalArgumentException(
                    "GPA must be between " + MIN_GPA + " and " + MAX_GPA + ", but was " + gpa);
        }
        this.gpa = gpa;
    }

    /**
     * Sets the total number of earned credits.
     *
     * @throws IllegalArgumentException if credits is negative
     */
    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative, but was " + credits);
        }
        this.credits = credits;
    }

    // ---------- Utility methods ----------

    /**
     * Increases the student's earned credits.
     *
     * @param c number of credits to add (must be positive)
     * @throws IllegalArgumentException if c is zero or negative
     */
    public void addCredits(int c) {
        if (c <= 0) {
            throw new IllegalArgumentException("Credits to add must be positive, but was " + c);
        }
        this.credits += c;
    }

    /**
     * Replaces the student's current GPA with a new value.
     *
     * @param newGPA the new GPA (0.0 - 4.0)
     * @throws IllegalArgumentException if newGPA is out of range
     */
    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    /**
     * @return true if the student's GPA is at least 3.5
     */
    public boolean isHonors() {
        return gpa >= HONORS_THRESHOLD;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Student[ID=%s, Name=%s, Major=%s, GPA=%.2f, Credits=%d, Honors=%s]",
                id, name, major, gpa, credits, isHonors() ? "Yes" : "No");
    }

    /** Checks that a text value is not null or blank and returns it trimmed. */
    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty");
        }
        return value.trim();
    }
}
