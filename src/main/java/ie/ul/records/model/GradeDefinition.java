package ie.ul.records.model;

import java.math.BigDecimal;

/**
 * Meaning of a grade code from grade_scale.csv.
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class GradeDefinition {

    private final String gradeCode;
    private final GradeType gradeType;
    private final BigDecimal qpv;
    private final boolean creditsAwarded;
    private final boolean compensationAllowed;
    private final boolean deficient;
    private final QcaTreatment qcaTreatment;

    /**
     * Creates a GradeDefinition.
     *
     * @param gradeCode grade code
     * @param gradeType grade type
     * @param qpv quality point value, or null when the grade has none
     * @param creditsAwarded whether credits are awarded
     * @param compensationAllowed whether compensation is allowed
     * @param deficient whether the grade is deficient
     * @param qcaTreatment QCA treatment
     * @throws IllegalArgumentException if any argument is invalid
     */
    public GradeDefinition(String gradeCode,
            GradeType gradeType,
            BigDecimal qpv,
            boolean creditsAwarded,
            boolean compensationAllowed,
            boolean deficient,
            QcaTreatment qcaTreatment) {
        if (gradeCode == null || gradeCode.isBlank()) {
            throw new IllegalArgumentException("gradeCode must not be blank");
        }
        if (gradeType == null || qcaTreatment == null) {
            throw new IllegalArgumentException("gradeType and qcaTreatment must not be null");
        }
        if (qpv != null && qpv.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("qpv must not be negative");
        }
        if (qcaTreatment == QcaTreatment.QUALITY && qpv == null) {
            throw new IllegalArgumentException("QUALITY grade must have a QPV");
        }
        this.gradeCode = gradeCode;
        this.gradeType = gradeType;
        this.qpv = qpv;
        this.creditsAwarded = creditsAwarded;
        this.compensationAllowed = compensationAllowed;
        this.deficient = deficient;
        this.qcaTreatment = qcaTreatment;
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
     * Returns the grade type.
     *
     * @return the grade type
     */
    public GradeType getGradeType() {
        return gradeType;
    }

    /**
     * Returns the quality point value, or null when the grade has none.
     *
     * @return the quality point value, or null when the grade has none
     */
    public BigDecimal getQpv() {
        return qpv;
    }

    /**
     * Returns the whether credits are awarded.
     *
     * @return the whether credits are awarded
     */
    public boolean isCreditsAwarded() {
        return creditsAwarded;
    }

    /**
     * Returns the whether compensation is allowed.
     *
     * @return the whether compensation is allowed
     */
    public boolean isCompensationAllowed() {
        return compensationAllowed;
    }

    /**
     * Returns the whether the grade is deficient.
     *
     * @return the whether the grade is deficient
     */
    public boolean isDeficient() {
        return deficient;
    }

    /**
     * Returns the QCA treatment.
     *
     * @return the QCA treatment
     */
    public QcaTreatment getQcaTreatment() {
        return qcaTreatment;
    }
}
