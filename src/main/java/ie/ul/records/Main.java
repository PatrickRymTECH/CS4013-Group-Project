package ie.ul.records;

import java.util.Scanner;

/**
 * Entry point for the UL Student Records System (command line interface).
 *
 * <p>This is only a menu skeleton. Each option below maps to one of the core
 * features in the project brief. As a team, decide which classes should do the
 * real work (see docs/DESIGN.md) and replace the placeholder calls.</p>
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
                    case "1" -> notImplemented("Add student(s)");
                    case "2" -> notImplemented("Add programme");
                    case "3" -> notImplemented("Add module");
                    case "4" -> notImplemented("Register student on programme");
                    case "5" -> notImplemented("Record module results");
                    case "6" -> notImplemented("Calculate semester QCA");
                    case "7" -> notImplemented("Calculate overall QCA");
                    case "8" -> notImplemented("Generate transcript");
                    case "9" -> notImplemented("Identify progression status");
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
        System.out.println("1) Add student(s)");
        System.out.println("2) Add programme");
        System.out.println("3) Add module");
        System.out.println("4) Register student on programme");
        System.out.println("5) Record module results");
        System.out.println("6) Calculate semester QCA");
        System.out.println("7) Calculate overall QCA");
        System.out.println("8) Generate transcript");
        System.out.println("9) Identify progression status");
        System.out.println("0) Exit");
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
