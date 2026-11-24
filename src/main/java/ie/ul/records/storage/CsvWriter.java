package ie.ul.records.storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Dependency-free writer for quoted, line-based CSV files. */
public final class CsvWriter {

    private CsvWriter() {
    }

    /** Writes a complete CSV atomically. */
    public static void writeAll(Path file, List<String> header,
            List<Map<String, String>> rows) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add(encodeRow(header));
        for (Map<String, String> row : rows) {
            List<String> values = new ArrayList<>();
            for (String column : header) {
                values.add(row.getOrDefault(column, ""));
            }
            lines.add(encodeRow(values));
        }

        Path parent = file.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Path temporary = Files.createTempFile(parent, file.getFileName().toString(), ".tmp");
        try {
            Files.write(temporary, lines, StandardCharsets.UTF_8);
            Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException | RuntimeException ex) {
            try {
                Files.deleteIfExists(temporary);
            } catch (IOException ignored) {
            }
            throw ex;
        }
    }

    private static String encodeRow(List<String> values) throws IOException {
        List<String> encoded = new ArrayList<>();
        for (String value : values) {
            if (value == null) {
                value = "";
            }
            if (value.contains("\n") || value.contains("\r")) {
                throw new IOException("CSV values cannot contain embedded line breaks");
            }
            String escaped = value.replace("\"", "\"\"");
            if (escaped.indexOf(',') >= 0 || escaped.indexOf('"') >= 0) {
                escaped = "\"" + escaped + "\"";
            }
            encoded.add(escaped);
        }
        return String.join(",", encoded);
    }
}
