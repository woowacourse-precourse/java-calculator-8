package calculator.exception;

public class SpecialTextException extends IllegalArgumentException {
    private final ErrorCode errorCode;

    public SpecialTextException(ErrorCode errorCode) {
        super(errorCode.takeMessage());
        this.errorCode = errorCode;
    }

    public SpecialTextException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.takeMessage(), cause);
        this.errorCode = errorCode;
    }

    public ErrorCode takeErrorCode() {
        return errorCode;
    }
}
