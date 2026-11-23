package ie.ul.records.storage;

import ie.ul.records.model.ModuleResult;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/**
 * CSV persistence for ModuleResult, stored in {@code data/results.csv}. The ID is {@code resultId}.
 *
 * <p>STUB: the signatures are agreed and final; the bodies are still to be written.</p>
 */
public class ResultRepository implements Repository<ModuleResult> {

    private final Path file;

    /** Creates a repository that uses {@code data/results.csv}. */
    public ResultRepository() {
        this(Path.of("data", "results.csv"));
    }

    /**
     * Creates a repository that uses the given file (so tests can use a temporary file).
     *
     * @param file the CSV file to read and write
     */
    public ResultRepository(Path file) {
        this.file = file;
    }

    @Override
    public List<ModuleResult> findAll() throws IOException {
        throw new UnsupportedOperationException("TODO: ResultRepository.findAll");
    }

    @Override
    public Optional<ModuleResult> findById(String id) throws IOException {
        throw new UnsupportedOperationException("TODO: ResultRepository.findById");
    }

    @Override
    public void save(ModuleResult item) throws IOException {
        throw new UnsupportedOperationException("TODO: ResultRepository.save");
    }

    /**
     * Finds every approved attempt of one student. All attempts are returned, not just the
     * latest; the caller chooses the latest per module.
     *
     * @param studentId the student's ID
     * @return that student's approved results, in file order (empty if none)
     * @throws IOException if the CSV file cannot be read
     */
    public List<ModuleResult> findApprovedByStudent(String studentId) throws IOException {
        throw new UnsupportedOperationException("TODO: ResultRepository.findApprovedByStudent");
    }
}
