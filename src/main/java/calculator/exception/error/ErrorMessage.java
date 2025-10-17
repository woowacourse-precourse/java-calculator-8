package calculator.exception.error;

public enum ErrorMessage {

    INVALID_CUSTOM_DELIMITER_REGISTRATION("커스텀 구분자 등록에 문제가 있습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
