package ie.ul.records.ui;

import ie.ul.records.model.Module;
import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.ParticipationType;
import ie.ul.records.model.PostgraduateProgramme;
import ie.ul.records.model.Programme;
import ie.ul.records.model.QcaResult;
import ie.ul.records.model.Registration;
import ie.ul.records.model.RegistrationStatus;
import ie.ul.records.model.Semester;
import ie.ul.records.model.StandardCheck;
import ie.ul.records.model.Student;
import ie.ul.records.model.Transcript;
import ie.ul.records.model.UndergraduateProgramme;
import ie.ul.records.model.UserContext;
import ie.ul.records.model.UserRole;

import ie.ul.records.service.AccessPolicy;
import ie.ul.records.service.GradeService;
import ie.ul.records.service.ModuleService;
import ie.ul.records.service.ProgrammeService;
import ie.ul.records.service.ProgressionService;
import ie.ul.records.service.QcaService;
import ie.ul.records.service.RegistrationService;
import ie.ul.records.service.ResultService;
import ie.ul.records.service.StudentService;
import ie.ul.records.service.TranscriptService;

import ie.ul.records.storage.GradeDefinitionRepository;
import ie.ul.records.storage.ModuleRepository;
import ie.ul.records.storage.ProgrammeRepository;
import ie.ul.records.storage.RegistrationRepository;
import ie.ul.records.storage.ResultRepository;
import ie.ul.records.storage.StudentRepository;

import java.io.IOException;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;
import java.util.UUID;

/**
 * The command-line interface for the UL Student Records System.
 *
 * <p>Asks for a role and ID, then shows a 12-option menu. Each option checks
 * permission through {@link AccessPolicy}, reads its inputs, calls one service
 * and prints the result; this class holds no QCA or rule logic. Errors from any
 * option are caught once, in {@link #run()}, and printed instead of crashing.</p>
 */
public final class CommandLineInterface {

    private final Scanner in;
    private UserContext user;

    private final AccessPolicy access;
    private final StudentService studentService;
    private final ProgrammeService programmeService;
    private final ModuleService moduleService;
    private final RegistrationService registrationService;
    private final ResultService resultService;
    private final QcaService qcaService;
    private final TranscriptService transcriptService;
    private final ProgressionService progressionService;

    /**
     * Creates the command-line interface and its services.
     *
     * @param in scanner used to read user input
     */
    public CommandLineInterface(Scanner in) {
        this.in = in;

        // Create each repository once so that services share the same data.
        StudentRepository students = new StudentRepository();
        ProgrammeRepository programmes = new ProgrammeRepository();
        ModuleRepository modules = new ModuleRepository();
        RegistrationRepository registrations = new RegistrationRepository();
        ResultRepository results = new ResultRepository();
        GradeDefinitionRepository grades = new GradeDefinitionRepository();

        access = new AccessPolicy();

        qcaService = new QcaService(
                results, programmes, modules, grades, registrations);

        transcriptService = new TranscriptService(
                students, results, qcaService);

        progressionService = new ProgressionService(
                qcaService, results, programmes, grades, registrations);

        studentService = new StudentService(students);
        programmeService = new ProgrammeService(programmes);
        moduleService = new ModuleService(modules);

        registrationService = new RegistrationService(
                students, programmes, registrations);

        resultService = new ResultService(
                students, programmes, modules, registrations, results,
                new GradeService(grades));
    }

