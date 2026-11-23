package ie.ul.records;

import java.util.Scanner;

/**
 * Entry point for the UL Student Records System (command line interface).
 *
 * <p>This is currently a menu skeleton for the group project. Each option maps to a
 * workflow described in docs/DESIGN.md. Implement the behaviour in the service and
 * storage classes, and move the menu itself into the ui package's
 * CommandLineInterface, rather than adding logic here.</p>
 */
public class Main {

    /** Not meant to be instantiated. */
    private Main() {
    }

    /**
     * Runs the command line menu until the user chooses to exit.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                if (!in.hasNextLine()) {
                    break;
                }
                String choice = in.nextLine().trim();
                switch (choice) {
                    case "1" -> notImplemented("Add student");
                    case "2" -> notImplemented("Add programme");
                    case "3" -> notImplemented("Add module");
                    case "4" -> notImplemented("Register student on programme");
                    case "5" -> notImplemented("Record module result");
                    case "6" -> notImplemented("Calculate semester QCA");
                    case "7" -> notImplemented("Calculate overall QCA");
                    case "8" -> notImplemented("Generate transcript");
                    case "9" -> notImplemented("Students below minimum standard");
                    case "10" -> notImplemented("Find student");
                    case "11" -> notImplemented("Find programme");
                    case "12" -> notImplemented("Find module");
                    case "0" -> running = false;
                    default -> System.out.println("Unknown option, please try again.");
                }
            }
        }
        System.out.println("Goodbye.");
    }

    /** Prints the main menu. */
    private static void printMenu() {
        System.out.println();
        System.out.println("=== UL Student Records System ===");
        System.out.println(" 1) Add student");
        System.out.println(" 2) Add programme");
        System.out.println(" 3) Add module");
        System.out.println(" 4) Register student on programme");
        System.out.println(" 5) Record module result");
        System.out.println(" 6) Calculate semester QCA");
        System.out.println(" 7) Calculate overall QCA");
        System.out.println(" 8) Generate transcript");
        System.out.println(" 9) Students below minimum standard");
        System.out.println("10) Find student");
        System.out.println("11) Find programme");
        System.out.println("12) Find module");
        System.out.println(" 0) Exit");
        System.out.print("Choose an option: ");
    }

    /**
     * Placeholder for a feature nobody has built yet.
     *
     * @param feature name of the feature, shown to the user
     */
    private static void notImplemented(String feature) {
        System.out.println("TODO: '" + feature + "' is not implemented yet.");
    }
}
