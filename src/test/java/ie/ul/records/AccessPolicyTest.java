package ie.ul.records;

import ie.ul.records.model.UserContext;
import ie.ul.records.model.UserRole;
import ie.ul.records.service.AccessPolicy;

/**
 * Tests that each role is allowed or refused exactly as the menu table in
 * docs/HELP.md says.
 */
public class AccessPolicyTest {

    private static int failures;

    /**
     * Runs the checks.
     *
     * @return number of failures
     */
    public static int run() {
        failures = 0;
        AccessPolicy access = new AccessPolicy();
        UserContext student = new UserContext(UserRole.STUDENT, "26000001");
        UserContext faculty = new UserContext(UserRole.FACULTY, "f1");
        UserContext department = new UserContext(UserRole.DEPARTMENT, "d1");
        UserContext admin = new UserContext(UserRole.ADMIN, "a1");

        allowed("admin may add records", () -> access.requireRecordManagement(admin));
        refused("faculty may not add records", () -> access.requireRecordManagement(faculty));

        allowed("department may register students", () -> access.requireRegistration(department));
        refused("student may not register students", () -> access.requireRegistration(student));

        allowed("faculty may enter results", () -> access.requireResultEntry(faculty));
        refused("student may not enter results", () -> access.requireResultEntry(student));

        allowed("student may view own records",
                () -> access.requireStudentRecordAccess(student, "26000001"));
        refused("student may not view another student's records",
                () -> access.requireStudentRecordAccess(student, "26000002"));
        allowed("faculty may view any student's records",
                () -> access.requireStudentRecordAccess(faculty, "26000002"));

        allowed("department may list students below standard",
                () -> access.requireStandardReport(department));
        refused("student may not list students below standard",
                () -> access.requireStandardReport(student));
        return failures;
    }

    private static void allowed(String name, Runnable action) {
        try {
            action.run();
            System.out.println("ok   " + name);
        } catch (SecurityException e) {
            System.out.println("FAIL " + name + ": refused (" + e.getMessage() + ")");
            failures++;
        }
    }

    private static void refused(String name, Runnable action) {
        try {
            action.run();
            System.out.println("FAIL " + name + ": was allowed");
            failures++;
        } catch (SecurityException e) {
            System.out.println("ok   " + name);
        }
    }
}
