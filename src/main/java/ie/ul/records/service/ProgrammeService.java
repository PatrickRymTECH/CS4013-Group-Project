package ie.ul.records.service;

import ie.ul.records.model.Programme;
import ie.ul.records.storage.ProgrammeRepository;

import java.io.IOException;
import java.util.Optional;

/**
 * Adds and finds programmes (menu options 2 and 11).
 */
public class ProgrammeService {

    private final ProgrammeRepository repository;

    /**
     * Creates the service.
     *
     * @param repository where programmes are stored
     */
    public ProgrammeService(ProgrammeRepository repository) {
        this.repository = repository;
    }

    /**
     * Adds a new programme. Pass an {@code UndergraduateProgramme} or a
     * {@code PostgraduateProgramme}.
     *
     * @param programme the programme to add
     * @throws IOException if the programme file cannot be read or written
     * @throws IllegalArgumentException if a programme with the same code already exists
     */
    public void create(Programme programme) throws IOException {
        if (repository.findById(programme.getProgrammeCode()).isPresent()) {
            throw new IllegalArgumentException(
                    "Programme " + programme.getProgrammeCode() + " already exists");
        }
        repository.save(programme);
    }

    /**
     * Finds a programme by code.
     *
     * @param programmeCode the programme code, for example {@code TEST-UG1}
     * @return the programme, or an empty Optional if there is none
     * @throws IOException if the programme file cannot be read
     */
    public Optional<Programme> find(String programmeCode) throws IOException {
        return repository.findById(programmeCode);
    }
}
