package calculator.exception;

public enum ErrorCode {

    INVALID_INPUT("올바르지 않은 입력 양식"),
    NULL_OR_EMPTY_NUMBERS("입력된 숫자가 존재하지 않음"),
    INVALID_NUMBERS("올바르지 않은 숫자");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
