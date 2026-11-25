package ie.ul.records;

import ie.ul.records.ui.CommandLineInterface;

import java.util.Scanner;

/**
 * Entry point for the UL Student Records System.
 *
 * <p>Main only starts the command-line interface. The menu, input handling and
 * output live in {@link CommandLineInterface}; the rules live in the service
 * package. Run the program from the project root so the CSV files in
 * {@code data/} are found.</p>
 */
public class Main {

    /** Not meant to be instantiated. */
    private Main() {
    }

    /**
     * Starts the command-line interface and runs it until the user exits.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new CommandLineInterface(scanner).run();
        }
    }
}
