package ie.ul.records;

import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.ParticipationType;
import ie.ul.records.model.Semester;
import ie.ul.records.service.GradeService;
import ie.ul.records.service.ResultService;
import ie.ul.records.storage.GradeDefinitionRepository;
import ie.ul.records.storage.ModuleRepository;
import ie.ul.records.storage.ProgrammeRepository;
import ie.ul.records.storage.RegistrationRepository;
import ie.ul.records.storage.ResultRepository;
import ie.ul.records.storage.StudentRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.nio.file.StandardCopyOption;

/** Tests result validation using a temporary copy of results.csv. */
public class ResultServiceTest {

    private static int failures;

    /** Runs the checks and returns the failure count. */
    public static int run() {
        failures = 0;
        Path temporary = null;
        try {
            temporary = Files.createTempFile("cs4013-results-test-", ".csv");
            Files.copy(Path.of("data", "results.csv"), temporary,
                    StandardCopyOption.REPLACE_EXISTING);
            ResultRepository resultRepository = new ResultRepository(temporary);
            ResultService service = new ResultService(new StudentRepository(),
                    new ProgrammeRepository(), new ModuleRepository(),
                    new RegistrationRepository(), resultRepository,
                    new GradeService(new GradeDefinitionRepository()));

            try {
                service.record(result("R-T1", "26000001", "TEST-UG1", "XX1003",
                        Semester.SPRING, 1, 1, 1, ParticipationType.NORMAL, "B1"));
                check("valid result is saved", resultRepository.findById("R-T1").isPresent());
            } catch (Exception e) {
                check("valid result is saved (" + e.getMessage() + ")", false);
            }

            rejects("unknown module", service, result("R-T-UNKNOWN", "26000001", "TEST-UG1",
                    "ZZ0000", Semester.SPRING, 1, 1, 1, ParticipationType.NORMAL, "B1"));
            rejects("student not registered on programme", service, result("R-T-REG", "26000003",
                    "TEST-UG1", "XX1003", Semester.SPRING, 1, 1, 2, ParticipationType.NORMAL, "B1"));
            rejects("duplicate attempt", service, result("R-T2", "26000001", "TEST-UG1",
                    "XX1001", Semester.AUTUMN, 1, 1, 1, ParticipationType.NORMAL, "A1"));
            rejects("duplicate result ID", service, result("R-0001", "26000001", "TEST-UG1",
                    "XX1003", Semester.SPRING, 1, 1, 2, ParticipationType.NORMAL, "B1"));
            rejects("module not in programme curriculum", service, result("R-T-CURR", "26000001",
                    "TEST-UG1", "XX1004", Semester.SPRING, 1, 1, 2, ParticipationType.NORMAL, "B1"));
            rejects("grade invalid for participation type", service, result("R-T-GRADE", "26000001",
                    "TEST-UG1", "XX1003", Semester.SPRING, 1, 1, 2, ParticipationType.PASS_FAIL, "A1"));
        } catch (Exception e) {
            check("test setup and execution (" + e.getMessage() + ")", false);
        } finally {
            if (temporary != null) {
                try {
                    Files.deleteIfExists(temporary);
                } catch (IOException e) {
                    check("temporary results file is deleted", false);
                }
            }
        }
        return failures;
    }

    private static ModuleResult result(String id, String student, String programme, String module,
            Semester semester, int part, int year, int attempt,
            ParticipationType participation, String grade) {
        return new ModuleResult(id, student, programme, module, "2026/27", semester,
                part, year, attempt, participation, grade, null, true, "test-user",
                LocalDateTime.of(2026, 11, 26, 10, 0));
    }

    private static void rejects(String name, ResultService service, ModuleResult result) {
        try {
            service.record(result);
            check(name, false);
        } catch (IllegalArgumentException e) {
            check(name, true);
        } catch (IOException e) {
            check(name + " (I/O error: " + e.getMessage() + ")", false);
        }
    }

    private static void check(String name, boolean passed) {
        System.out.println((passed ? "ok   " : "FAIL ") + name);
        if (!passed) {
            failures++;
        }
    }
}
