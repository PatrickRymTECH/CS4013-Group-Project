package ie.ul.records.model;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;

/**
 * A student's transcript, built from stored records.
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class Transcript {

    private final Student student;
    private final Programme programme;
    private final List<ModuleResult> results;
    private final Map<String, QcaResult> semesterQcas;
    private final QcaResult cumulativeQca;

    /**
     * Creates a Transcript.
     *
     * @param student the student
     * @param programme the student's programme
     * @param results approved results, sorted
     * @param semesterQcas semester QCAs in insertion order (LinkedHashMap), keyed like "2026/27 AUTUMN"
     * @param cumulativeQca cumulative QCA
     * @throws IllegalArgumentException if any argument is invalid
     */
    public Transcript(Student student,
            Programme programme,
            List<ModuleResult> results,
            Map<String, QcaResult> semesterQcas,
            QcaResult cumulativeQca) {
        if (student == null || programme == null || results == null
                || semesterQcas == null || cumulativeQca == null) {
            throw new IllegalArgumentException("transcript arguments must not be null");
        }
        this.student = student;
        this.programme = programme;
        this.results = List.copyOf(results);
        this.semesterQcas = Collections.unmodifiableMap(new LinkedHashMap<>(semesterQcas));
        this.cumulativeQca = cumulativeQca;
    }

    /**
     * Returns the the student.
     *
     * @return the the student
     */
    public Student getStudent() {
        return student;
    }

    /**
     * Returns the the student's programme.
     *
     * @return the the student's programme
     */
    public Programme getProgramme() {
        return programme;
    }

    /**
     * Returns the approved results, sorted.
     *
     * @return the approved results, sorted
     */
    public List<ModuleResult> getResults() {
        return results;
    }

    /**
     * Returns the semester QCAs in insertion order (LinkedHashMap), keyed like "2026/27 AUTUMN".
     *
     * @return the semester QCAs in insertion order (LinkedHashMap), keyed like "2026/27 AUTUMN"
     */
    public Map<String, QcaResult> getSemesterQcas() {
        return semesterQcas;
    }

    /**
     * Returns the cumulative QCA.
     *
     * @return the cumulative QCA
     */
    public QcaResult getCumulativeQca() {
        return cumulativeQca;
    }
}
