package calculator.exception;

public class PositiveNumberException extends IllegalArgumentException {
    private final ErrorCode errorCode;


    public PositiveNumberException(ErrorCode errorCode) {
        super(errorCode.takeMessage());
        this.errorCode = errorCode;
    }

    public PositiveNumberException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.takeMessage(), cause);
        this.errorCode = errorCode;
    }

    public ErrorCode takeErrorCode() {
        return errorCode;
    }
}
