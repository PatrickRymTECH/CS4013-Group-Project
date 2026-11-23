package ie.ul.records;

import ie.ul.records.model.GradeDefinition;
import ie.ul.records.model.GradeType;
import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.Module;
import ie.ul.records.model.ParticipationType;
import ie.ul.records.model.PostgraduateProgramme;
import ie.ul.records.model.Programme;
import ie.ul.records.model.QcaResult;
import ie.ul.records.model.QcaTreatment;
import ie.ul.records.model.Semester;
import ie.ul.records.model.StandardCheck;
import ie.ul.records.model.Student;
import ie.ul.records.model.UndergraduateProgramme;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Tests for the model package: constructor validation and the programme hierarchy.
 * Fails until the TODOs in the model classes are done; that is the point.
 */
public class ModelTest {

    private static int failures;

    /**
     * Runs the checks.
     *
     * @return number of failures
     */
    public static int run() {
        failures = 0;

        throwsIae("blank student ID is rejected", () -> new Student(" ", "Alex", "Test"));
        throwsIae("0 credits is rejected", () -> new Module("XX1001", "Prog", 0, "CS", "STANDARD"));
        throwsIae("attempt number 0 is rejected", () -> result(0));
        throwsIae("QUALITY grade with no QPV is rejected",
                () -> new GradeDefinition("A1", GradeType.ACADEMIC, null, true, false, false, QcaTreatment.QUALITY));

        check("undergraduate uses year weighting", programmeUg().usesYearWeighting());
        check("postgraduate does not use year weighting", !programmePg().usesYearWeighting());
        check("undergraduate level name", "Undergraduate".equals(programmeUg().getLevelName()));
        check("postgraduate level name", "Postgraduate".equals(programmePg().getLevelName()));

        QcaResult qca = new QcaResult(new BigDecimal("3.30"), new BigDecimal("39.60"),
                new BigDecimal("12"), BigDecimal.ZERO, true, "");
        check("quality hours = attempted - non-quality",
                new BigDecimal("12").compareTo(qca.getQualityHours()) == 0);

        check("standard not met when QCA is low", !standard(false, true).meetsMinimumStandard());
        check("standard not met when credits missing", !standard(true, false).meetsMinimumStandard());
        check("standard met when both are true", standard(true, true).meetsMinimumStandard());

        return failures;
    }

    private static Programme programmeUg() {
        return new UndergraduateProgramme("TEST-UG1", "BSc Test", 4, "CS");
    }

    private static Programme programmePg() {
        return new PostgraduateProgramme("TEST-PG1", "MSc Test", 1, "CS");
    }

    private static ModuleResult result(int attempt) {
        return new ModuleResult("R-1", "26000001", "TEST-UG1", "XX1001", "2026/27", Semester.AUTUMN,
                1, 1, attempt, ParticipationType.NORMAL, "A2", null, true, "tester",
                LocalDateTime.of(2026, 11, 10, 12, 0));
    }

    private static StandardCheck standard(boolean qcaOk, boolean creditsOk) {
        QcaResult qca = new QcaResult(new BigDecimal("2.00"), BigDecimal.ZERO, BigDecimal.ZERO,
                BigDecimal.ZERO, true, "");
        return new StandardCheck("26000001", qcaOk, creditsOk, qca, List.of());
    }

    private static void throwsIae(String name, Runnable action) {
        try {
            action.run();
            System.out.println("FAIL " + name + ": no exception thrown");
            failures++;
        } catch (IllegalArgumentException e) {
            System.out.println("ok   " + name);
        } catch (RuntimeException e) {
            System.out.println("FAIL " + name + ": wrong exception " + e);
            failures++;
        }
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("ok   " + name);
        } else {
            System.out.println("FAIL " + name);
            failures++;
        }
    }
}
