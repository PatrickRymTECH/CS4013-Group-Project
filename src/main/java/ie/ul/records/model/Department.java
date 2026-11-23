package ie.ul.records.model;

/**
 * An academic department.
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class Department {

    private final String departmentCode;
    private final String name;

    /**
     * Creates a Department.
     *
     * @param departmentCode department code
     * @param name department name
     * @throws IllegalArgumentException if any argument is invalid
     */
    public Department(String departmentCode,
            String name) {
        if (departmentCode == null || departmentCode.isBlank()
                || name == null || name.isBlank()) {
            throw new IllegalArgumentException("department text fields must not be blank");
        }
        this.departmentCode = departmentCode;
        this.name = name;
    }

    /**
     * Returns the department code.
     *
     * @return the department code
     */
    public String getDepartmentCode() {
        return departmentCode;
    }

    /**
     * Returns the department name.
     *
     * @return the department name
     */
    public String getName() {
        return name;
    }
}
