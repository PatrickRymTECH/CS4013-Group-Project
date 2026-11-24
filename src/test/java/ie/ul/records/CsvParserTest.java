package ie.ul.records;

import ie.ul.records.storage.CsvReader;
import ie.ul.records.storage.CsvWriter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * Tests the CSV parser and writer. The quoting cases call
 * {@link CsvReader#parseLine} directly; the cases that need a real file
 * (field count, Windows line endings, write-then-read) use a temporary file,
 * so the real files in data/ never change.
 */
public class CsvParserTest {

    private static final Path FAKE_FILE = Path.of("test.csv");

    private static int failures;

    /**
     * Runs the checks.
     *
     * @return number of failures
     */
    public static int run() {
        failures = 0;
        try {
            quotingCases();
            unclosedQuote();
            wrongFieldCount();
            windowsLineEndings();
            writeThenRead();
        } catch (IOException e) {
            System.out.println("FAIL csv parser test stopped: " + e.getMessage());
            failures++;
        }
        return failures;
    }

    private static void quotingCases() throws IOException {
        check("plain line", List.of("a", "b", "c"),
                CsvReader.parseLine("a,b,c", FAKE_FILE, 1));
        check("empty field in the middle", List.of("a", "", "c"),
                CsvReader.parseLine("a,,c", FAKE_FILE, 1));
        check("trailing comma gives a final empty field", List.of("a", "b", ""),
                CsvReader.parseLine("a,b,", FAKE_FILE, 1));
        check("comma inside quotes stays in the field", List.of("a", "b,c", "d"),
                CsvReader.parseLine("a,\"b,c\",d", FAKE_FILE, 1));
        check("doubled quote inside quotes becomes one quote",
                List.of("a", "say \"hi\"", "c"),
                CsvReader.parseLine("a,\"say \"\"hi\"\"\",c", FAKE_FILE, 1));
    }

    private static void unclosedQuote() {
        try {
            CsvReader.parseLine("a,\"b", FAKE_FILE, 7);
            System.out.println("FAIL unclosed quote: no exception thrown");
            failures++;
        } catch (IOException e) {
            checkTrue("unclosed quote throws and names line 7",
                    e.getMessage().contains("line 7"));
        }
    }

    private static void wrongFieldCount() throws IOException {
        Path file = Files.createTempFile("csv-parser-test", ".csv");
        try {
            Files.writeString(file, "a,b,c\n1,2\n");
            try {
                CsvReader.readAll(file);
                System.out.println("FAIL wrong field count: no exception thrown");
                failures++;
            } catch (IOException e) {
                checkTrue("wrong field count throws and names line 2",
                        e.getMessage().contains("line 2"));
                checkTrue("wrong field count says expected 3 but found 2",
                        e.getMessage().contains("expected 3 fields but found 2"));
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void windowsLineEndings() throws IOException {
        Path file = Files.createTempFile("csv-parser-test", ".csv");
        try {
            Files.writeString(file, "a,b\r\n1,2\r\n");
            List<Map<String, String>> rows = CsvReader.readAll(file);
            checkTrue("CRLF file gives one data row", rows.size() == 1);
            check("CRLF leaves no carriage return on the last field",
                    "2", rows.get(0).get("b"));
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void writeThenRead() throws IOException {
        Path file = Files.createTempFile("csv-parser-test", ".csv");
        try {
            List<String> header = List.of("name", "note");
            Map<String, String> row = Map.of("name", "Test, \"Alex\"", "note", "");
            CsvWriter.writeAll(file, header, List.of(row));
            List<Map<String, String>> back = CsvReader.readAll(file);
            checkTrue("write then read gives one row", back.size() == 1);
            check("write then read keeps commas and quotes", "Test, \"Alex\"",
                    back.get(0).get("name"));
            check("write then read keeps an empty value", "", back.get(0).get("note"));
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void check(String name, Object expected, Object actual) {
        if (expected.equals(actual)) {
            System.out.println("ok   " + name);
        } else {
            System.out.println("FAIL " + name + ": expected " + expected + " but got " + actual);
            failures++;
        }
    }

    private static void checkTrue(String name, boolean condition) {
        if (condition) {
            System.out.println("ok   " + name);
        } else {
            System.out.println("FAIL " + name);
            failures++;
        }
    }
}
