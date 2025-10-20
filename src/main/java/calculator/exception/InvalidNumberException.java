package calculator.exception;

public class InvalidNumberException extends CalculatorException {
    public InvalidNumberException(String message) {
        super(message);
    }

    public InvalidNumberException(String message, Throwable cause) {
        super(message, cause);
    }
}
