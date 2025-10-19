package calculator.exception;

public class IllegalNumberException extends IllegalArgumentException {
    public IllegalNumberException(ExceptionMessage exception) {
        super(exception.getMessage());
    }
}
