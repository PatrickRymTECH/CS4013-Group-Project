package ie.ul.records;

import ie.ul.records.model.QcaResult;
import ie.ul.records.model.Semester;
import ie.ul.records.model.StandardCheck;
import ie.ul.records.service.ProgressionService;
import ie.ul.records.service.QcaService;
import ie.ul.records.storage.GradeDefinitionRepository;
import ie.ul.records.storage.ModuleRepository;
import ie.ul.records.storage.ProgrammeRepository;
import ie.ul.records.storage.RegistrationRepository;
import ie.ul.records.storage.ResultRepository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Tests the minimum standard check and semester QCA against the sample data in data/.
 * Needs the repositories to be working.
 */
public class MinimumStandardTest {

    private static int failures;

    /**
     * Runs the checks.
     *
     * @return number of failures
     */
    public static int run() {
        failures = 0;
        try {
            ResultRepository results = new ResultRepository();
            ProgrammeRepository programmes = new ProgrammeRepository();
            GradeDefinitionRepository grades = new GradeDefinitionRepository();
            RegistrationRepository registrations = new RegistrationRepository();
            QcaService qca = new QcaService(results, programmes, new ModuleRepository(), grades,
                    registrations);
            ProgressionService progression = new ProgressionService(qca, results, programmes,
                    grades, registrations);

            StandardCheck first = progression.check("26000001");
            check("26000001 meets the standard", first.meetsMinimumStandard());
            checkQca("26000001 QCA", "3.30", first.getQcaResult());

            StandardCheck second = progression.check("26000002");
            check("26000002 is below the standard", !second.meetsMinimumStandard());
            checkQca("26000002 QCA", "1.30", second.getQcaResult());
            check("26000002 deficient module is XX1002",
                    second.getDeficientModules().equals(List.of("XX1002")));

            StandardCheck third = progression.check("26000003");
            check("26000003 meets the standard", third.meetsMinimumStandard());
            checkQca("26000003 QCA", "3.20", third.getQcaResult());

            List<StandardCheck> below = progression.studentsBelowStandard();
            check("only 26000002 is below the standard",
                    below.size() == 1 && below.get(0).getStudentId().equals("26000002"));

            checkQca("26000001 semester QCA 2026/27 AUTUMN", "3.30",
                    qca.semesterQca("26000001", "2026/27", Semester.AUTUMN));
        } catch (Exception | StackOverflowError e) {
            System.out.println("FAIL minimum standard test stopped: " + e);
            failures++;
        }
        return failures;
    }

    private static void checkQca(String name, String expected, QcaResult actual) {
        check(name + " is " + expected,
                actual.isCalculable() && actual.getQca().compareTo(new BigDecimal(expected)) == 0);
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
