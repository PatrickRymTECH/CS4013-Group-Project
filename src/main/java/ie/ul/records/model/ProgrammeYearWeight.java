package ie.ul.records.model;

import java.math.BigDecimal;

/**
 * The QCA weight for one programme part and year.
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class ProgrammeYearWeight {

    private final String programmeCode;
    private final int part;
    private final int yearOfStudy;
    private final BigDecimal qcaWeight;

    /**
     * Creates a ProgrammeYearWeight.
     *
     * @param programmeCode programme code
     * @param part programme part
     * @param yearOfStudy year of study
     * @param qcaWeight positive QCA weight
     * @throws IllegalArgumentException if any argument is invalid
     */
    public ProgrammeYearWeight(String programmeCode,
            int part,
            int yearOfStudy,
            BigDecimal qcaWeight) {
        if (programmeCode == null || programmeCode.isBlank()) {
            throw new IllegalArgumentException("programmeCode must not be blank");
        }
        if (part < 0) {
            throw new IllegalArgumentException("part must be 0 or more");
        }
        if (yearOfStudy < 1) {
            throw new IllegalArgumentException("yearOfStudy must be 1 or more");
        }
        if (qcaWeight == null || qcaWeight.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("qcaWeight must be greater than 0");
        }
        this.programmeCode = programmeCode;
        this.part = part;
        this.yearOfStudy = yearOfStudy;
        this.qcaWeight = qcaWeight;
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
     * Returns the positive QCA weight.
     *
     * @return the positive QCA weight
     */
    public BigDecimal getQcaWeight() {
        return qcaWeight;
    }
}
