package ie.ul.records.storage;

import ie.ul.records.model.Programme;
import ie.ul.records.model.ProgrammeModule;
import ie.ul.records.model.ProgrammeYearWeight;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/**
 * CSV persistence for Programme, stored in {@code data/programmes.csv}. The ID is {@code programmeCode}; the {@code level} column decides which {@code Programme} subclass is created.
 *
 * <p>STUB: the signatures are agreed and final; the bodies are still to be written.</p>
 */
public class ProgrammeRepository implements Repository<Programme> {

    private final Path file;

    /** Creates a repository that uses {@code data/programmes.csv}. */
    public ProgrammeRepository() {
        this(Path.of("data", "programmes.csv"));
    }

    /**
     * Creates a repository that uses the given file (so tests can use a temporary file).
     *
     * @param file the CSV file to read and write
     */
    public ProgrammeRepository(Path file) {
        this.file = file;
    }

    @Override
    public List<Programme> findAll() throws IOException {
        throw new UnsupportedOperationException("TODO: ProgrammeRepository.findAll");
    }

    @Override
    public Optional<Programme> findById(String id) throws IOException {
        throw new UnsupportedOperationException("TODO: ProgrammeRepository.findById");
    }

    @Override
    public void save(Programme item) throws IOException {
        throw new UnsupportedOperationException("TODO: ProgrammeRepository.save");
    }

    /**
     * Reads the curriculum rows of one programme from {@code programme_modules.csv}.
     *
     * @param programmeCode the programme's code
     * @return that programme's module entries, in file order (empty if none)
     * @throws IOException if the CSV file cannot be read
     */
    public List<ProgrammeModule> findProgrammeModules(String programmeCode) throws IOException {
        throw new UnsupportedOperationException("TODO: ProgrammeRepository.findProgrammeModules");
    }

    /**
     * Reads the year weights of one programme from {@code programme_year_weights.csv}.
     *
     * @param programmeCode the programme's code
     * @return that programme's year weights, in file order (empty if none)
     * @throws IOException if the CSV file cannot be read
     */
    public List<ProgrammeYearWeight> findYearWeights(String programmeCode) throws IOException {
        throw new UnsupportedOperationException("TODO: ProgrammeRepository.findYearWeights");
    }
}
