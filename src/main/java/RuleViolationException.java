/** Thrown when a business rule is broken. The code is the same error code as in your Design Specification (Section 5.4). */
public class RuleViolationException extends RuntimeException {
    private final String code;

    public RuleViolationException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
