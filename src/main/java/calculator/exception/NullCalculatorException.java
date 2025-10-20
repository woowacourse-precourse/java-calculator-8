package calculator.exception;

public class NullCalculatorException extends IllegalArgumentException {
    private final ErrorCode errorCode;


    public NullCalculatorException(ErrorCode errorCode) {
        super(errorCode.takeMessage());
        this.errorCode = errorCode;
    }

    public NullCalculatorException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.takeMessage(), cause);
        this.errorCode = errorCode;
    }

    public ErrorCode takeErrorCode() {
        return errorCode;
    }
}
