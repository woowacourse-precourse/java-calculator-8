package calculator.exception;

public class IllegalDelimiterException extends IllegalArgumentException {
    public IllegalDelimiterException(ExceptionMessage exception) {
        super(exception.getMessage());
    }
}
