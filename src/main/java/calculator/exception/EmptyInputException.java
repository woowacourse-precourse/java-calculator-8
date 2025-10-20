package calculator.exception;

public class EmptyInputException extends IllegalArgumentException {
    private final ErrorCode errorCode;


    public EmptyInputException(ErrorCode errorCode) {
        super(errorCode.takeMessage());
        this.errorCode = errorCode;
    }

    public EmptyInputException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.takeMessage(), cause);
        this.errorCode = errorCode;
    }

    public ErrorCode takeErrorCode() {
        return errorCode;
    }
}
