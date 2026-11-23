package ie.ul.records.model;

/**
 * A taught programme. Subclasses decide whether cumulative QCA uses year weights.
 */
public abstract class Programme {

    private final String programmeCode;
    private final String title;
    private final int durationYears;
    private final String departmentCode;

    /**
     * Creates a programme.
     *
     * @param programmeCode programme code
     * @param title programme title
     * @param durationYears duration in years (greater than 0)
     * @param departmentCode owning department code
     * @throws IllegalArgumentException if any argument is invalid
     */
    protected Programme(String programmeCode, String title, int durationYears, String departmentCode) {
        if (programmeCode == null || programmeCode.isBlank()
                || title == null || title.isBlank()
                || departmentCode == null || departmentCode.isBlank()) {
            throw new IllegalArgumentException("programme text fields must not be blank");
        }
        if (durationYears <= 0) {
            throw new IllegalArgumentException("durationYears must be greater than 0");
        }
        this.programmeCode = programmeCode;
        this.title = title;
        this.durationYears = durationYears;
        this.departmentCode = departmentCode;
    }

    /**
     * Tells whether cumulative QCA applies the programme year weights.
     *
     * @return true if year weights apply
     */
    public abstract boolean usesYearWeighting();

    /**
     * Returns the level name shown to users.
     *
     * @return the level name
     */
    public abstract String getLevelName();

    /**
     * Returns the programme code.
     *
     * @return the programme code
     */
    public String getProgrammeCode() {
        return programmeCode;
    }

    /**
     * Returns the title.
     *
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the duration in years.
     *
     * @return the duration in years
     */
    public int getDurationYears() {
        return durationYears;
    }

    /**
     * Returns the owning department code.
     *
     * @return the department code
     */
    public String getDepartmentCode() {
        return departmentCode;
    }
}