    /**
     * Starts the CLI and repeatedly displays the menu until the user exits.
     */
    public void run() {
        try {
            askUserContext();

            boolean running = true;
            while (running) {
                printMenu();

                String choiceText = in.nextLine().trim();
                int choice;

                try {
                    choice = Integer.parseInt(choiceText);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a menu number.");
                    continue;
                }

                if (choice == 0) {
                    running = false;
                } else {
                    try {
                        handle(choice);
                    } catch (IOException | IllegalArgumentException
                             | SecurityException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
            }

            System.out.println("Goodbye.");
        } catch (NoSuchElementException e) {
            System.out.println("Input ended.");
        }
    }

    /**
     * Dispatches a menu selection to its corresponding option.
     *
     * @param choice selected menu number
     * @throws IOException if a repository operation fails
     */
    private void handle(int choice) throws IOException {
        switch (choice) {
            case 1 -> addStudent();
            case 2 -> addProgramme();
            case 3 -> addModule();
            case 4 -> registerStudent();
            case 5 -> recordModuleResult();
            case 6 -> showSemesterQca();
            case 7 -> showOverallQca();
            case 8 -> showTranscript();
            case 9 -> showStudentsBelowStandard();
            case 10 -> findStudent();
            case 11 -> findProgramme();
            case 12 -> findModule();
            default -> System.out.println("Invalid option. Choose 0-12.");
        }
    }

    /**
     * Prompts for a valid user role and user identifier.
     */
    private void askUserContext() {
        UserRole role = null;

        while (role == null) {
            System.out.print("Enter role (STUDENT, FACULTY, DEPARTMENT, ADMIN): ");
            String typed = in.nextLine().trim();

            try {
                role = UserRole.valueOf(typed.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Not a role: " + typed.toUpperCase());
            }
        }

        System.out.print("Enter your user ID: ");
        String userId = in.nextLine().trim();

        user = new UserContext(role, userId);
    }

    /**
     * Displays the available menu options.
     */
    private void printMenu() {
        System.out.println();
        System.out.println("=== UL Student Records System (" + user.getRole() + ") ===");
        System.out.println("1. Add student");
        System.out.println("2. Add programme");
        System.out.println("3. Add module");
        System.out.println("4. Register student");
        System.out.println("5. Record module result");
        System.out.println("6. View semester QCA");
        System.out.println("7. View overall QCA");
        System.out.println("8. View student transcript");
        System.out.println("9. Students below minimum standard");
        System.out.println("10. Find student");
        System.out.println("11. Find programme");
        System.out.println("12. Find module");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    /**
     * Prompts for a text value.
     *
     * @param label prompt label
     * @return trimmed input
     */
    private String ask(String label) {
        System.out.print(label + ": ");
        return in.nextLine().trim();
    }

    /**
     * Prompts for and parses a whole number.
     *
     * @param label prompt label
     * @return parsed integer
     */
    private int askInt(String label) {
        String text = ask(label);

        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    label + " must be a whole number: " + text);
        }
    }

    /**
     * Gets the student ID, using the logged-in ID for student users.
     *
     * @return student identifier
     */
    private String askStudentId() {
        if (user.getRole() == UserRole.STUDENT) {
            return user.getUserId();
        }

        return ask("Student ID");
    }

    /**
     * Prints a QCA result and its associated credit information.
     *
     * @param label description of the QCA being displayed
     * @param result QCA result to display
     */
    private void printQca(String label, QcaResult result) {
        if (!result.isCalculable()) {
            System.out.println(label + ": not calculable ("
                    + result.getNote() + ")");
            return;
        }

        String output = label + ": " + result.getQca().toPlainString()
                + " (QCS "
                + result.getQualityCreditScore()
                        .setScale(2, RoundingMode.HALF_UP).toPlainString()
                + " over "
                + result.getQualityHours()
                        .stripTrailingZeros().toPlainString()
                + " credits";

        if (result.getNonQualityHours().signum() > 0) {
            output += "; "
                    + result.getNonQualityHours()
                            .stripTrailingZeros().toPlainString()
                    + " non-quality credits excluded";
        }

        System.out.println(output + ")");
    }

    /**
     * Menu option 1: creates a student record.
     *
     * @throws IOException if saving the student fails
     */
    private void addStudent() throws IOException {
        access.requireRecordManagement(user);

        String id = ask("Student ID");
        String first = ask("First name");
        String last = ask("Last name");

        studentService.create(new Student(id, first, last));

        System.out.println("Student saved.");
    }

    /**
     * Menu option 2: creates an undergraduate or postgraduate programme.
     *
     * @throws IOException if saving the programme fails
     */
    private void addProgramme() throws IOException {
        access.requireRecordManagement(user);

        String code = ask("Programme code");
        String title = ask("Title");
        String level = ask("Level (UNDERGRADUATE or POSTGRADUATE)")
                .toUpperCase();
        int years = askInt("Duration in years");
        String department = ask("Department code");

        Programme programme;

        if (level.equals("UNDERGRADUATE")) {
            programme = new UndergraduateProgramme(
                    code, title, years, department);
        } else if (level.equals("POSTGRADUATE")) {
            programme = new PostgraduateProgramme(
                    code, title, years, department);
        } else {
            throw new IllegalArgumentException(
                    "Level must be UNDERGRADUATE or POSTGRADUATE");
        }

        programmeService.create(programme);

        System.out.println("Programme saved.");
    }

    /**
     * Menu option 3: creates a module record.
     *
     * @throws IOException if saving the module fails
     */
    private void addModule() throws IOException {
        access.requireRecordManagement(user);

        String code = ask("Module code");
        String title = ask("Title");
        int credits = askInt("Credits");
        String department = ask("Department code");
        String assessmentType = ask("Assessment type");

        moduleService.create(new Module(
                code, title, credits, department, assessmentType));

        System.out.println("Module saved.");
    }

    /**
     * Menu option 4: registers a student on a programme.
     *
     * @throws IOException if saving the registration fails
     */
    private void registerStudent() throws IOException {
        access.requireRegistration(user);

        String studentId = ask("Student ID");
        String programmeCode = ask("Programme code");
        String academicYear = ask("Academic year");
        int part = askInt("Part (0 if none)");
        int yearOfStudy = askInt("Year of study");

        Registration registration = new Registration(
                studentId,
                programmeCode,
                academicYear,
                part,
                yearOfStudy,
                RegistrationStatus.ACTIVE);

        registrationService.register(registration);

        System.out.println("Registration saved.");
    }

    /**
     * Menu option 5: records one module result attempt.
     *
     * @throws IOException if reading or saving results fails
     */
    private void recordModuleResult() throws IOException {
        access.requireResultEntry(user);

        String studentId = ask("Student ID");
        String programmeCode = ask("Programme code");
        String moduleCode = ask("Module code");
        String academicYear = ask("Academic year");
        Semester semester = Semester.valueOf(
                ask("Semester (AUTUMN or SPRING)").toUpperCase());
        int part = askInt("Part (0 if none)");
        int yearOfStudy = askInt("Year of study");
        int attempt = askInt("Attempt number");
        ParticipationType participation = ParticipationType.valueOf(
                ask("Participation type (NORMAL, PASS_FAIL, AUDIT, REPEAT_UNCAPPED, "
                        + "REPEAT_CAPPED, CLEAR_INCOMPLETE)").toUpperCase());
        String grade = ask("Grade code").toUpperCase();
        String uncapped = ask("Uncapped grade code (blank if none)").toUpperCase();
        boolean approved = askYesNo("Approved");

        ModuleResult result = new ModuleResult(
                "R-" + UUID.randomUUID(),
                studentId,
                programmeCode,
                moduleCode,
                academicYear,
                semester,
                part,
                yearOfStudy,
                attempt,
                participation,
                grade,
                uncapped,
                approved,
                user.getUserId(),
                LocalDateTime.now().withNano(0));

        resultService.record(result);

        System.out.println("Result saved.");
    }

    /**
     * Prompts for a yes/no answer.
     *
     * @param label prompt label
     * @return true for y or yes, false for n or no
     */
    private boolean askYesNo(String label) {
        String text = ask(label + " (y/n)").toLowerCase();
        if (text.equals("y") || text.equals("yes")) {
            return true;
        }
        if (text.equals("n") || text.equals("no")) {
            return false;
        }
        throw new IllegalArgumentException(label + ": enter y or n");
    }

    /**
     * Menu option 6: displays a student's QCA for one semester.
     *
     * @throws IOException if retrieving the QCA fails
     */
    private void showSemesterQca() throws IOException {
        String id = askStudentId();
        access.requireStudentRecordAccess(user, id);

        String academicYear = ask("Academic year");
        Semester semester = Semester.valueOf(
                ask("Semester (AUTUMN or SPRING)").toUpperCase());

        QcaResult result = qcaService.semesterQca(
                id, academicYear, semester);

        printQca("Semester QCA", result);
    }

    /**
     * Menu option 7: displays a student's cumulative QCA.
     *
     * @throws IOException if retrieving the QCA fails
     */
    private void showOverallQca() throws IOException {
        String id = askStudentId();
        access.requireStudentRecordAccess(user, id);

        printQca("Cumulative QCA", qcaService.cumulativeQca(id));
    }

    /**
     * Menu option 8: prints a student's transcript.
     *
     * @throws IOException if retrieving the transcript fails
     */
    private void showTranscript() throws IOException {
        String id = askStudentId();
        access.requireStudentRecordAccess(user, id);

        Transcript transcript = transcriptService.build(id);

        Student student = transcript.getStudent();
        Programme programme = transcript.getProgramme();

        System.out.println();
        System.out.println("Transcript: "
                + student.getStudentId() + " "
                + student.getFirstName() + " "
                + student.getLastName());

        System.out.println("Programme:  "
                + programme.getProgrammeCode() + " "
                + programme.getTitle() + " ("
                + programme.getLevelName() + ")");

        System.out.println();

        for (Map.Entry<String, QcaResult> entry
                : transcript.getSemesterQcas().entrySet()) {

            String semesterKey = entry.getKey();
            System.out.println(semesterKey);

            for (ModuleResult result
                    : transcript.getResults()) {

                String resultSemester = result.getAcademicYear()
                        + " " + result.getSemester();

                if (resultSemester.equals(semesterKey)) {
                    System.out.printf(
                            "  %-8s %-4s attempt %d%n",
                            result.getModuleCode(),
                            result.getGradeCode(),
                            result.getAttemptNumber());
                }
            }

            printQca("  Semester QCA", entry.getValue());
            System.out.println();
        }

        printQca("Cumulative QCA", transcript.getCumulativeQca());
    }

    /**
     * Menu option 9: lists students who are below the minimum standard.
     *
     * @throws IOException if retrieving progression checks fails
     */
    private void showStudentsBelowStandard() throws IOException {
        access.requireStandardReport(user);

        List<StandardCheck> below =
                progressionService.studentsBelowStandard();

        if (below.isEmpty()) {
            System.out.println(
                    "Every registered student meets the minimum standard.");
            return;
        }

        for (StandardCheck check : below) {
            List<String> reasons = new ArrayList<>();

            if (!check.isQcaAtLeastMinimum()) {
                QcaResult qca = check.getQcaResult();

                if (qca.isCalculable()) {
                    reasons.add("QCA "
                            + qca.getQca().toPlainString()
                            + " is below 2.00");
                } else {
                    reasons.add("QCA not calculable ("
                            + qca.getNote() + ")");
                }
            }

            if (!check.isAllPrescribedCreditsAchieved()) {
                reasons.add("no credits yet for "
                        + String.join(", ", check.getDeficientModules()));
            }

            System.out.println(check.getStudentId() + ": "
                    + String.join("; ", reasons));
        }
    }

    /**
     * Menu option 10: finds and displays a student.
     *
     * @throws IOException if retrieving the student fails
     */
    private void findStudent() throws IOException {
        String id = askStudentId();
        access.requireStudentRecordAccess(user, id);

        Optional<Student> found = studentService.find(id);

        if (found.isEmpty()) {
            System.out.println("No student with ID " + id);
            return;
        }

        Student student = found.get();

        System.out.println(student.getStudentId() + " "
                + student.getFirstName() + " "
                + student.getLastName());
    }

    /**
     * Menu option 11: finds and displays a programme.
     *
     * @throws IOException if retrieving the programme fails
     */
    private void findProgramme() throws IOException {
        String code = ask("Programme code");

        Optional<Programme> found = programmeService.find(code);

        if (found.isEmpty()) {
            System.out.println("No programme with code " + code);
            return;
        }

        Programme programme = found.get();

        System.out.println(programme.getProgrammeCode() + " "
                + programme.getTitle() + " ("
                + programme.getLevelName() + ", "
                + programme.getDurationYears() + " years, department "
                + programme.getDepartmentCode() + ")");
    }

    /**
     * Menu option 12: finds and displays a module.
     *
     * @throws IOException if retrieving the module fails
     */
    private void findModule() throws IOException {
        String code = ask("Module code");

        Optional<Module> found = moduleService.find(code);

        if (found.isEmpty()) {
            System.out.println("No module with code " + code);
            return;
        }

        Module module = found.get();

        System.out.println(module.getModuleCode() + " "
                + module.getTitle() + " ("
                + module.getCredits() + " credits, department "
                + module.getDepartmentCode() + ")");
    }
}
