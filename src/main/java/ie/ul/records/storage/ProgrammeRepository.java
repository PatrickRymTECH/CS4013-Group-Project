package ie.ul.records.storage;

import ie.ul.records.model.Programme;
import ie.ul.records.model.ProgrammeModule;
import ie.ul.records.model.ProgrammeYearWeight;
import ie.ul.records.model.PostgraduateProgramme;
import ie.ul.records.model.QcaTreatment;
import ie.ul.records.model.Semester;
import ie.ul.records.model.UndergraduateProgramme;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * CSV persistence for Programme, stored in {@code data/programmes.csv}. The ID is {@code programmeCode}; the {@code level} column decides which {@code Programme} subclass is created.
 *
 * <p>{@code findAll} throws {@code IllegalArgumentException} for an unknown level.
 * {@code save} replaces the row with the same programme code, or adds a new row. The
 * extra methods {@code findProgrammeModules} and {@code findYearWeights} read
 * {@code programme_modules.csv} and {@code programme_year_weights.csv} from the same folder.</p>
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
        List<Programme> programmes = new ArrayList<>();
        for (Map<String, String> row : CsvReader.readAll(file)) {
            String level = row.get("level");
            if ("UNDERGRADUATE".equals(level)) {
                programmes.add(new UndergraduateProgramme(row.get("programmeCode"),
                        row.get("title"), Integer.parseInt(row.get("durationYears")),
                        row.get("departmentCode")));
            } else if ("POSTGRADUATE".equals(level)) {
                programmes.add(new PostgraduateProgramme(row.get("programmeCode"),
                        row.get("title"), Integer.parseInt(row.get("durationYears")),
                        row.get("departmentCode")));
            } else {
                throw new IllegalArgumentException("Unknown programme level: " + level);
            }
        }
        return programmes;
    }

    @Override
    public Optional<Programme> findById(String id) throws IOException {
        for (Programme programme : findAll()) {
            if (programme.getProgrammeCode().equals(id)) {
                return Optional.of(programme);
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(Programme item) throws IOException {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        List<Programme> programmes = findAll();
        boolean replaced = false;
        for (int i = 0; i < programmes.size(); i++) {
            if (programmes.get(i).getProgrammeCode().equals(item.getProgrammeCode())) {
                programmes.set(i, item);
                replaced = true;
                break;
            }
        }
        if (!replaced) {
            programmes.add(item);
        }
        List<Map<String, String>> rows = new ArrayList<>();
        for (Programme existing : programmes) {
            Map<String, String> row = new LinkedHashMap<>();
            row.put("programmeCode", existing.getProgrammeCode());
            row.put("title", existing.getTitle());
            row.put("level", existing instanceof UndergraduateProgramme
                    ? "UNDERGRADUATE" : "POSTGRADUATE");
            row.put("durationYears", Integer.toString(existing.getDurationYears()));
            row.put("departmentCode", existing.getDepartmentCode());
            rows.add(row);
        }
        CsvWriter.writeAll(file, List.of("programmeCode", "title", "level",
                "durationYears", "departmentCode"), rows);
    }

    /**
     * Reads the curriculum rows of one programme from {@code programme_modules.csv}.
     *
     * @param programmeCode the programme's code
     * @return that programme's module entries, in file order (empty if none)
     * @throws IOException if the CSV file cannot be read
     */
    public List<ProgrammeModule> findProgrammeModules(String programmeCode) throws IOException {
        Path modulesFile = file.toAbsolutePath().getParent()
                .resolve("programme_modules.csv");
        List<ProgrammeModule> matches = new ArrayList<>();
        for (Map<String, String> row : CsvReader.readAll(modulesFile)) {
            if (row.get("programmeCode").equals(programmeCode)) {
                matches.add(new ProgrammeModule(
                        row.get("programmeCode"),
                        Integer.parseInt(row.get("part")),
                        Integer.parseInt(row.get("yearOfStudy")),
                        Semester.valueOf(row.get("semester")),
                        row.get("moduleCode"),
                        parseBoolean(row.get("required"), "required"),
                        row.get("componentType"),
                        QcaTreatment.valueOf(row.get("qcaTreatment"))));
            }
        }
        return matches;
    }

    /**
     * Reads the year weights of one programme from {@code programme_year_weights.csv}.
     *
     * @param programmeCode the programme's code
     * @return that programme's year weights, in file order (empty if none)
     * @throws IOException if the CSV file cannot be read
     */
    public List<ProgrammeYearWeight> findYearWeights(String programmeCode) throws IOException {
        Path weightsFile = file.toAbsolutePath().getParent()
                .resolve("programme_year_weights.csv");
        List<ProgrammeYearWeight> matches = new ArrayList<>();
        for (Map<String, String> row : CsvReader.readAll(weightsFile)) {
            if (row.get("programmeCode").equals(programmeCode)) {
                matches.add(new ProgrammeYearWeight(
                        row.get("programmeCode"),
                        Integer.parseInt(row.get("part")),
                        Integer.parseInt(row.get("yearOfStudy")),
                        new BigDecimal(row.get("qcaWeight"))));
            }
        }
        return matches;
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
