package ie.ul.records.storage;

import ie.ul.records.model.Registration;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/**
 * CSV persistence for Registration, stored in {@code data/registrations.csv}. The ID is student ID + programme code + academic year joined together.
 *
 * <p>STUB: the signatures are agreed and final; the bodies are still to be written.</p>
 */
public class RegistrationRepository implements Repository<Registration> {

    private final Path file;

    /** Creates a repository that uses {@code data/registrations.csv}. */
    public RegistrationRepository() {
        this(Path.of("data", "registrations.csv"));
    }

    /**
     * Creates a repository that uses the given file (so tests can use a temporary file).
     *
     * @param file the CSV file to read and write
     */
    public RegistrationRepository(Path file) {
        this.file = file;
    }

    @Override
    public List<Registration> findAll() throws IOException {
        throw new UnsupportedOperationException("TODO: RegistrationRepository.findAll");
    }

    @Override
    public Optional<Registration> findById(String id) throws IOException {
        throw new UnsupportedOperationException("TODO: RegistrationRepository.findById");
    }

    @Override
    public void save(Registration item) throws IOException {
        throw new UnsupportedOperationException("TODO: RegistrationRepository.save");
    }

    /**
     * Finds every registration of one student.
     *
     * @param studentId the student's ID
     * @return that student's registrations, in file order (empty if none)
     * @throws IOException if the CSV file cannot be read
     */
    public List<Registration> findByStudent(String studentId) throws IOException {
        throw new UnsupportedOperationException("TODO: RegistrationRepository.findByStudent");
    }
}
