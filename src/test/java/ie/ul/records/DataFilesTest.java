package ie.ul.records;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * Smoke test: checks every CSV file in data/ exists and has the agreed header.
 *
 * <p>If you change a CSV layout, change the expected header here too, and
 * document it in docs/DESIGN.md. You can swap this plain runner for JUnit
 * later if the team prefers; scripts/test.sh runs {@link AllTests}.</p>
 */
public class DataFilesTest {

    private static final Map<String, String> EXPECTED_HEADERS = Map.of(
            "students.csv", "studentId,firstName,lastName",
            "programmes.csv", "programmeCode,title,level,type,durationYears,department",
            "modules.csv", "moduleCode,title,credits,department",
            "programme_modules.csv", "programmeCode,yearOfStudy,semester,moduleCode,mandatory",
            "registrations.csv", "studentId,programmeCode,academicYear,yearOfStudy",
            "results.csv", "studentId,moduleCode,academicYear,semester,grade",
            "grade_scale.csv", "grade,qpv");

    /**
     * Runs the checks.
     *
     * @return number of failures
     */
    public static int run() {
        int failures = 0;
        for (Map.Entry<String, String> e : EXPECTED_HEADERS.entrySet()) {
            Path file = Path.of("data", e.getKey());
            try {
                List<String> lines = Files.readAllLines(file);
                if (lines.isEmpty() || !lines.get(0).trim().equals(e.getValue())) {
                    System.out.println("FAIL " + file + ": unexpected header");
                    failures++;
                } else {
                    System.out.println("ok   " + file);
                }
            } catch (IOException ex) {
                System.out.println("FAIL " + file + ": " + ex.getMessage());
                failures++;
            }
        }
        return failures;
    }
}
