package ie.ul.records.model;

import java.util.List;

/**
 * Outcome of the minimum-standard check for one student.
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class StandardCheck {

    private final String studentId;
    private final boolean qcaAtLeastMinimum;
    private final boolean allPrescribedCreditsAchieved;
    private final QcaResult qcaResult;
    private final List<String> deficientModules;

    /**
     * Creates a StandardCheck.
     *
     * @param studentId student ID
     * @param qcaAtLeastMinimum whether cumulative QCA is at least 2.00
     * @param allPrescribedCreditsAchieved whether all prescribed credits are achieved
     * @param qcaResult QCA used for the check
     * @param deficientModules codes of deficient modules
     * @throws IllegalArgumentException if any argument is invalid
     */
    public StandardCheck(String studentId,
            boolean qcaAtLeastMinimum,
            boolean allPrescribedCreditsAchieved,
            QcaResult qcaResult,
            List<String> deficientModules) {
        if (studentId == null || studentId.isBlank()) {
            throw new IllegalArgumentException("studentId must not be blank");
        }
        if (qcaResult == null) {
            throw new IllegalArgumentException("qcaResult must not be null");
        }
        if (deficientModules == null) {
            throw new IllegalArgumentException("deficientModules must not be null");
        }
        this.studentId = studentId;
        this.qcaAtLeastMinimum = qcaAtLeastMinimum;
        this.allPrescribedCreditsAchieved = allPrescribedCreditsAchieved;
        this.qcaResult = qcaResult;
        this.deficientModules = List.copyOf(deficientModules);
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
     * Returns the whether cumulative QCA is at least 2.00.
     *
     * @return the whether cumulative QCA is at least 2.00
     */
    public boolean isQcaAtLeastMinimum() {
        return qcaAtLeastMinimum;
    }

    /**
     * Returns the whether all prescribed credits are achieved.
     *
     * @return the whether all prescribed credits are achieved
     */
    public boolean isAllPrescribedCreditsAchieved() {
        return allPrescribedCreditsAchieved;
    }

    /**
     * Returns the QCA used for the check.
     *
     * @return the QCA used for the check
     */
    public QcaResult getQcaResult() {
        return qcaResult;
    }

    /**
     * Returns the codes of deficient modules.
     *
     * @return the codes of deficient modules
     */
    public List<String> getDeficientModules() {
        return deficientModules;
    }

    /**
     * Tells whether the student meets the minimum standard.
     *
     * @return true only if both conditions are true
     */
    public boolean meetsMinimumStandard() {
        return qcaAtLeastMinimum && allPrescribedCreditsAchieved;
    }
}
