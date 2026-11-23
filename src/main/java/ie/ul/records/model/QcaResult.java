package ie.ul.records.model;

import java.math.BigDecimal;

/**
 * Result of a QCA calculation, or a not-calculable result with a note.
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class QcaResult {

    private final BigDecimal qca;
    private final BigDecimal qualityCreditScore;
    private final BigDecimal attemptedHours;
    private final BigDecimal nonQualityHours;
    private final boolean calculable;
    private final String note;

    /**
     * Creates a QcaResult.
     *
     * @param qca QCA to 2 decimal places, or null when not calculable
     * @param qualityCreditScore quality credit score (QCS)
     * @param attemptedHours attempted hours
     * @param nonQualityHours non-quality hours
     * @param calculable whether a QCA could be calculated
     * @param note explanation, e.g. why it is not calculable
     * @throws IllegalArgumentException if any argument is invalid
     */
    public QcaResult(BigDecimal qca,
            BigDecimal qualityCreditScore,
            BigDecimal attemptedHours,
            BigDecimal nonQualityHours,
            boolean calculable,
            String note) {
        if (!calculable) {
            this.qca = null;
            this.qualityCreditScore = qualityCreditScore == null ? BigDecimal.ZERO : qualityCreditScore;
            this.attemptedHours = attemptedHours == null ? BigDecimal.ZERO : attemptedHours;
            this.nonQualityHours = nonQualityHours == null ? BigDecimal.ZERO : nonQualityHours;
        } else {
            if (qca == null || qualityCreditScore == null || attemptedHours == null
                    || nonQualityHours == null) {
                throw new IllegalArgumentException("calculable QCA amounts must not be null");
            }
            this.qca = qca;
            this.qualityCreditScore = qualityCreditScore;
            this.attemptedHours = attemptedHours;
            this.nonQualityHours = nonQualityHours;
        }
        this.calculable = calculable;
        this.note = note;
    }

    /**
     * Returns the QCA to 2 decimal places, or null when not calculable.
     *
     * @return the QCA to 2 decimal places, or null when not calculable
     */
    public BigDecimal getQca() {
        return qca;
    }

    /**
     * Returns the quality credit score (QCS).
     *
     * @return the quality credit score (QCS)
     */
    public BigDecimal getQualityCreditScore() {
        return qualityCreditScore;
    }

    /**
     * Returns the attempted hours.
     *
     * @return the attempted hours
     */
    public BigDecimal getAttemptedHours() {
        return attemptedHours;
    }

    /**
     * Returns the non-quality hours.
     *
     * @return the non-quality hours
     */
    public BigDecimal getNonQualityHours() {
        return nonQualityHours;
    }

    /**
     * Returns the whether a QCA could be calculated.
     *
     * @return the whether a QCA could be calculated
     */
    public boolean isCalculable() {
        return calculable;
    }

    /**
     * Returns the explanation, e.g. why it is not calculable.
     *
     * @return the explanation, e.g. why it is not calculable
     */
    public String getNote() {
        return note;
    }

    /**
     * Returns the quality hours: attempted hours minus non-quality hours.
     *
     * @return quality hours
     */
    public BigDecimal getQualityHours() {
        return attemptedHours.subtract(nonQualityHours);
    }
}
