package ie.ul.records.service;

import ie.ul.records.model.GradeDefinition;
import ie.ul.records.model.GradeType;
import ie.ul.records.model.ParticipationType;
import ie.ul.records.storage.GradeDefinitionRepository;

import java.io.IOException;
import java.util.Set;

/** Applies the grade eligibility rules for each participation type. */
public class GradeService {

    private static final Set<String> NOT_ALLOWED_FOR_NORMAL =
            Set.of("G", "EX", "R", "RE", "W", "X", "S", "Y");

    private final GradeDefinitionRepository grades;

    /**
     * Creates a grade service backed by the supplied grade definitions.
     * @param grades repository containing the grade definitions
     */
    public GradeService(GradeDefinitionRepository grades) {
        if (grades == null) {
            throw new IllegalArgumentException("grades must not be null");
        }
        this.grades = grades;
    }

    /**
     * Finds a grade definition by code.
     * @param code grade code to find
     * @return the matching grade definition
     * @throws IOException if the grade file cannot be read
     * @throws IllegalArgumentException if the code is unknown
     */
    public GradeDefinition find(String code) throws IOException {
        return grades.findById(code)
                .orElseThrow(() -> new IllegalArgumentException("Unknown grade code: " + code));
    }

    /**
     * Checks whether a grade is permitted for the supplied participation type.
     * @param type participation type for the result
     * @param code grade code to validate
     * @throws IOException if the grade file cannot be read
     * @throws IllegalArgumentException if the grade is unknown or not permitted
     */
    public void validate(ParticipationType type, String code) throws IOException {
        GradeDefinition grade = find(code);
        if (type == null) {
            throw new IllegalArgumentException("Participation type must not be null");
        }

        boolean allowed = switch (type) {
            case PASS_FAIL -> code.equals("P") || code.equals("N");
            case AUDIT -> code.equals("G") || code.equals("NG");
            case NORMAL -> !NOT_ALLOWED_FOR_NORMAL.contains(code);
            case REPEAT_UNCAPPED, REPEAT_CAPPED, CLEAR_INCOMPLETE ->
                    grade.getGradeType() == GradeType.ACADEMIC;
        };

        if (!allowed) {
            throw new IllegalArgumentException("Grade " + code + " is not valid for " + type);
        }
    }
}
