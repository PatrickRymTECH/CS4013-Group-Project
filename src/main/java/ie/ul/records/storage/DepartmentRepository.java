package ie.ul.records.storage;

import ie.ul.records.model.Department;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * CSV persistence for Department, stored in {@code data/departments.csv}. The ID is {@code departmentCode}.
 *
 * <p>Each row becomes a {@code Department}. {@code save} replaces the row with the same
 * department code, or adds a new row if there is none.</p>
 */
public class DepartmentRepository implements Repository<Department> {

    private final Path file;

    /** Creates a repository that uses {@code data/departments.csv}. */
    public DepartmentRepository() {
        this(Path.of("data", "departments.csv"));
    }

    /**
     * Creates a repository that uses the given file (so tests can use a temporary file).
     *
     * @param file the CSV file to read and write
     */
    public DepartmentRepository(Path file) {
        this.file = file;
    }

    @Override
    public List<Department> findAll() throws IOException {
        List<Department> items = new ArrayList<>();
        for (Map<String, String> row : CsvReader.readAll(file)) {
            items.add(new Department(row.get("departmentCode"), row.get("name")));
        }
        return items;
    }

    @Override
    public Optional<Department> findById(String id) throws IOException {
        for (Department item : findAll()) {
            if (item.getDepartmentCode().equals(id)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(Department item) throws IOException {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        List<Department> items = findAll();
        boolean replaced = false;
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getDepartmentCode().equals(item.getDepartmentCode())) {
                items.set(i, item);
                replaced = true;
                break;
            }
        }
        if (!replaced) {
            items.add(item);
        }
        List<Map<String, String>> rows = new ArrayList<>();
        for (Department existing : items) {
            Map<String, String> row = new LinkedHashMap<>();
            row.put("departmentCode", existing.getDepartmentCode());
            row.put("name", existing.getName());
            rows.add(row);
        }
        CsvWriter.writeAll(file, List.of("departmentCode", "name"), rows);
    }
}
