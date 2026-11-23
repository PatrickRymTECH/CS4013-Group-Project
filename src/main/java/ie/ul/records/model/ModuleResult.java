package ie.ul.records.model;

import java.time.LocalDateTime;

/**
 * One attempt at one module.
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class ModuleResult {

    private final String resultId;
    private final String studentId;
    private final String programmeCode;
    private final String moduleCode;
    private final String academicYear;
    private final Semester semester;
    private final int part;
    private final int yearOfStudy;
    private final int attemptNumber;
    private final ParticipationType participationType;
    private final String gradeCode;
    private final String uncappedGradeCode;
    private final boolean approved;
    private final String recordedBy;
    private final LocalDateTime recordedAt;

    /**
     * Creates a ModuleResult.
     *
     * @param resultId unique result ID
     * @param studentId student ID
     * @param programmeCode programme code
     * @param moduleCode module code
     * @param academicYear academic year
     * @param semester semester
     * @param part programme part
     * @param yearOfStudy year of study
     * @param attemptNumber attempt number (1 or more)
     * @param participationType participation type
     * @param gradeCode grade code
     * @param uncappedGradeCode uncapped grade code for capped repeats, or null
     * @param approved whether the result is approved
     * @param recordedBy who recorded the result
     * @param recordedAt when the result was recorded
     * @throws IllegalArgumentException if any argument is invalid
     */
    public ModuleResult(String resultId,
            String studentId,
            String programmeCode,
            String moduleCode,
            String academicYear,
            Semester semester,
            int part,
            int yearOfStudy,
            int attemptNumber,
            ParticipationType participationType,
            String gradeCode,
            String uncappedGradeCode,
            boolean approved,
            String recordedBy,
            LocalDateTime recordedAt) {
        if (resultId == null || resultId.isBlank()
                || studentId == null || studentId.isBlank()
                || programmeCode == null || programmeCode.isBlank()
                || moduleCode == null || moduleCode.isBlank()
                || academicYear == null || academicYear.isBlank()
                || gradeCode == null || gradeCode.isBlank()
                || recordedBy == null || recordedBy.isBlank()) {
            throw new IllegalArgumentException("module result text fields must not be blank");
        }
        if (part < 0) {
            throw new IllegalArgumentException("part must be 0 or more");
        }
        if (yearOfStudy < 1) {
            throw new IllegalArgumentException("yearOfStudy must be 1 or more");
        }
        if (attemptNumber < 1) {
            throw new IllegalArgumentException("attemptNumber must be 1 or more");
        }
        if (semester == null || participationType == null || recordedAt == null) {
            throw new IllegalArgumentException("semester, participationType and recordedAt must not be null");
        }
        this.resultId = resultId;
        this.studentId = studentId;
        this.programmeCode = programmeCode;
        this.moduleCode = moduleCode;
        this.academicYear = academicYear;
        this.semester = semester;
        this.part = part;
        this.yearOfStudy = yearOfStudy;
        this.attemptNumber = attemptNumber;
        this.participationType = participationType;
        this.gradeCode = gradeCode;
        this.uncappedGradeCode = uncappedGradeCode == null || uncappedGradeCode.isBlank()
                ? null : uncappedGradeCode;
        this.approved = approved;
        this.recordedBy = recordedBy;
        this.recordedAt = recordedAt;
    }

    /**
     * Returns the unique result ID.
     *
     * @return the unique result ID
     */
    public String getResultId() {
        return resultId;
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
     * Returns the module code.
     *
     * @return the module code
     */
    public String getModuleCode() {
        return moduleCode;
    }

    /**
     * Returns the academic year.
     *
     * @return the academic year
     */
    public String getAcademicYear() {
        return academicYear;
    }

    /**
     * Returns the semester.
     *
     * @return the semester
     */
    public Semester getSemester() {
        return semester;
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
     * Returns the attempt number (1 or more).
     *
     * @return the attempt number (1 or more)
     */
    public int getAttemptNumber() {
        return attemptNumber;
    }

    /**
     * Returns the participation type.
     *
     * @return the participation type
     */
    public ParticipationType getParticipationType() {
        return participationType;
    }

    /**
     * Returns the grade code.
     *
     * @return the grade code
     */
    public String getGradeCode() {
        return gradeCode;
    }

    /**
     * Returns the uncapped grade code for capped repeats, or null.
     *
     * @return the uncapped grade code for capped repeats, or null
     */
    public String getUncappedGradeCode() {
        return uncappedGradeCode;
    }

    /**
     * Returns the whether the result is approved.
     *
     * @return the whether the result is approved
     */
    public boolean isApproved() {
        return approved;
    }

    /**
     * Returns the who recorded the result.
     *
     * @return the who recorded the result
     */
    public String getRecordedBy() {
        return recordedBy;
    }

    /**
     * Returns the when the result was recorded.
     *
     * @return the when the result was recorded
     */
    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }
}
