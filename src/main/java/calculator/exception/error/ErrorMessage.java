package calculator.exception.error;

public enum ErrorMessage {

    INVALID_CUSTOM_DELIMITER_REGISTRATION("커스텀 구분자 등록에 문제가 있습니다."),

    INVALID_NUMBER_FORMAT("숫자 형식에 맞지 않는 값이 포함되어 있습니다."),

    NEGATIVE_NUMBER_NOT_ALLOWED("음수는 포함되지 않아야 합니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
