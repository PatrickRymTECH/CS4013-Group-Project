package ie.ul.records.service;

import ie.ul.records.model.GradeDefinition;
import ie.ul.records.model.Module;
import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.Programme;
import ie.ul.records.model.ProgrammeModule;
import ie.ul.records.model.ProgrammeYearWeight;
import ie.ul.records.model.QcaResult;
import ie.ul.records.model.QcaTreatment;
import ie.ul.records.model.Registration;
import ie.ul.records.model.Semester;
import ie.ul.records.storage.GradeDefinitionRepository;
import ie.ul.records.storage.ModuleRepository;
import ie.ul.records.storage.ProgrammeRepository;
import ie.ul.records.storage.RegistrationRepository;
import ie.ul.records.storage.ResultRepository;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Calculates semester and cumulative QCA from approved module results.
 *
 * <p>All arithmetic uses {@link BigDecimal}. Intermediate values stay exact and
 * only the final QCA is rounded, once, to 2 decimal places using
 * {@link RoundingMode#HALF_UP}. The arithmetic itself lives in the static
 * {@link #calculate} method, which works on plain lists so it can be tested
 * without any CSV files.</p>
 */
public class QcaService {

    private final ResultRepository results;
    private final ProgrammeRepository programmes;
    private final ModuleRepository modules;
    private final GradeDefinitionRepository grades;
    private final RegistrationRepository registrations;

    /**
     * Creates a QCA service.
     *
     * @param results the result repository
     * @param programmes the programme repository
     * @param modules the module repository
     * @param grades the grade definition repository
     * @param registrations the registration repository
     */
    public QcaService(ResultRepository results,
            ProgrammeRepository programmes,
            ModuleRepository modules,
            GradeDefinitionRepository grades,
            RegistrationRepository registrations) {
        this.results = results;
        this.programmes = programmes;
        this.modules = modules;
        this.grades = grades;
        this.registrations = registrations;
    }

    /**
     * Calculates the QCA for one semester. Never year-weighted.
     *
     * @param studentId the student's ID
     * @param academicYear the academic year, for example {@code 2026/27}
     * @param semester the semester
     * @return the QCA for that semester's approved results
     * @throws IOException if a data file cannot be read
     * @throws IllegalArgumentException if the student's programme cannot be found
     */
    public QcaResult semesterQca(String studentId, String academicYear, Semester semester)
            throws IOException {
        List<ModuleResult> inSemester = new ArrayList<>();
        for (ModuleResult r : results.findApprovedByStudent(studentId)) {
            if (r.getAcademicYear().equals(academicYear) && r.getSemester() == semester) {
                inSemester.add(r);
            }
        }
        if (inSemester.isEmpty()) {
            return notCalculable("No approved results", BigDecimal.ZERO, BigDecimal.ZERO,
                    BigDecimal.ZERO);
        }
        Programme programme = programmeOf(studentId);
        return calculate(inSemester, gradeMap(), moduleMap(),
                programmes.findProgrammeModules(programme.getProgrammeCode()),
                programmes.findYearWeights(programme.getProgrammeCode()), programme, false);
    }

    /**
     * Calculates the cumulative QCA across all approved results, year-weighted
     * when the student's programme uses weighting.
     *
     * @param studentId the student's ID
     * @return the cumulative QCA
     * @throws IOException if a data file cannot be read
     * @throws IllegalArgumentException if the student's programme cannot be found
     */
    public QcaResult cumulativeQca(String studentId) throws IOException {
        List<ModuleResult> approved = results.findApprovedByStudent(studentId);
        Programme programme = programmeOf(studentId);
        return calculate(approved, gradeMap(), moduleMap(),
                programmes.findProgrammeModules(programme.getProgrammeCode()),
                programmes.findYearWeights(programme.getProgrammeCode()), programme, true);
    }

    /**
     * Finds the programme of a student: the programme of their latest approved
     * result, or else of their latest registration.
     *
     * @param studentId the student's ID
     * @return the programme
     * @throws IOException if a data file cannot be read
     * @throws IllegalArgumentException if the student has no results or registration,
     *         or the programme does not exist
     */
    public Programme programmeOf(String studentId) throws IOException {
        String code = null;
        List<ModuleResult> approved = results.findApprovedByStudent(studentId);
        if (!approved.isEmpty()) {
            ModuleResult latest = approved.stream()
                    .max(Comparator.comparing(ModuleResult::getRecordedAt))
                    .orElseThrow();
            code = latest.getProgrammeCode();
        } else {
            Registration latest = null;
            for (Registration r : registrations.findByStudent(studentId)) {
                if (latest == null || r.getAcademicYear().compareTo(latest.getAcademicYear()) > 0) {
                    latest = r;
                }
            }
            if (latest != null) {
                code = latest.getProgrammeCode();
            }
        }
        if (code == null) {
            throw new IllegalArgumentException("No programme found for student " + studentId);
        }
        String programmeCode = code;
        return programmes.findById(programmeCode).orElseThrow(
                () -> new IllegalArgumentException("Programme not found: " + programmeCode));
    }

    /**
     * Keeps only the latest attempt at each module: the highest attempt number,
     * then the latest recorded time (assumption A-03).
     *
     * @param all the results to reduce
     * @return one result per programme and module
     */
    public static List<ModuleResult> latestAttempts(List<ModuleResult> all) {
        Map<String, ModuleResult> latest = new HashMap<>();
        for (ModuleResult r : all) {
            String key = r.getProgrammeCode() + "|" + r.getModuleCode();
            ModuleResult current = latest.get(key);
            if (current == null || isLater(r, current)) {
                latest.put(key, r);
            }
        }
        return new ArrayList<>(latest.values());
    }

    /**
     * Does the QCA arithmetic on lists, so tests need no files.
     *
     * @param all the results to include; unapproved ones are ignored
     * @param gradeByCode the grade definitions keyed by grade code
     * @param moduleByCode the modules keyed by module code
     * @param curriculum the programme's curriculum entries
     * @param weights the programme's year weights
     * @param programme the programme, asked whether to apply year weights
     * @param cumulative true for a cumulative QCA, false for a semester QCA
     * @return the QCA, or a not-calculable result with a note
     */
    public static QcaResult calculate(List<ModuleResult> all,
            Map<String, GradeDefinition> gradeByCode,
            Map<String, Module> moduleByCode,
            List<ProgrammeModule> curriculum,
            List<ProgrammeYearWeight> weights,
            Programme programme,
            boolean cumulative) {
        List<ModuleResult> approved = new ArrayList<>();
        for (ModuleResult r : all) {
            if (r.isApproved()) {
                approved.add(r);
            }
        }
        List<ModuleResult> counted = latestAttempts(approved);
        if (counted.isEmpty()) {
            return notCalculable("No approved results", BigDecimal.ZERO, BigDecimal.ZERO,
                    BigDecimal.ZERO);
        }

        boolean weighted = cumulative && programme.usesYearWeighting();
        BigDecimal qcs = BigDecimal.ZERO;
        BigDecimal attempted = BigDecimal.ZERO;
        BigDecimal nonQuality = BigDecimal.ZERO;

        for (ModuleResult r : counted) {
            GradeDefinition grade = gradeByCode.get(r.getGradeCode());
            Module module = moduleByCode.get(r.getModuleCode());
            if (grade == null) {
                return notCalculable("Unknown grade " + r.getGradeCode(), qcs, attempted, nonQuality);
            }
            if (module == null) {
                return notCalculable("Unknown module " + r.getModuleCode(), qcs, attempted,
                        nonQuality);
            }

            QcaTreatment treatment = grade.getQcaTreatment();
            if (treatment == QcaTreatment.QUALITY) {
                ProgrammeModule entry = findEntry(curriculum, r);
                if (entry != null && entry.getQcaTreatment() == QcaTreatment.NON_QUALITY) {
                    treatment = QcaTreatment.NON_QUALITY;
                }
            }
            if (treatment == QcaTreatment.REVIEW_REQUIRED) {
                return notCalculable("Grade " + r.getGradeCode() + " in " + r.getModuleCode()
                        + " needs manual review", qcs, attempted, nonQuality);
            }

            BigDecimal weight = BigDecimal.ONE;
            if (weighted) {
                weight = findWeight(weights, r);
                if (weight == null) {
                    return notCalculable("No year weight for part " + r.getPart() + " year "
                            + r.getYearOfStudy(), qcs, attempted, nonQuality);
                }
            }

            BigDecimal weightedCredits = new BigDecimal(module.getCredits()).multiply(weight);
            attempted = attempted.add(weightedCredits);
            if (treatment == QcaTreatment.NON_QUALITY) {
                nonQuality = nonQuality.add(weightedCredits);
            } else {
                qcs = qcs.add(grade.getQpv().multiply(weightedCredits));
            }
        }

        BigDecimal qualityHours = attempted.subtract(nonQuality);
        if (qualityHours.compareTo(BigDecimal.ZERO) == 0) {
            return notCalculable("No quality hours", qcs, attempted, nonQuality);
        }
        BigDecimal qca = qcs.divide(qualityHours, 2, RoundingMode.HALF_UP);
        return new QcaResult(qca, qcs, attempted, nonQuality, true, "");
    }

    private static boolean isLater(ModuleResult a, ModuleResult b) {
        if (a.getAttemptNumber() != b.getAttemptNumber()) {
            return a.getAttemptNumber() > b.getAttemptNumber();
        }
        return a.getRecordedAt().isAfter(b.getRecordedAt());
    }

    private static ProgrammeModule findEntry(List<ProgrammeModule> curriculum, ModuleResult r) {
        for (ProgrammeModule pm : curriculum) {
            if (pm.getProgrammeCode().equals(r.getProgrammeCode())
                    && pm.getPart() == r.getPart()
                    && pm.getYearOfStudy() == r.getYearOfStudy()
                    && pm.getModuleCode().equals(r.getModuleCode())) {
                return pm;
            }
        }
        return null;
    }

    private static BigDecimal findWeight(List<ProgrammeYearWeight> weights, ModuleResult r) {
        for (ProgrammeYearWeight w : weights) {
            if (w.getProgrammeCode().equals(r.getProgrammeCode())
                    && w.getPart() == r.getPart()
                    && w.getYearOfStudy() == r.getYearOfStudy()) {
                return w.getQcaWeight();
            }
        }
        return null;
    }

    private static QcaResult notCalculable(String note, BigDecimal qcs, BigDecimal attempted,
            BigDecimal nonQuality) {
        return new QcaResult(null, qcs, attempted, nonQuality, false, note);
    }

    private Map<String, GradeDefinition> gradeMap() throws IOException {
        Map<String, GradeDefinition> map = new HashMap<>();
        for (GradeDefinition g : grades.findAll()) {
            map.put(g.getGradeCode(), g);
        }
        return map;
    }

    private Map<String, Module> moduleMap() throws IOException {
        Map<String, Module> map = new HashMap<>();
        for (Module m : modules.findAll()) {
            map.put(m.getModuleCode(), m);
        }
        return map;
    }
}
