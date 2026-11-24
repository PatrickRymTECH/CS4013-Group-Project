package ie.ul.records.service;

import ie.ul.records.model.Module;
import ie.ul.records.storage.ModuleRepository;

import java.io.IOException;
import java.util.Optional;

/**
 * Adds and finds modules (menu options 3 and 12).
 *
 * <p>{@code Module} is imported explicitly so it is not confused with
 * {@link java.lang.Module}.</p>
 */
public class ModuleService {

    private final ModuleRepository repository;

    /**
     * Creates the service.
     *
     * @param repository where modules are stored
     */
    public ModuleService(ModuleRepository repository) {
        this.repository = repository;
    }

    /**
     * Adds a new module.
     *
     * @param module the module to add
     * @throws IOException if the module file cannot be read or written
     * @throws IllegalArgumentException if a module with the same code already exists
     */
    public void create(Module module) throws IOException {
        if (repository.findById(module.getModuleCode()).isPresent()) {
            throw new IllegalArgumentException(
                    "Module " + module.getModuleCode() + " already exists");
        }
        repository.save(module);
    }

    /**
     * Finds a module by code.
     *
     * @param moduleCode the module code, for example {@code XX1001}
     * @return the module, or an empty Optional if there is none
     * @throws IOException if the module file cannot be read
     */
    public Optional<Module> find(String moduleCode) throws IOException {
        return repository.findById(moduleCode);
    }
}
