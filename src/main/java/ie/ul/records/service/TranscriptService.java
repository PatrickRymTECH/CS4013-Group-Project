package ie.ul.records.service;

import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.Programme;
import ie.ul.records.model.QcaResult;
import ie.ul.records.model.Student;
import ie.ul.records.model.Transcript;
import ie.ul.records.storage.ResultRepository;
import ie.ul.records.storage.StudentRepository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Builds transcripts from stored approved results and QCA calculations.
 */
public class TranscriptService {

    private final StudentRepository students;
    private final ResultRepository results;
    private final QcaService qcaService;

    /**
     * Creates a transcript service.
     *
     * @param students the student repository
     * @param results the result repository
     * @param qcaService the QCA service
     */
    public TranscriptService(StudentRepository students,
            ResultRepository results,
            QcaService qcaService) {
        this.students = students;
        this.results = results;
        this.qcaService = qcaService;
    }

    /**
     * Builds a student's transcript: approved results sorted by academic year,
     * semester, module and attempt, one QCA per semester, and the cumulative QCA.
     *
     * @param studentId the student's ID
     * @return the transcript
     * @throws IOException if a data file cannot be read
     * @throws IllegalArgumentException if the student does not exist or has no programme
     */
    public Transcript build(String studentId) throws IOException {
        Student student = students.findById(studentId).orElseThrow(
                () -> new IllegalArgumentException("Unknown student: " + studentId));

        List<ModuleResult> sorted = new ArrayList<>(results.findApprovedByStudent(studentId));
        sorted.sort(Comparator.comparing(ModuleResult::getAcademicYear)
                .thenComparing(ModuleResult::getSemester)
                .thenComparing(ModuleResult::getModuleCode)
                .thenComparingInt(ModuleResult::getAttemptNumber));

        Map<String, QcaResult> semesterQcas = new LinkedHashMap<>();
        for (ModuleResult r : sorted) {
            String key = r.getAcademicYear() + " " + r.getSemester();
            if (!semesterQcas.containsKey(key)) {
                semesterQcas.put(key,
                        qcaService.semesterQca(studentId, r.getAcademicYear(), r.getSemester()));
            }
        }

        Programme programme = qcaService.programmeOf(studentId);
        QcaResult cumulative = qcaService.cumulativeQca(studentId);
        return new Transcript(student, programme, sorted, semesterQcas, cumulative);
    }
}
