package ie.ul.records.service;

import ie.ul.records.model.UserContext;
import ie.ul.records.model.UserRole;

/**
 * Every role check in one place, so the command-line interface never decides
 * permissions itself.
 *
 * <p>Each method returns quietly when the action is allowed and throws a
 * {@link SecurityException} when it is not. The CLI calls the right method
 * before each menu option.</p>
 */
public class AccessPolicy {

    /** Creates the policy. It holds no state. */
    public AccessPolicy() {
    }

    /**
     * Allows adding students, programmes and modules (menu options 1 to 3).
     *
     * @param user the person using the system
     * @throws SecurityException unless the role is ADMIN
     */
    public void requireRecordManagement(UserContext user) {
        requireOneOf(user, "Only ADMIN may add students, programmes or modules",
                UserRole.ADMIN);
    }

    /**
     * Allows registering a student on a programme (menu option 4).
     *
     * @param user the person using the system
     * @throws SecurityException unless the role is DEPARTMENT or ADMIN
     */
    public void requireRegistration(UserContext user) {
        requireOneOf(user, "Only DEPARTMENT or ADMIN may register students",
                UserRole.DEPARTMENT, UserRole.ADMIN);
    }

    /**
     * Allows recording a module result (menu option 5).
     *
     * @param user the person using the system
     * @throws SecurityException unless the role is FACULTY or ADMIN
     */
    public void requireResultEntry(UserContext user) {
        requireOneOf(user, "Only FACULTY or ADMIN may enter results",
                UserRole.FACULTY, UserRole.ADMIN);
    }

    /**
     * Allows viewing one student's QCA, transcript or details (menu options 6,
     * 7, 8 and 10). Students may only see their own records; every other role
     * may see any student's.
     *
     * @param user the person using the system
     * @param studentId the student whose records are being requested
     * @throws SecurityException if a student asks for someone else's records
     */
    public void requireStudentRecordAccess(UserContext user, String studentId) {
        boolean isStudent = user.getRole() == UserRole.STUDENT;
        if (isStudent && !user.getUserId().equals(studentId)) {
            throw new SecurityException("Students may only view their own records");
        }
    }

    /**
     * Allows listing the students below the minimum standard (menu option 9).
     *
     * @param user the person using the system
     * @throws SecurityException unless the role is DEPARTMENT or ADMIN
     */
    public void requireStandardReport(UserContext user) {
        requireOneOf(user, "Only DEPARTMENT or ADMIN may list students below the standard",
                UserRole.DEPARTMENT, UserRole.ADMIN);
    }

    /**
     * Throws unless the user's role is one of the allowed roles.
     *
     * @param user the person using the system
     * @param message the message for the exception
     * @param allowed the roles that may continue
     */
    private static void requireOneOf(UserContext user, String message, UserRole... allowed) {
        for (UserRole role : allowed) {
            if (user.getRole() == role) {
                return;
            }
        }
        throw new SecurityException(message);
    }
}
