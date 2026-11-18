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
 * document it in docs/DESIGN.md. This plain runner can be replaced by JUnit
 * later if the test suite grows; scripts/test.sh runs {@link AllTests}.</p>
 */
public class DataFilesTest {

    private static final Map<String, String> EXPECTED_HEADERS = Map.ofEntries(
            Map.entry("students.csv", "studentId,firstName,lastName"),
            Map.entry("departments.csv", "departmentCode,name"),
            Map.entry("programmes.csv", "programmeCode,title,level,programmeType,awardType,durationYears,departmentCode,progressionRuleSet,awardRuleSet"),
            Map.entry("modules.csv", "moduleCode,title,credits,departmentCode,assessmentType"),
            Map.entry("programme_modules.csv", "programmeCode,part,yearOfStudy,semester,moduleCode,required,componentType,qcaTreatment"),
            Map.entry("programme_year_weights.csv", "programmeCode,part,yearOfStudy,qcaWeight"),
            Map.entry("registrations.csv", "studentId,programmeCode,academicYear,part,yearOfStudy,registrationStatus"),
            Map.entry("grade_scale.csv", "gradeCode,gradeType,qpv,creditsAwarded,compensationAllowed,deficient,qcaTreatment,description"),
            Map.entry("results.csv", "resultId,studentId,programmeCode,moduleCode,academicYear,semester,part,yearOfStudy,attemptNumber,participationType,gradeCode,uncappedGradeCode,approved,recordedBy,recordedAt"),
            Map.entry("progression_reviews.csv", "reviewId,studentId,programmeCode,academicYear,reviewStage,calculatedQca,meetsMinimumStandard,recommendation,boardDecision,boardName,decisionDate,notes"));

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
