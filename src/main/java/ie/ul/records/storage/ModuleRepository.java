package ie.ul.records.storage;

import ie.ul.records.model.Module;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * CSV persistence for Module, stored in {@code data/modules.csv}. The ID is {@code moduleCode}.
 *
 * <p>Finding and saving are inherited from {@link AbstractCsvRepository}; this class only
 * says how a CSV row maps to a {@code Module} and back. The {@code credits} column is read
 * as a whole number.</p>
 */
public class ModuleRepository extends AbstractCsvRepository<Module> {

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
        super(file);
    }

    @Override
    protected Module fromRow(Map<String, String> row) {
        return new Module(row.get("moduleCode"), row.get("title"),
                Integer.parseInt(row.get("credits")), row.get("departmentCode"),
                row.get("assessmentType"));
    }

    @Override
    protected Map<String, String> toRow(Module item) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("moduleCode", item.getModuleCode());
        row.put("title", item.getTitle());
        row.put("credits", Integer.toString(item.getCredits()));
        row.put("departmentCode", item.getDepartmentCode());
        row.put("assessmentType", item.getAssessmentType());
        return row;
    }

    @Override
    protected String getId(Module item) {
        return item.getModuleCode();
    }

    @Override
    protected List<String> header() {
        return List.of("moduleCode", "title", "credits", "departmentCode", "assessmentType");
    }
}
