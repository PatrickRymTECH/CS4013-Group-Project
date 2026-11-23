package ie.ul.records.model;

/**
 * An undergraduate programme.
 */
public class UndergraduateProgramme extends Programme {

    /**
     * Creates an undergraduate programme.
     *
     * @param programmeCode programme code
     * @param title programme title
     * @param durationYears duration in years
     * @param departmentCode owning department code
     * @throws IllegalArgumentException if any argument is invalid
     */
    public UndergraduateProgramme(String programmeCode, String title, int durationYears, String departmentCode) {
        super(programmeCode, title, durationYears, departmentCode);
    }

    /**
     * {@inheritDoc}
     *
     * @return true
     */
    @Override
    public boolean usesYearWeighting() {
        return true;
    }

    /**
     * {@inheritDoc}
     *
     * @return "Undergraduate"
     */
    @Override
    public String getLevelName() {
        return "Undergraduate";
    }
}
