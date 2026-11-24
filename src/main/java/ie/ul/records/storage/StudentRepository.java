package ie.ul.records.storage;

import ie.ul.records.model.Student;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * CSV persistence for Student, stored in {@code data/students.csv}. The ID is {@code studentId}.
 *
 * <p>Each row becomes a {@code Student}. {@code save} replaces the row with the same
 * student ID, or adds a new row if there is none.</p>
 */
public class StudentRepository implements Repository<Student> {

    private final Path file;

    /** Creates a repository that uses {@code data/students.csv}. */
    public StudentRepository() {
        this(Path.of("data", "students.csv"));
    }

    /**
     * Creates a repository that uses the given file (so tests can use a temporary file).
     *
     * @param file the CSV file to read and write
     */
    public StudentRepository(Path file) {
        this.file = file;
    }

    @Override
    public List<Student> findAll() throws IOException {
        List<Student> items = new ArrayList<>();
        for (Map<String, String> row : CsvReader.readAll(file)) {
            items.add(new Student(row.get("studentId"), row.get("firstName"),
                    row.get("lastName")));
        }
        return items;
    }

    @Override
    public Optional<Student> findById(String id) throws IOException {
        for (Student item : findAll()) {
            if (item.getStudentId().equals(id)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(Student item) throws IOException {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        List<Student> items = findAll();
        boolean replaced = false;
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getStudentId().equals(item.getStudentId())) {
                items.set(i, item);
                replaced = true;
                break;
            }
        }
        if (!replaced) {
            items.add(item);
        }
        List<Map<String, String>> rows = new ArrayList<>();
        for (Student existing : items) {
            Map<String, String> row = new LinkedHashMap<>();
            row.put("studentId", existing.getStudentId());
            row.put("firstName", existing.getFirstName());
            row.put("lastName", existing.getLastName());
            rows.add(row);
        }
        CsvWriter.writeAll(file, List.of("studentId", "firstName", "lastName"), rows);
    }
}
