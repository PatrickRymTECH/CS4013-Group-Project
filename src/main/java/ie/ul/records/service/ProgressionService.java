package ie.ul.records.service;

import ie.ul.records.model.GradeDefinition;
import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.Programme;
import ie.ul.records.model.ProgrammeModule;
import ie.ul.records.model.QcaResult;
import ie.ul.records.model.Registration;
import ie.ul.records.model.Semester;
import ie.ul.records.model.StandardCheck;
import ie.ul.records.storage.GradeDefinitionRepository;
import ie.ul.records.storage.ProgrammeRepository;
import ie.ul.records.storage.RegistrationRepository;
import ie.ul.records.storage.ResultRepository;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * Checks the minimum performance standard: a cumulative QCA of at least 2.00
 * and full credits in every prescribed module due so far. It reports whether the
 * standard is met and why not; it never recommends an outcome.
 */
public class ProgressionService {

    private static final BigDecimal MINIMUM_QCA = new BigDecimal("2.00");

    private final QcaService qcaService;
    private final ResultRepository results;
    private final ProgrammeRepository programmes;
    private final GradeDefinitionRepository grades;
    private final RegistrationRepository registrations;

    /**
     * Creates a progression service.
     *
     * @param qcaService the QCA service
     * @param results the result repository
     * @param programmes the programme repository
     * @param grades the grade definition repository
     * @param registrations the registration repository
     */
    public ProgressionService(QcaService qcaService,
            ResultRepository results,
            ProgrammeRepository programmes,
            GradeDefinitionRepository grades,
            RegistrationRepository registrations) {
        this.qcaService = qcaService;
        this.results = results;
        this.programmes = programmes;
        this.grades = grades;
        this.registrations = registrations;
    }

    /**
     * Checks one student against the minimum standard.
     *
     * <p>A required module is due if it is in a programme part and year where the
     * student has results, in that year's latest semester or earlier (A-14). A due
     * module is deficient if its latest approved attempt does not award credits,
     * or if there is no approved result for it.</p>
     *
     * @param studentId the student's ID
     * @return the result of the check
     * @throws IOException if a data file cannot be read
     * @throws IllegalArgumentException if the student's programme cannot be found
     */
    public StandardCheck check(String studentId) throws IOException {
        QcaResult cumulative = qcaService.cumulativeQca(studentId);
        boolean qcaOk = meetsQcaMinimum(cumulative);

        Programme programme = qcaService.programmeOf(studentId);
        List<ProgrammeModule> curriculum =
                programmes.findProgrammeModules(programme.getProgrammeCode());
        List<ModuleResult> approved = results.findApprovedByStudent(studentId);

        Map<String, Semester> latestSemester = new HashMap<>();
        for (ModuleResult r : approved) {
            String key = r.getPart() + "|" + r.getYearOfStudy();
            Semester current = latestSemester.get(key);
            if (current == null || r.getSemester().compareTo(current) > 0) {
                latestSemester.put(key, r.getSemester());
            }
        }

        Map<String, GradeDefinition> gradeByCode = new HashMap<>();
        for (GradeDefinition g : grades.findAll()) {
            gradeByCode.put(g.getGradeCode(), g);
        }
        Map<String, ModuleResult> latestByModule = new HashMap<>();
        for (ModuleResult r : QcaService.latestAttempts(approved)) {
            latestByModule.put(r.getProgrammeCode() + "|" + r.getModuleCode(), r);
        }

        Set<String> deficient = new TreeSet<>();
        for (ProgrammeModule pm : curriculum) {
            if (!pm.isRequired()) {
                continue;
            }
            Semester latest = latestSemester.get(pm.getPart() + "|" + pm.getYearOfStudy());
            if (latest == null || pm.getSemester().compareTo(latest) > 0) {
                continue;
            }
            ModuleResult result = latestByModule.get(pm.getProgrammeCode() + "|" + pm.getModuleCode());
            GradeDefinition grade = result == null ? null : gradeByCode.get(result.getGradeCode());
            if (grade == null || !grade.isCreditsAwarded()) {
                deficient.add(pm.getModuleCode());
            }
        }

        return new StandardCheck(studentId, qcaOk, deficient.isEmpty(), cumulative,
                new ArrayList<>(deficient));
    }

    /**
     * Tells whether a QCA meets the minimum of 2.00, judged on the rounded value.
     *
     * @param qca the QCA result
     * @return true if the QCA is calculable and at least 2.00
     */
    public static boolean meetsQcaMinimum(QcaResult qca) {
        return qca.isCalculable() && qca.getQca().compareTo(MINIMUM_QCA) >= 0;
    }

    /**
     * Checks every registered student and returns those below the standard.
     *
     * @return the checks of students below the standard, ordered by student ID
     * @throws IOException if a data file cannot be read
     */
    public List<StandardCheck> studentsBelowStandard() throws IOException {
        Set<String> ids = new TreeSet<>();
        for (Registration r : registrations.findAll()) {
            ids.add(r.getStudentId());
        }
        List<StandardCheck> below = new ArrayList<>();
        for (String id : ids) {
            StandardCheck check = check(id);
            if (!check.meetsMinimumStandard()) {
                below.add(check);
            }
        }
        return below;
    }
}
