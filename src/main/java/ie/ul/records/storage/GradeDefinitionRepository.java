package ie.ul.records.storage;

import ie.ul.records.model.GradeDefinition;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/**
 * CSV persistence for GradeDefinition, stored in {@code data/grade_scale.csv}. The ID is {@code gradeCode}; an empty {@code qpv} becomes null.
 *
 * <p>STUB: the signatures are agreed and final; the bodies are still to be written.</p>
 */
public class GradeDefinitionRepository implements Repository<GradeDefinition> {

    private final Path file;

    /** Creates a repository that uses {@code data/grade_scale.csv}. */
    public GradeDefinitionRepository() {
        this(Path.of("data", "grade_scale.csv"));
    }

    /**
     * Creates a repository that uses the given file (so tests can use a temporary file).
     *
     * @param file the CSV file to read and write
     */
    public GradeDefinitionRepository(Path file) {
        this.file = file;
    }

    @Override
    public List<GradeDefinition> findAll() throws IOException {
        throw new UnsupportedOperationException("TODO: GradeDefinitionRepository.findAll");
    }

    @Override
    public Optional<GradeDefinition> findById(String id) throws IOException {
        throw new UnsupportedOperationException("TODO: GradeDefinitionRepository.findById");
    }

    @Override
    public void save(GradeDefinition item) throws IOException {
        throw new UnsupportedOperationException("TODO: GradeDefinitionRepository.save");
    }
}
