package exceptions;

/**
 * Exception related to Abstract Data Type operations
 * (e.g., pop from empty stack, lookup on non-existent key).
 */
public class AdtException extends MyException {
    public AdtException(String message) {
        super(message);
    }
}

