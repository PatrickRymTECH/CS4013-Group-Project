package ie.ul.records;

import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.QcaResult;
import ie.ul.records.model.Transcript;
import ie.ul.records.service.QcaService;
import ie.ul.records.service.TranscriptService;
import ie.ul.records.storage.GradeDefinitionRepository;
import ie.ul.records.storage.ModuleRepository;
import ie.ul.records.storage.ProgrammeRepository;
import ie.ul.records.storage.RegistrationRepository;
import ie.ul.records.storage.ResultRepository;
import ie.ul.records.storage.StudentRepository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Tests {@link TranscriptService} against the sample data in data/. The data
 * files are only read, never changed. Needs the repositories to be working.
 */
public class TranscriptServiceTest {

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
            QcaService qca = new QcaService(results, new ProgrammeRepository(),
                    new ModuleRepository(), new GradeDefinitionRepository(),
                    new RegistrationRepository());
            TranscriptService service = new TranscriptService(new StudentRepository(), results, qca);

            Transcript transcript = service.build("26000001");
            check("transcript is for student 26000001",
                    transcript.getStudent().getStudentId().equals("26000001"));
            check("programme is TEST-UG1",
                    transcript.getProgramme().getProgrammeCode().equals("TEST-UG1"));
            check("programme level is Undergraduate",
                    transcript.getProgramme().getLevelName().equals("Undergraduate"));

            List<ModuleResult> rows = transcript.getResults();
            check("transcript has 2 results", rows.size() == 2);
            check("results are in module order XX1001, XX1002", rows.size() == 2
                    && rows.get(0).getModuleCode().equals("XX1001")
                    && rows.get(1).getModuleCode().equals("XX1002"));

            check("one semester QCA, keyed 2026/27 AUTUMN",
                    transcript.getSemesterQcas().size() == 1
                            && transcript.getSemesterQcas().containsKey("2026/27 AUTUMN"));
            checkQca("2026/27 AUTUMN semester QCA is 3.30", "3.30",
                    transcript.getSemesterQcas().get("2026/27 AUTUMN"));
            checkQca("cumulative QCA is 3.30", "3.30", transcript.getCumulativeQca());

            Transcript postgraduate = service.build("26000003");
            check("26000003 level is Postgraduate",
                    postgraduate.getProgramme().getLevelName().equals("Postgraduate"));

            try {
                service.build("99999999");
                check("unknown student ID throws", false);
            } catch (IllegalArgumentException e) {
                check("unknown student ID throws", true);
            }
        } catch (Exception e) {
            System.out.println("FAIL transcript test stopped: " + e);
            failures++;
        }
        return failures;
    }

    private static void checkQca(String name, String expected, QcaResult actual) {
        check(name, actual != null && actual.isCalculable()
                && actual.getQca().compareTo(new BigDecimal(expected)) == 0);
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
