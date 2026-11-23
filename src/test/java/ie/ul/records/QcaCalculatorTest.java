package ie.ul.records;

import ie.ul.records.model.GradeDefinition;
import ie.ul.records.model.GradeType;
import ie.ul.records.model.Module;
import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.ParticipationType;
import ie.ul.records.model.PostgraduateProgramme;
import ie.ul.records.model.Programme;
import ie.ul.records.model.ProgrammeModule;
import ie.ul.records.model.ProgrammeYearWeight;
import ie.ul.records.model.QcaResult;
import ie.ul.records.model.QcaTreatment;
import ie.ul.records.model.Semester;
import ie.ul.records.model.UndergraduateProgramme;
import ie.ul.records.service.ProgressionService;
import ie.ul.records.service.QcaService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Tests the QCA arithmetic in {@link QcaService#calculate} with worked examples.
 * No data files are used.
 */
public class QcaCalculatorTest {

    private static final String PROGRAMME = "TEST-UG1";
    private static final LocalDateTime BASE = LocalDateTime.of(2026, 11, 10, 12, 0);

    private static int failures;
    private static final Map<String, GradeDefinition> GRADES = new HashMap<>();
    private static final Map<String, Module> MODULES = new HashMap<>();
    private static final List<ProgrammeYearWeight> WEIGHTS = List.of(
            new ProgrammeYearWeight(PROGRAMME, 2, 1, new BigDecimal("1.0")),
            new ProgrammeYearWeight(PROGRAMME, 2, 2, new BigDecimal("2.0")));

    /**
     * Runs the checks.
     *
     * @return number of failures
     */
    public static int run() {
        failures = 0;
        setUp();
        Programme ug = new UndergraduateProgramme(PROGRAMME, "BSc Test", 4, "CS");
        Programme pg = new PostgraduateProgramme("TEST-PG1", "MSc Test", 1, "CS");

        expect("A2 + B2, 6 credits each", "3.30", semester(ug,
                result("R1", "M6A", 1, 1, 1, "A2", true, 0),
                result("R2", "M6B", 1, 1, 1, "B2", true, 1)));
        expect("C1 + F, 6 credits each", "1.30", semester(ug,
                result("R1", "M6A", 1, 1, 1, "C1", true, 0),
                result("R2", "M6B", 1, 1, 1, "F", true, 1)));
        expect("B1, postgraduate", "3.20", semester(pg,
                result("R1", "M6A", 0, 1, 1, "B1", true, 0)));

        ModuleResult year1 = result("R1", "M36A", 2, 1, 1, "B2", true, 0);
        ModuleResult year2 = result("R2", "M36B", 2, 2, 1, "C2", true, 1);
        expect("36 credits B2 in year 1 and C2 in year 2, undergraduate", "2.60",
                cumulative(ug, year1, year2));
        expect("the same results, postgraduate", "2.70", cumulative(pg, year1, year2));

        expectNotCalculable("no results", semester(ug));
        expectNotCalculable("an unapproved result only", semester(ug,
                result("R1", "M6A", 1, 1, 1, "A1", false, 0)));
        expectNotCalculable("grade I needs review", semester(ug,
                result("R1", "M6A", 1, 1, 1, "I", true, 0)));
        expectNotCalculable("pass/fail grade only has no quality hours", semester(ug,
                result("R1", "M6A", 1, 1, 1, "P", true, 0)));

        expect("D1 alone", "1.60", semester(ug, result("R1", "M6A", 1, 1, 1, "D1", true, 0)));
        expect("NG alone", "0.00", semester(ug, result("R1", "M6A", 1, 1, 1, "NG", true, 0)));
        expect("A2 + P excludes P's credits", "3.60", semester(ug,
                result("R1", "M6A", 1, 1, 1, "A2", true, 0),
                result("R2", "M6B", 1, 1, 1, "P", true, 1)));
        expect("latest attempt counts", "3.60", semester(ug,
                result("R1", "M6A", 1, 1, 1, "F", true, 0),
                result("R2", "M6A", 1, 1, 2, "A2", true, 1)));
        expect("an unapproved later attempt is ignored", "3.60", semester(ug,
                result("R1", "M6A", 1, 1, 1, "A2", true, 0),
                result("R2", "M6A", 1, 1, 2, "F", false, 1)));

        QcaResult rounded = semester(ug, result("R1", "M6A", 1, 1, 1, "T", true, 0));
        expect("raw value 1.995 rounds to 2.00", "2.00", rounded);
        check("2.00 meets the QCA minimum", ProgressionService.meetsQcaMinimum(rounded));
        check("1.60 does not meet the QCA minimum", !ProgressionService.meetsQcaMinimum(
                semester(ug, result("R1", "M6A", 1, 1, 1, "D1", true, 0))));
        check("a not-calculable QCA does not meet the minimum",
                !ProgressionService.meetsQcaMinimum(semester(ug)));

        return failures;
    }

    private static void setUp() {
        GRADES.clear();
        MODULES.clear();
        quality("A1", "4.00");
        quality("A2", "3.60");
        quality("B1", "3.20");
        quality("B2", "3.00");
        quality("C1", "2.60");
        quality("C2", "2.40");
        quality("D1", "1.60");
        quality("F", "0.00");
        quality("NG", "0.00");
        quality("T", "1.995");
        GRADES.put("P", new GradeDefinition("P", GradeType.ACADEMIC, null, true, false, false,
                QcaTreatment.NON_QUALITY));
        GRADES.put("I", new GradeDefinition("I", GradeType.ADMINISTRATIVE, null, false, false,
                true, QcaTreatment.REVIEW_REQUIRED));
        MODULES.put("M6A", new Module("M6A", "Six A", 6, "CS", "STANDARD"));
        MODULES.put("M6B", new Module("M6B", "Six B", 6, "CS", "STANDARD"));
        MODULES.put("M36A", new Module("M36A", "Thirty-six A", 36, "CS", "STANDARD"));
        MODULES.put("M36B", new Module("M36B", "Thirty-six B", 36, "CS", "STANDARD"));
    }

    private static void quality(String code, String qpv) {
        boolean fail = code.equals("F") || code.equals("NG");
        GRADES.put(code, new GradeDefinition(code, GradeType.ACADEMIC, new BigDecimal(qpv),
                !fail, code.equals("D1"), fail, QcaTreatment.QUALITY));
    }

    private static ModuleResult result(String id, String module, int part, int year, int attempt,
            String grade, boolean approved, int minutes) {
        return new ModuleResult(id, "26000001", PROGRAMME, module, "2026/27", Semester.AUTUMN,
                part, year, attempt, ParticipationType.NORMAL, grade, null, approved,
                "tester", BASE.plusMinutes(minutes));
    }

    private static QcaResult semester(Programme programme, ModuleResult... results) {
        return QcaService.calculate(List.of(results), GRADES, MODULES,
                List.<ProgrammeModule>of(), WEIGHTS, programme, false);
    }

    private static QcaResult cumulative(Programme programme, ModuleResult... results) {
        return QcaService.calculate(List.of(results), GRADES, MODULES,
                List.<ProgrammeModule>of(), WEIGHTS, programme, true);
    }

    private static void expect(String name, String expected, QcaResult actual) {
        boolean pass = actual.isCalculable()
                && actual.getQca().compareTo(new BigDecimal(expected)) == 0;
        report(name + " -> " + expected, pass,
                actual.isCalculable() ? "got " + actual.getQca()
                        : "not calculable: " + actual.getNote());
    }

    private static void expectNotCalculable(String name, QcaResult actual) {
        boolean pass = !actual.isCalculable() && actual.getQca() == null;
        report(name + " -> not calculable", pass, "got " + actual.getQca());
    }

    private static void check(String name, boolean condition) {
        report(name, condition, "");
    }

    private static void report(String name, boolean pass, String detail) {
        if (pass) {
            System.out.println("ok   " + name);
        } else {
            System.out.println("FAIL " + name + " " + detail);
            failures++;
        }
    }
}
