package calculator.exception;

import java.util.Scanner;

public class InvalidNumberException extends IllegalArgumentException {
    private final ErrorCode errorCode;

    public InvalidNumberException(ErrorCode errorCode) {
        super(errorCode.takeMessage());
        this.errorCode = errorCode;
    }

    public InvalidNumberException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.takeMessage(), cause);
        this.errorCode = errorCode;
    }

    public ErrorCode takeErrorCode() {
        return errorCode;
    }
}
