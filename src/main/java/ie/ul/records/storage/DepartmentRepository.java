package ie.ul.records.storage;

import ie.ul.records.model.Department;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/**
 * CSV persistence for Department, stored in {@code data/departments.csv}. The ID is {@code departmentCode}.
 *
 * <p>STUB: the signatures are agreed and final; the bodies are still to be written.</p>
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
        throw new UnsupportedOperationException("TODO: DepartmentRepository.findAll");
    }

    @Override
    public Optional<Department> findById(String id) throws IOException {
        throw new UnsupportedOperationException("TODO: DepartmentRepository.findById");
    }

    @Override
    public void save(Department item) throws IOException {
        throw new UnsupportedOperationException("TODO: DepartmentRepository.save");
    }
}
