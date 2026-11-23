package ie.ul.records.model;

/**
 * A module in the catalogue.
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class Module {

    private final String moduleCode;
    private final String title;
    private final int credits;
    private final String departmentCode;
    private final String assessmentType;

    /**
     * Creates a Module.
     *
     * @param moduleCode module code
     * @param title module title
     * @param credits credit value
     * @param departmentCode owning department code
     * @param assessmentType assessment type
     * @throws IllegalArgumentException if any argument is invalid
     */
    public Module(String moduleCode,
            String title,
            int credits,
            String departmentCode,
            String assessmentType) {
        if (moduleCode == null || moduleCode.isBlank()
                || title == null || title.isBlank()
                || departmentCode == null || departmentCode.isBlank()
                || assessmentType == null || assessmentType.isBlank()) {
            throw new IllegalArgumentException("module text fields must not be blank");
        }
        if (credits <= 0) {
            throw new IllegalArgumentException("credits must be greater than 0");
        }
        this.moduleCode = moduleCode;
        this.title = title;
        this.credits = credits;
        this.departmentCode = departmentCode;
        this.assessmentType = assessmentType;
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
     * Returns the module title.
     *
     * @return the module title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the credit value.
     *
     * @return the credit value
     */
    public int getCredits() {
        return credits;
    }

    /**
     * Returns the owning department code.
     *
     * @return the owning department code
     */
    public String getDepartmentCode() {
        return departmentCode;
    }

    /**
     * Returns the assessment type.
     *
     * @return the assessment type
     */
    public String getAssessmentType() {
        return assessmentType;
    }
}
