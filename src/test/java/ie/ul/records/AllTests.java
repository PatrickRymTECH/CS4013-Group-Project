package ie.ul.records;

/**
 * Runs every test class and exits with a non-zero status if anything fails, so
 * the GitHub Actions workflow goes red. Add your own test classes here.
 */
public class AllTests {

    /**
     * Runs all tests.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        int failures = 0;
        failures += DataFilesTest.run();
        failures += ModelTest.run();
        failures += QcaCalculatorTest.run();
        failures += MinimumStandardTest.run();
        failures += AccessPolicyTest.run();
        failures += RecordServicesTest.run();
        failures += CsvParserTest.run();
        failures += RepositoryTest.run();
        failures += TranscriptServiceTest.run();
        failures += RegistrationServiceTest.run();
        failures += GradeServiceTest.run();
        failures += ResultServiceTest.run();

        if (failures > 0) {
            System.out.println(failures + " test(s) failed.");
            System.exit(1);
        }
        System.out.println("All tests passed.");
    }
}
