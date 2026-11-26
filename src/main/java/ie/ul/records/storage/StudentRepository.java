package ie.ul.records.storage;

import ie.ul.records.model.Student;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * CSV persistence for Student, stored in {@code data/students.csv}. The ID is {@code studentId}.
 *
 * <p>Finding and saving are inherited from {@link AbstractCsvRepository}; this class only
 * says how a CSV row maps to a {@code Student} and back.</p>
 */
public class StudentRepository extends AbstractCsvRepository<Student> {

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
        super(file);
    }

    @Override
    protected Student fromRow(Map<String, String> row) {
        return new Student(row.get("studentId"), row.get("firstName"), row.get("lastName"));
    }

    @Override
    protected Map<String, String> toRow(Student item) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("studentId", item.getStudentId());
        row.put("firstName", item.getFirstName());
        row.put("lastName", item.getLastName());
        return row;
    }

    @Override
    protected String getId(Student item) {
        return item.getStudentId();
    }

    @Override
    protected List<String> header() {
        return List.of("studentId", "firstName", "lastName");
    }
}
