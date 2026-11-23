package ie.ul.records.model;

/**
 * How a student took a module attempt; decides which grades are allowed.
 */
public enum ParticipationType {
    /** NORMAL. */
    NORMAL,
    /** PASS_FAIL. */
    PASS_FAIL,
    /** AUDIT. */
    AUDIT,
    /** REPEAT_UNCAPPED. */
    REPEAT_UNCAPPED,
    /** REPEAT_CAPPED. */
    REPEAT_CAPPED,
    /** CLEAR_INCOMPLETE. */
    CLEAR_INCOMPLETE
}
