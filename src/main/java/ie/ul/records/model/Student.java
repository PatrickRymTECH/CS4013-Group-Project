package ie.ul.records.model;

/**
 * A student, identified by student ID.
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class Student {

    private final String studentId;
    private final String firstName;
    private final String lastName;

    /**
     * Creates a Student.
     *
     * @param studentId student ID (a string, never parse as a number)
     * @param firstName first name
     * @param lastName last name
     * @throws IllegalArgumentException if any argument is invalid
     */
    public Student(String studentId,
            String firstName,
            String lastName) {
        if (studentId == null || studentId.isBlank()
                || firstName == null || firstName.isBlank()
                || lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("student text fields must not be blank");
        }
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Returns the student ID (a string, never parse as a number).
     *
     * @return the student ID (a string, never parse as a number)
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * Returns the first name.
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Returns the last name.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }
}
