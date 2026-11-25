package ie.ul.records;

import ie.ul.records.model.ParticipationType;
import ie.ul.records.service.GradeService;
import ie.ul.records.storage.GradeDefinitionRepository;

import java.io.IOException;

/** Tests participation-type restrictions against the real grade scale. */
public class GradeServiceTest {

    private static int failures;

    /** Runs the checks and returns the failure count. */
    public static int run() {
        failures = 0;
        GradeService service = new GradeService(new GradeDefinitionRepository());

        allowed("NORMAL accepts A2", service, ParticipationType.NORMAL, "A2");
        allowed("PASS_FAIL accepts P", service, ParticipationType.PASS_FAIL, "P");
        allowed("PASS_FAIL accepts N", service, ParticipationType.PASS_FAIL, "N");
        allowed("AUDIT accepts G", service, ParticipationType.AUDIT, "G");
        allowed("AUDIT accepts NG", service, ParticipationType.AUDIT, "NG");
        allowed("REPEAT_CAPPED accepts C3", service, ParticipationType.REPEAT_CAPPED, "C3");
        rejected("PASS_FAIL rejects F", service, ParticipationType.PASS_FAIL, "F");
        rejected("AUDIT rejects A1", service, ParticipationType.AUDIT, "A1");
        rejected("NORMAL rejects G", service, ParticipationType.NORMAL, "G");
        rejected("REPEAT_UNCAPPED rejects administrative I", service,
                ParticipationType.REPEAT_UNCAPPED, "I");
        rejected("unknown grade code is rejected", service, ParticipationType.NORMAL, "ZZ");
        return failures;
    }

    private static void allowed(String name, GradeService service, ParticipationType type, String code) {
        try {
            service.validate(type, code);
            check(name, true);
        } catch (Exception e) {
            check(name + " (" + e.getMessage() + ")", false);
        }
    }

    private static void rejected(String name, GradeService service, ParticipationType type, String code) {
        try {
            service.validate(type, code);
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
