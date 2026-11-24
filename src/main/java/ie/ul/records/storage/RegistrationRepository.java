package ie.ul.records.storage;

import ie.ul.records.model.Registration;
import ie.ul.records.model.RegistrationStatus;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * CSV persistence for Registration, stored in {@code data/registrations.csv}. The ID is student ID + programme code + academic year joined together.
 *
 * <p>A registration has no single ID column, so the ID is built from the three fields
 * above. {@code save} replaces the registration with the same ID, or adds a new one.
 * {@code findByStudent} returns every registration of one student.</p>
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
        List<Registration> items = new ArrayList<>();
        for (Map<String, String> row : CsvReader.readAll(file)) {
            items.add(new Registration(row.get("studentId"), row.get("programmeCode"),
                    row.get("academicYear"), Integer.parseInt(row.get("part")),
                    Integer.parseInt(row.get("yearOfStudy")),
                    RegistrationStatus.valueOf(row.get("registrationStatus"))));
        }
        return items;
    }

    @Override
    public Optional<Registration> findById(String id) throws IOException {
        for (Registration item : findAll()) {
            String itemId = item.getStudentId() + item.getProgrammeCode()
                    + item.getAcademicYear();
            if (itemId.equals(id)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(Registration item) throws IOException {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        String id = item.getStudentId() + item.getProgrammeCode() + item.getAcademicYear();
        List<Registration> items = findAll();
        boolean replaced = false;
        for (int i = 0; i < items.size(); i++) {
            Registration existing = items.get(i);
            String existingId = existing.getStudentId() + existing.getProgrammeCode()
                    + existing.getAcademicYear();
            if (existingId.equals(id)) {
                items.set(i, item);
                replaced = true;
                break;
            }
        }
        if (!replaced) {
            items.add(item);
        }
        List<Map<String, String>> rows = new ArrayList<>();
        for (Registration existing : items) {
            Map<String, String> row = new LinkedHashMap<>();
            row.put("studentId", existing.getStudentId());
            row.put("programmeCode", existing.getProgrammeCode());
            row.put("academicYear", existing.getAcademicYear());
            row.put("part", Integer.toString(existing.getPart()));
            row.put("yearOfStudy", Integer.toString(existing.getYearOfStudy()));
            row.put("registrationStatus", existing.getRegistrationStatus().name());
            rows.add(row);
        }
        CsvWriter.writeAll(file, List.of("studentId", "programmeCode", "academicYear",
                "part", "yearOfStudy", "registrationStatus"), rows);
    }

    /**
     * Finds every registration of one student.
     *
     * @param studentId the student's ID
     * @return that student's registrations, in file order (empty if none)
     * @throws IOException if the CSV file cannot be read
     */
    public List<Registration> findByStudent(String studentId) throws IOException {
        List<Registration> matches = new ArrayList<>();
        for (Registration registration : findAll()) {
            if (registration.getStudentId().equals(studentId)) {
                matches.add(registration);
            }
        }
        return matches;
    }
}
