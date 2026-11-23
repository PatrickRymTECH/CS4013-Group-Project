package ie.ul.records.model;

/**
 * The current operator's role and ID (a demonstration, not a login).
 *
 * <p>Immutable: private final fields and getters only.</p>
 */
public class UserContext {

    private final UserRole role;
    private final String userId;

    /**
     * Creates a UserContext.
     *
     * @param role operator role
     * @param userId user, staff or student ID
     * @throws IllegalArgumentException if any argument is invalid
     */
    public UserContext(UserRole role,
            String userId) {
        if (role == null) {
            throw new IllegalArgumentException("role must not be null");
        }
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("userId must not be blank");
        }
        this.role = role;
        this.userId = userId;
    }

    /**
     * Returns the operator role.
     *
     * @return the operator role
     */
    public UserRole getRole() {
        return role;
    }

    /**
     * Returns the user, staff or student ID.
     *
     * @return the user, staff or student ID
     */
    public String getUserId() {
        return userId;
    }
}
