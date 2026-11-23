package ie.ul.records.storage;

import ie.ul.records.model.Student;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/**
 * CSV persistence for Student, stored in {@code data/students.csv}. The ID is {@code studentId}.
 *
 * <p>STUB: the signatures are agreed and final; the bodies are still to be written.</p>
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
        throw new UnsupportedOperationException("TODO: StudentRepository.findAll");
    }

    @Override
    public Optional<Student> findById(String id) throws IOException {
        throw new UnsupportedOperationException("TODO: StudentRepository.findById");
    }

    @Override
    public void save(Student item) throws IOException {
        throw new UnsupportedOperationException("TODO: StudentRepository.save");
    }
}
