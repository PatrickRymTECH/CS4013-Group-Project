package ie.ul.records.ui;

import ie.ul.records.model.UserContext;
import ie.ul.records.model.UserRole;

import java.io.IOException;
import java.util.Scanner;

/**
 * Role-selected command line menu. Collects input, calls one service per option and
 * prints the result. It contains no QCA or rule logic, and every permission check goes
 * through {@code AccessPolicy} (never an {@code if} on the role in here).
 *
 * <p>Build order: start-up and menu loop first, then one option at a time as the
 * services appear. Service signatures are in docs/TEAM_AGREEMENT.md and the plan.</p>
 */
public class CommandLineInterface {

    private final Scanner in;
    private UserContext user;

    // TODO add fields for the services and AccessPolicy once they exist, e.g.
    //   private final AccessPolicy access;
    //   private final StudentService studentService;
    //   private final QcaService qcaService; ... and so on

    /**
     * Creates the interface.
     *
     * @param in scanner reading the operator's input
     */
    public CommandLineInterface(Scanner in) {
        this.in = in;
        // TODO construct repositories and services here (or receive them as parameters)
    }

    /**
     * Asks for a role and ID, then runs the menu until the operator exits.
     */
    public void run() {
        user = askUserContext();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = in.nextLine().trim();
            if (choice.equals("0")) {
                running = false;
            } else {
                try {
                    handle(choice);
                } catch (IOException | IllegalArgumentException | SecurityException e) {
                    // The brief: print the message instead of crashing.
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
        System.out.println("Goodbye.");
    }

    /**
     * Asks for the role (repeating until valid) and then the ID.
     *
     * @return the operator's context
     */
    private UserContext askUserContext() {
        UserRole role = null;
        while (role == null) {
            System.out.print("Role (STUDENT, FACULTY, DEPARTMENT, ADMIN): ");
            // TODO read a line, upper-case it, UserRole.valueOf(...); on IllegalArgumentException
            //      print a message and ask again
        }
        System.out.print("ID: ");
        String id = in.nextLine().trim();
        return new UserContext(role, id);
    }

    /** Prints the 12-option menu (see docs/HELP.md). */
    private void printMenu() {
        // TODO copy the menu from Main.printMenu()
    }

    /**
     * Runs one menu option.
     *
     * @param choice the option typed by the operator
     * @throws IOException if a CSV file cannot be read or written
     */
    private void handle(String choice) throws IOException {
        switch (choice) {
            case "1" -> addStudent();
            case "2" -> addProgramme();
            case "3" -> addModule();
            case "4" -> registerStudent();
            case "5" -> recordResult();
            case "6" -> semesterQca();
            case "7" -> cumulativeQca();
            case "8" -> transcript();
            case "9" -> belowStandard();
            case "10" -> findStudent();
            case "11" -> findProgramme();
            case "12" -> findModule();
            default -> System.out.println("Unknown option, please try again.");
        }
    }

    // Each option follows the same shape:
    //   1. AccessPolicy check (throws SecurityException)  2. read inputs
    //   3. call ONE service                               4. print the result
    // For STUDENT use user.getUserId() instead of asking which student.

    private void addStudent() throws IOException {
        // TODO access.requireRecordManagement(user); read id, first, last; studentService.create(...)
    }

    private void addProgramme() throws IOException {
        // TODO requireRecordManagement; read code, title, level (UNDERGRADUATE/POSTGRADUATE), years, department
    }

    private void addModule() throws IOException {
        // TODO requireRecordManagement; read code, title, credits, department, assessment type
    }

    private void registerStudent() throws IOException {
        // TODO requireRegistration; build a Registration; registrationService.register(...)
    }

    private void recordResult() throws IOException {
        // TODO requireResultEntry; build a ModuleResult; resultService.record(...)
    }

    private void semesterQca() throws IOException {
        // TODO requireStudentRecordAccess(user, id); qcaService.semesterQca(id, academicYear, semester); printQca(...)
    }

    private void cumulativeQca() throws IOException {
        // TODO requireStudentRecordAccess; qcaService.cumulativeQca(id); printQca(...)
    }

    private void transcript() throws IOException {
        // TODO requireStudentRecordAccess; transcriptService.build(id); print programme level,
        //      each result by semester, each semester QCA, then cumulative QCA
    }

    private void belowStandard() throws IOException {
        // TODO requireStandardReport; progressionService.studentsBelowStandard(); print each with the reason
    }

    private void findStudent() throws IOException {
        // TODO requireStudentRecordAccess; studentService.find(id) returns an Optional
    }

    private void findProgramme() throws IOException {
        // TODO programmeService.find(code); no role restriction
    }

    private void findModule() throws IOException {
        // TODO moduleService.find(code); no role restriction
    }

    /**
     * Prints a QCA to 2 decimal places, e.g. {@code QCA: 3.30 (QCS 39.60 over 12 credits)}.
     *
     * @param label text shown before the value
     * @param result the QCA result to print
     */
    private void printQca(String label, ie.ul.records.model.QcaResult result) {
        // TODO if not calculable print the note; else print qca, QCS and quality hours
        //      (use setScale(2, RoundingMode.HALF_UP) and toPlainString())
    }
}
