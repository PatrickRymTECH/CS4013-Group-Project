package ie.ul.records.storage;

import ie.ul.records.model.Module;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/**
 * CSV persistence for Module, stored in {@code data/modules.csv}. The ID is {@code moduleCode}.
 *
 * <p>STUB: the signatures are agreed and final; the bodies are still to be written.</p>
 */
public class ModuleRepository implements Repository<Module> {

    private final Path file;

    /** Creates a repository that uses {@code data/modules.csv}. */
    public ModuleRepository() {
        this(Path.of("data", "modules.csv"));
    }

    /**
     * Creates a repository that uses the given file (so tests can use a temporary file).
     *
     * @param file the CSV file to read and write
     */
    public ModuleRepository(Path file) {
        this.file = file;
    }

    @Override
    public List<Module> findAll() throws IOException {
        throw new UnsupportedOperationException("TODO: ModuleRepository.findAll");
    }

    @Override
    public Optional<Module> findById(String id) throws IOException {
        throw new UnsupportedOperationException("TODO: ModuleRepository.findById");
    }

    @Override
    public void save(Module item) throws IOException {
        throw new UnsupportedOperationException("TODO: ModuleRepository.save");
    }
}
