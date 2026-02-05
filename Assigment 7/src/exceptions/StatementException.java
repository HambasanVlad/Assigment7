package exceptions;

/**
 * Exception related to statement execution
 * (e.g., variable not declared, stack empty).
 */
public class StatementException extends MyException {
    public StatementException(String message) {
        super(message);
    }
}
