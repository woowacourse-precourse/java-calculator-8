package calculator.exception;

public class BlankSeparatorException extends IllegalArgumentException {
    private final ErrorCode errorCode;

    public BlankSeparatorException(ErrorCode errorCode) {
        super(errorCode.takeMessage());
        this.errorCode = errorCode;
    }

    public BlankSeparatorException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.takeMessage(), cause);
        this.errorCode = errorCode;
    }

    public ErrorCode takeErrorCode() {
        return errorCode;
    }
}
