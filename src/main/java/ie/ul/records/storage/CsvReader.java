package ie.ul.records.storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Dependency-free CSV reader for the repository's line-based CSV files. */
public final class CsvReader {

    private CsvReader() {
    }

    /**
     * Reads all data rows, keyed by the header names.
     *
     * @param file CSV file
     * @return rows in file order
     * @throws IOException if the file cannot be read or its CSV is malformed
     */
    public static List<Map<String, String>> readAll(Path file) throws IOException {
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        if (lines.isEmpty()) {
            throw new IOException("Empty CSV file: " + file);
        }

        List<String> header = parseLine(lines.get(0), file, 1);
        if (header.isEmpty()) {
            throw new IOException("Malformed CSV header in " + file + ": line 1");
        }

        List<Map<String, String>> rows = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            int lineNumber = i + 1;
            String physicalLine = lines.get(i);
            if (physicalLine.isEmpty()) {
                continue;
            }
            List<String> values = parseLine(physicalLine, file, lineNumber);
            if (values.size() != header.size()) {
                throw new IOException("Malformed CSV row in " + file + " at line "
                        + lineNumber + ": expected " + header.size() + " fields but found "
                        + values.size());
            }
            Map<String, String> row = new LinkedHashMap<>();
            for (int c = 0; c < header.size(); c++) {
                row.put(header.get(c), values.get(c));
            }
            rows.add(row);
        }
        return rows;
    }

    /**
     * Instance-style convenience for {@link #readAll(Path)}.
     *
     * @param file CSV file
     * @return rows in file order
     * @throws IOException if the file cannot be read or its CSV is malformed
     */
    public List<Map<String, String>> readAllFile(Path file) throws IOException {
        return readAll(file);
    }

    /**
     * Parses one physical CSV line into its fields. Supports quoted fields, commas and
     * escaped double quotes ({@code ""}) inside quotes, and empty fields.
     *
     * @param line the text of one line, without its line ending
     * @param file the file the line came from (used only in error messages)
     * @param lineNumber the 1-based line number (used only in error messages)
     * @return the fields in order
     * @throws IOException if a quote is unclosed or misplaced
     */
    public static List<String> parseLine(String line, Path file, int lineNumber) throws IOException {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;
        boolean afterQuote = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (quoted) {
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        field.append('"');
                        i++;
                    } else {
                        quoted = false;
                        afterQuote = true;
                    }
                } else {
                    field.append(c);
                }
            } else if (afterQuote) {
                if (c != ',') {
                    throw new IOException("Malformed CSV quote in " + file + " at line " + lineNumber);
                }
                fields.add(field.toString());
                field.setLength(0);
                afterQuote = false;
            } else if (c == '"') {
                if (field.length() != 0) {
                    throw new IOException("Malformed CSV quote in " + file + " at line " + lineNumber);
                }
                quoted = true;
            } else if (c == ',') {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(c);
            }
        }
        if (quoted) {
            throw new IOException("Malformed CSV quote in " + file + " at line " + lineNumber);
        }
        fields.add(field.toString());
        return fields;
    }
}
