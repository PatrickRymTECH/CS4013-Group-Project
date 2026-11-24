package ie.ul.records.storage;

import ie.ul.records.model.Module;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * CSV persistence for Module, stored in {@code data/modules.csv}. The ID is {@code moduleCode}.
 *
 * <p>Each row becomes a {@code Module}; the {@code credits} column is read as a whole
 * number. {@code save} replaces the row with the same module code, or adds a new row.</p>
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
        List<Module> items = new ArrayList<>();
        for (Map<String, String> row : CsvReader.readAll(file)) {
            items.add(new Module(row.get("moduleCode"), row.get("title"),
                    Integer.parseInt(row.get("credits")), row.get("departmentCode"),
                    row.get("assessmentType")));
        }
        return items;
    }

    @Override
    public Optional<Module> findById(String id) throws IOException {
        for (Module item : findAll()) {
            if (item.getModuleCode().equals(id)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(Module item) throws IOException {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        List<Module> items = findAll();
        boolean replaced = false;
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getModuleCode().equals(item.getModuleCode())) {
                items.set(i, item);
                replaced = true;
                break;
            }
        }
        if (!replaced) {
            items.add(item);
        }
        List<Map<String, String>> rows = new ArrayList<>();
        for (Module existing : items) {
            Map<String, String> row = new LinkedHashMap<>();
            row.put("moduleCode", existing.getModuleCode());
            row.put("title", existing.getTitle());
            row.put("credits", Integer.toString(existing.getCredits()));
            row.put("departmentCode", existing.getDepartmentCode());
            row.put("assessmentType", existing.getAssessmentType());
            rows.add(row);
        }
        CsvWriter.writeAll(file, List.of("moduleCode", "title", "credits",
                "departmentCode", "assessmentType"), rows);
    }
}
