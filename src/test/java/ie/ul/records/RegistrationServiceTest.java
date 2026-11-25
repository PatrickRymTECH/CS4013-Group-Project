package ie.ul.records;

import ie.ul.records.model.Registration;
import ie.ul.records.model.RegistrationStatus;
import ie.ul.records.service.RegistrationService;
import ie.ul.records.storage.ProgrammeRepository;
import ie.ul.records.storage.RegistrationRepository;
import ie.ul.records.storage.StudentRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

/**
 * Tests {@link RegistrationService} using temporary copies of the CSV files, so
 * the files in data/ are never changed. Needs the repositories to be working.
 */
public class RegistrationServiceTest {

    private static int failures;

    /**
     * Runs the checks.
     *
     * @return number of failures
     */
    public static int run() {
        failures = 0;
        Path temp = null;
        try {
            temp = Files.createTempDirectory("registration-test");
            Path students = copy("students.csv", temp);
            Path programmes = copy("programmes.csv", temp);
            Path registrationFile = copy("registrations.csv", temp);

            RegistrationRepository registrations = new RegistrationRepository(registrationFile);
            RegistrationService service = new RegistrationService(new StudentRepository(students),
                    new ProgrammeRepository(programmes), registrations);
            int before = registrations.findAll().size();

            service.register(new Registration("26000001", "TEST-UG1", "2027/28", 1, 2,
                    RegistrationStatus.ACTIVE));
            check("a valid registration is saved", registrations.findAll().size() == before + 1
                    && registrations.findByStudent("26000001").stream()
                            .anyMatch(r -> r.getAcademicYear().equals("2027/28")));

            expectRejected("an unknown student is rejected", service,
                    new Registration("99999999", "TEST-UG1", "2027/28", 1, 1,
                            RegistrationStatus.ACTIVE));
            expectRejected("an unknown programme is rejected", service,
                    new Registration("26000001", "NO-SUCH", "2027/28", 1, 1,
                            RegistrationStatus.ACTIVE));
            check("rejected registrations were not saved",
                    registrations.findAll().size() == before + 1);
        } catch (Exception e) {
            System.out.println("FAIL registration test stopped: " + e);
            failures++;
        } finally {
            deleteQuietly(temp);
        }
        return failures;
    }

    private static Path copy(String name, Path folder) throws IOException {
        return Files.copy(Path.of("data", name), folder.resolve(name));
    }

    private static void expectRejected(String name, RegistrationService service,
            Registration registration) {
        try {
            service.register(registration);
            check(name, false);
        } catch (IllegalArgumentException e) {
            check(name, true);
        } catch (IOException e) {
            check(name, false);
        }
    }

    private static void deleteQuietly(Path folder) {
        if (folder == null) {
            return;
        }
        try (Stream<Path> paths = Files.walk(folder)) {
            paths.sorted(Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
        } catch (IOException e) {
            System.out.println("note: could not delete " + folder);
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
