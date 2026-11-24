package ie.ul.records;

import ie.ul.records.model.PostgraduateProgramme;
import ie.ul.records.model.Programme;
import ie.ul.records.model.Student;
import ie.ul.records.model.UndergraduateProgramme;
import ie.ul.records.storage.DepartmentRepository;
import ie.ul.records.storage.GradeDefinitionRepository;
import ie.ul.records.storage.ModuleRepository;
import ie.ul.records.storage.ProgrammeRepository;
import ie.ul.records.storage.RegistrationRepository;
import ie.ul.records.storage.ResultRepository;
import ie.ul.records.storage.StudentRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Optional;

/**
 * Tests the repositories against the sample data in data/. The counts use the real
 * files read-only; the save test works on a temporary copy, so data/ never changes.
 */
public class RepositoryTest {

    private static int failures;

    /**
     * Runs the checks.
     *
     * @return number of failures
     */
    public static int run() {
        failures = 0;
        try {
            sampleDataCounts();
            programmeSubclass();
            studentSaveAndReload();
        } catch (IOException | RuntimeException e) {
            System.out.println("FAIL repository test stopped: " + e.getMessage());
            failures++;
        }
        return failures;
    }

    private static void sampleDataCounts() throws IOException {
        checkCount("students", 3, new StudentRepository().findAll().size());
        checkCount("departments", 1, new DepartmentRepository().findAll().size());
        checkCount("modules", 4, new ModuleRepository().findAll().size());
        checkCount("programmes", 2, new ProgrammeRepository().findAll().size());
        checkCount("registrations", 3, new RegistrationRepository().findAll().size());
        checkCount("results", 5, new ResultRepository().findAll().size());
        checkCount("grades", 23, new GradeDefinitionRepository().findAll().size());
    }

    private static void programmeSubclass() throws IOException {
        Optional<Programme> found = new ProgrammeRepository().findById("TEST-UG1");
        check("TEST-UG1 is found", found.isPresent());
        check("TEST-UG1 is an UndergraduateProgramme",
                found.isPresent() && found.get() instanceof UndergraduateProgramme);

        Optional<Programme> postgraduate = new ProgrammeRepository().findById("TEST-PG1");
        check("TEST-PG1 is found", postgraduate.isPresent());
        check("TEST-PG1 is a PostgraduateProgramme",
                postgraduate.isPresent()
                        && postgraduate.get() instanceof PostgraduateProgramme);
    }

    private static void studentSaveAndReload() throws IOException {
        Path file = Files.createTempFile("test-students", ".csv");
        try {
            Files.copy(Path.of("data", "students.csv"), file,
                    StandardCopyOption.REPLACE_EXISTING);
            StudentRepository repository = new StudentRepository(file);

            repository.save(new Student("99999999", "Mary, \"Mae\"", "Test"));

            Optional<Student> reloaded = new StudentRepository(file).findById("99999999");
            check("saved student can be found again", reloaded.isPresent());
            if (reloaded.isPresent()) {
                Student student = reloaded.get();
                check("saved student keeps the ID", "99999999".equals(student.getStudentId()));
                check("saved student keeps a first name with a comma and quotes",
                        "Mary, \"Mae\"".equals(student.getFirstName()));
                check("saved student keeps the last name", "Test".equals(student.getLastName()));
            }
            checkCount("students after the save", 4, repository.findAll().size());
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void checkCount(String what, int expected, int actual) {
        if (expected == actual) {
            System.out.println("ok   " + expected + " " + what + " load");
        } else {
            System.out.println("FAIL " + what + ": expected " + expected + " but got " + actual);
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
