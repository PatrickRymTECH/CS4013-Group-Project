package ie.ul.records.model;

/**
 * A student's registration on a programme for an academic year.
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class Registration {

    private final String studentId;
    private final String programmeCode;
    private final String academicYear;
    private final int part;
    private final int yearOfStudy;
    private final RegistrationStatus registrationStatus;

    /**
     * Creates a Registration.
     *
     * @param studentId student ID
     * @param programmeCode programme code
     * @param academicYear academic year, e.g. 2026/27
     * @param part programme part
     * @param yearOfStudy year of study
     * @param registrationStatus registration status
     * @throws IllegalArgumentException if any argument is invalid
     */
    public Registration(String studentId,
            String programmeCode,
            String academicYear,
            int part,
            int yearOfStudy,
            RegistrationStatus registrationStatus) {
        if (studentId == null || studentId.isBlank()
                || programmeCode == null || programmeCode.isBlank()
                || academicYear == null || academicYear.isBlank()) {
            throw new IllegalArgumentException("registration text fields must not be blank");
        }
        if (part < 0) {
            throw new IllegalArgumentException("part must be 0 or more");
        }
        if (yearOfStudy < 1) {
            throw new IllegalArgumentException("yearOfStudy must be 1 or more");
        }
        if (registrationStatus == null) {
            throw new IllegalArgumentException("registrationStatus must not be null");
        }
        this.studentId = studentId;
        this.programmeCode = programmeCode;
        this.academicYear = academicYear;
        this.part = part;
        this.yearOfStudy = yearOfStudy;
        this.registrationStatus = registrationStatus;
    }

    /**
     * Returns the student ID.
     *
     * @return the student ID
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * Returns the programme code.
     *
     * @return the programme code
     */
    public String getProgrammeCode() {
        return programmeCode;
    }

    /**
     * Returns the academic year, e.g. 2026/27.
     *
     * @return the academic year, e.g. 2026/27
     */
    public String getAcademicYear() {
        return academicYear;
    }

    /**
     * Returns the programme part.
     *
     * @return the programme part
     */
    public int getPart() {
        return part;
    }

    /**
     * Returns the year of study.
     *
     * @return the year of study
     */
    public int getYearOfStudy() {
        return yearOfStudy;
    }

    /**
     * Returns the registration status.
     *
     * @return the registration status
     */
    public RegistrationStatus getRegistrationStatus() {
        return registrationStatus;
    }
}
