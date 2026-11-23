package ie.ul.records.model;

/**
 * One module's place in a programme: part, year, semester, required flag and QCA treatment.
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class ProgrammeModule {

    private final String programmeCode;
    private final int part;
    private final int yearOfStudy;
    private final Semester semester;
    private final String moduleCode;
    private final boolean required;
    private final String componentType;
    private final QcaTreatment qcaTreatment;

    /**
     * Creates a ProgrammeModule.
     *
     * @param programmeCode programme code
     * @param part programme part (0 when the programme has no parts)
     * @param yearOfStudy year of study
     * @param semester semester
     * @param moduleCode module code
     * @param required whether the module is required
     * @param componentType component type (NORMAL, DISSERTATION or PROJECT; descriptive only)
     * @param qcaTreatment QCA treatment for this module
     * @throws IllegalArgumentException if any argument is invalid
     */
    public ProgrammeModule(String programmeCode,
            int part,
            int yearOfStudy,
            Semester semester,
            String moduleCode,
            boolean required,
            String componentType,
            QcaTreatment qcaTreatment) {
        if (programmeCode == null || programmeCode.isBlank()
                || moduleCode == null || moduleCode.isBlank()
                || componentType == null || componentType.isBlank()) {
            throw new IllegalArgumentException("programme module text fields must not be blank");
        }
        if (part < 0) {
            throw new IllegalArgumentException("part must be 0 or more");
        }
        if (yearOfStudy < 1) {
            throw new IllegalArgumentException("yearOfStudy must be 1 or more");
        }
        if (semester == null || qcaTreatment == null) {
            throw new IllegalArgumentException("semester and qcaTreatment must not be null");
        }
        this.programmeCode = programmeCode;
        this.part = part;
        this.yearOfStudy = yearOfStudy;
        this.semester = semester;
        this.moduleCode = moduleCode;
        this.required = required;
        this.componentType = componentType;
        this.qcaTreatment = qcaTreatment;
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
     * Returns the programme part (0 when the programme has no parts).
     *
     * @return the programme part (0 when the programme has no parts)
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
     * Returns the semester.
     *
     * @return the semester
     */
    public Semester getSemester() {
        return semester;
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
     * Returns the whether the module is required.
     *
     * @return the whether the module is required
     */
    public boolean isRequired() {
        return required;
    }

    /**
     * Returns the component type (NORMAL, DISSERTATION or PROJECT; descriptive only).
     *
     * @return the component type (NORMAL, DISSERTATION or PROJECT; descriptive only)
     */
    public String getComponentType() {
        return componentType;
    }

    /**
     * Returns the QCA treatment for this module.
     *
     * @return the QCA treatment for this module
     */
    public QcaTreatment getQcaTreatment() {
        return qcaTreatment;
    }
}
