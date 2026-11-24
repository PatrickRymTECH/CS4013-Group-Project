package ie.ul.records.storage;

import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.ParticipationType;
import ie.ul.records.model.Semester;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * CSV persistence for ModuleResult, stored in {@code data/results.csv}. The ID is {@code resultId}.
 *
 * <p>Each row is one attempt at a module. Rows are keyed by {@code resultId}, so a repeat
 * attempt with a new ID is added and earlier attempts are kept. Booleans, enums and the
 * {@code recordedAt} timestamp are parsed on load. {@code findApprovedByStudent} returns
 * all approved attempts of one student.</p>
 */
public class ResultRepository implements Repository<ModuleResult> {

    private final Path file;

    /** Creates a repository that uses {@code data/results.csv}. */
    public ResultRepository() {
        this(Path.of("data", "results.csv"));
    }

    /**
     * Creates a repository that uses the given file (so tests can use a temporary file).
     *
     * @param file the CSV file to read and write
     */
    public ResultRepository(Path file) {
        this.file = file;
    }

    @Override
    public List<ModuleResult> findAll() throws IOException {
        List<ModuleResult> results = new ArrayList<>();
        for (Map<String, String> row : CsvReader.readAll(file)) {
            results.add(fromRow(row));
        }
        return results;
    }

    @Override
    public Optional<ModuleResult> findById(String id) throws IOException {
        for (ModuleResult result : findAll()) {
            if (result.getResultId().equals(id)) {
                return Optional.of(result);
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(ModuleResult item) throws IOException {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        List<ModuleResult> results = findAll();
        boolean replaced = false;
        for (int i = 0; i < results.size(); i++) {
            if (results.get(i).getResultId().equals(item.getResultId())) {
                results.set(i, item);
                replaced = true;
                break;
            }
        }
        if (!replaced) {
            results.add(item);
        }
        List<Map<String, String>> rows = new ArrayList<>();
        for (ModuleResult result : results) {
            rows.add(toRow(result));
        }
        CsvWriter.writeAll(file, header(), rows);
    }

    /**
     * Finds every approved attempt of one student. All attempts are returned, not just the
     * latest; the caller chooses the latest per module.
     *
     * @param studentId the student's ID
     * @return that student's approved results, in file order (empty if none)
     * @throws IOException if the CSV file cannot be read
     */
    public List<ModuleResult> findApprovedByStudent(String studentId) throws IOException {
        List<ModuleResult> approved = new ArrayList<>();
        for (ModuleResult result : findAll()) {
            if (result.isApproved() && result.getStudentId().equals(studentId)) {
                approved.add(result);
            }
        }
        return approved;
    }

    private static List<String> header() {
        return List.of("resultId", "studentId", "programmeCode", "moduleCode",
                "academicYear", "semester", "part", "yearOfStudy", "attemptNumber",
                "participationType", "gradeCode", "uncappedGradeCode", "approved",
                "recordedBy", "recordedAt");
    }

    private static ModuleResult fromRow(Map<String, String> row) {
        return new ModuleResult(
                row.get("resultId"),
                row.get("studentId"),
                row.get("programmeCode"),
                row.get("moduleCode"),
                row.get("academicYear"),
                Semester.valueOf(row.get("semester")),
                Integer.parseInt(row.get("part")),
                Integer.parseInt(row.get("yearOfStudy")),
                Integer.parseInt(row.get("attemptNumber")),
                ParticipationType.valueOf(row.get("participationType")),
                row.get("gradeCode"),
                row.get("uncappedGradeCode"),
                parseBoolean(row.get("approved"), "approved"),
                row.get("recordedBy"),
                LocalDateTime.parse(row.get("recordedAt")));
    }

    private static Map<String, String> toRow(ModuleResult result) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("resultId", result.getResultId());
        row.put("studentId", result.getStudentId());
        row.put("programmeCode", result.getProgrammeCode());
        row.put("moduleCode", result.getModuleCode());
        row.put("academicYear", result.getAcademicYear());
        row.put("semester", result.getSemester().name());
        row.put("part", Integer.toString(result.getPart()));
        row.put("yearOfStudy", Integer.toString(result.getYearOfStudy()));
        row.put("attemptNumber", Integer.toString(result.getAttemptNumber()));
        row.put("participationType", result.getParticipationType().name());
        row.put("gradeCode", result.getGradeCode());
        row.put("uncappedGradeCode",
                result.getUncappedGradeCode() == null ? "" : result.getUncappedGradeCode());
        row.put("approved", Boolean.toString(result.isApproved()));
        row.put("recordedBy", result.getRecordedBy());
        row.put("recordedAt", result.getRecordedAt().toString());
        return row;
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
