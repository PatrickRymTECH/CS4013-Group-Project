package ie.ul.records.model;

/**
 * A taught postgraduate programme.
 */
public class PostgraduateProgramme extends Programme {

    /**
     * Creates a taught postgraduate programme.
     *
     * @param programmeCode programme code
     * @param title programme title
     * @param durationYears duration in years
     * @param departmentCode owning department code
     * @throws IllegalArgumentException if any argument is invalid
     */
    public PostgraduateProgramme(String programmeCode, String title, int durationYears, String departmentCode) {
        super(programmeCode, title, durationYears, departmentCode);
    }

    /**
     * {@inheritDoc}
     *
     * @return false
     */
    @Override
    public boolean usesYearWeighting() {
        // TODO return the value from DESIGN.md section 2.3
        return true;
    }

    /**
     * {@inheritDoc}
     *
     * @return "Postgraduate"
     */
    @Override
    public String getLevelName() {
        // TODO return the level name from DESIGN.md section 2.3
        return "";
    }
}
