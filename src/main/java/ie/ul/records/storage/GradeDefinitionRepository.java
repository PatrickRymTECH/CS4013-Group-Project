package ie.ul.records.storage;

import ie.ul.records.model.GradeDefinition;
import ie.ul.records.model.GradeType;
import ie.ul.records.model.QcaTreatment;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * CSV persistence for GradeDefinition, stored in {@code data/grade_scale.csv}. The ID is {@code gradeCode}; an empty {@code qpv} becomes null.
 *
 * <p>Each row becomes a {@code GradeDefinition}, with a blank {@code qpv} read as null and
 * the true/false columns parsed strictly. {@code save} replaces the row with the same
 * grade code, or adds a new row.</p>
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
        List<GradeDefinition> items = new ArrayList<>();
        for (Map<String, String> row : CsvReader.readAll(file)) {
            String qpv = row.get("qpv");
            items.add(new GradeDefinition(row.get("gradeCode"),
                    GradeType.valueOf(row.get("gradeType")),
                    qpv == null || qpv.isBlank() ? null : new BigDecimal(qpv),
                    parseBoolean(row.get("creditsAwarded"), "creditsAwarded"),
                    parseBoolean(row.get("compensationAllowed"), "compensationAllowed"),
                    parseBoolean(row.get("deficient"), "deficient"),
                    QcaTreatment.valueOf(row.get("qcaTreatment"))));
        }
        return items;
    }

    @Override
    public Optional<GradeDefinition> findById(String id) throws IOException {
        for (GradeDefinition item : findAll()) {
            if (item.getGradeCode().equals(id)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(GradeDefinition item) throws IOException {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        List<GradeDefinition> items = findAll();
        boolean replaced = false;
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getGradeCode().equals(item.getGradeCode())) {
                items.set(i, item);
                replaced = true;
                break;
            }
        }
        if (!replaced) {
            items.add(item);
        }
        List<Map<String, String>> rows = new ArrayList<>();
        for (GradeDefinition existing : items) {
            Map<String, String> row = new LinkedHashMap<>();
            row.put("gradeCode", existing.getGradeCode());
            row.put("gradeType", existing.getGradeType().name());
            row.put("qpv", existing.getQpv() == null ? "" : existing.getQpv().toPlainString());
            row.put("creditsAwarded", Boolean.toString(existing.isCreditsAwarded()));
            row.put("compensationAllowed", Boolean.toString(existing.isCompensationAllowed()));
            row.put("deficient", Boolean.toString(existing.isDeficient()));
            row.put("qcaTreatment", existing.getQcaTreatment().name());
            row.put("description", "");
            rows.add(row);
        }
        CsvWriter.writeAll(file, List.of("gradeCode", "gradeType", "qpv",
                "creditsAwarded", "compensationAllowed", "deficient",
                "qcaTreatment", "description"), rows);
    }

    private static boolean parseBoolean(String value, String field) {
        if ("true".equals(value)) {
            return true;
        }
        if ("false".equals(value)) {
            return false;
        }
        throw new IllegalArgumentException(field + " must be true or false");
    }
}
