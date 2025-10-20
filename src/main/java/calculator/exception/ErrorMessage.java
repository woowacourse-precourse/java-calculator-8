package calculator.exception;

public enum ErrorMessage {

    NEGATIVE_NOT_ALLOWED("음수는 허용되지 않습니다"),
    INVALID_FORMAT("입력 형식이 올바르지 않습니다");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String errorMessage() {
        return message;
    }
}