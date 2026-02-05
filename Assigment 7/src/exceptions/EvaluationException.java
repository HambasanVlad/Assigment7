package exceptions;

/**
 * Exception related to expression evaluation
 * (e.g., division by zero, type mismatch).
 */
public class EvaluationException extends MyException {
    public EvaluationException(String message) {
        super(message);
    }
}
