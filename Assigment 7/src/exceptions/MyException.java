package exceptions;

/**
 * Custom base exception class for the interpreter.
 */
public class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}
