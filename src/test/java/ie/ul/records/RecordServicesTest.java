package ie.ul.records;

import ie.ul.records.model.Module;
import ie.ul.records.model.PostgraduateProgramme;
import ie.ul.records.model.Student;
import ie.ul.records.service.ModuleService;
import ie.ul.records.service.ProgrammeService;
import ie.ul.records.service.StudentService;
import ie.ul.records.storage.ModuleRepository;
import ie.ul.records.storage.ProgrammeRepository;
import ie.ul.records.storage.StudentRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Tests the student, programme and module services. Each test works on a
 * temporary copy of the data file, so the real files in data/ never change.
 */
public class RecordServicesTest {

    private static int failures;

    /**
     * Runs the checks.
     *
     * @return number of failures
     */
    public static int run() {
        failures = 0;
        try {
            studentService();
            programmeService();
            moduleService();
        } catch (IOException e) {
            System.out.println("FAIL record services: " + e.getMessage());
            failures++;
        }
        return failures;
    }

    private static void studentService() throws IOException {
        Path file = copyOf("students.csv");
        try {
            StudentService service = new StudentService(new StudentRepository(file));
            check("find an existing student", service.find("26000001").isPresent());
            check("find a missing student gives empty", service.find("99999999").isEmpty());
            service.create(new Student("99999999", "Mary", "Test"));
            check("a new student can be found after create", service.find("99999999").isPresent());
            throwsIae("a duplicate student ID is rejected",
                    () -> service.create(new Student("26000001", "Copy", "Test")));
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void programmeService() throws IOException {
        Path file = copyOf("programmes.csv");
        try {
            ProgrammeService service = new ProgrammeService(new ProgrammeRepository(file));
            check("find an existing programme", service.find("TEST-PG1").isPresent());
            service.create(new PostgraduateProgramme("TEST-PG2", "MSc Two", 1, "CS"));
            check("a new programme can be found after create", service.find("TEST-PG2").isPresent());
            throwsIae("a duplicate programme code is rejected",
                    () -> service.create(new PostgraduateProgramme("TEST-PG1", "Copy", 1, "CS")));
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void moduleService() throws IOException {
        Path file = copyOf("modules.csv");
        try {
            ModuleService service = new ModuleService(new ModuleRepository(file));
            check("find an existing module", service.find("XX1001").isPresent());
            service.create(new Module("XX9999", "New Module", 6, "CS", "STANDARD"));
            check("a new module can be found after create", service.find("XX9999").isPresent());
            throwsIae("a duplicate module code is rejected",
                    () -> service.create(new Module("XX1001", "Copy", 6, "CS", "STANDARD")));
        } finally {
            Files.deleteIfExists(file);
        }
    }

    /** Copies a file from data/ to a temporary file and returns its path. */
    private static Path copyOf(String name) throws IOException {
        Path copy = Files.createTempFile("test-" + name, ".csv");
        Files.copy(Path.of("data", name), copy, StandardCopyOption.REPLACE_EXISTING);
        return copy;
    }

    /** An action that may throw IOException, so tests can call create(...). */
    private interface IoAction {
        void run() throws IOException;
    }

    private static void throwsIae(String name, IoAction action) {
        try {
            action.run();
            System.out.println("FAIL " + name + ": no exception thrown");
            failures++;
        } catch (IllegalArgumentException e) {
            System.out.println("ok   " + name);
        } catch (IOException e) {
            System.out.println("FAIL " + name + ": " + e.getMessage());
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
