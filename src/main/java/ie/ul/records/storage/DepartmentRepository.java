package ie.ul.records.storage;

import ie.ul.records.model.Department;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * CSV persistence for Department, stored in {@code data/departments.csv}. The ID is
 * {@code departmentCode}.
 *
 * <p>Finding and saving are inherited from {@link AbstractCsvRepository}; this class only
 * says how a CSV row maps to a {@code Department} and back.</p>
 */
public class DepartmentRepository extends AbstractCsvRepository<Department> {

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
        super(file);
    }

    @Override
    protected Department fromRow(Map<String, String> row) {
        return new Department(row.get("departmentCode"), row.get("name"));
    }

    @Override
    protected Map<String, String> toRow(Department item) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("departmentCode", item.getDepartmentCode());
        row.put("name", item.getName());
        return row;
    }

    @Override
    protected String getId(Department item) {
        return item.getDepartmentCode();
    }

    @Override
    protected List<String> header() {
        return List.of("departmentCode", "name");
    }
}
