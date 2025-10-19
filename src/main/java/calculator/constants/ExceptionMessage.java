package calculator.constants;

public enum ExceptionMessage {
    INVALID_TOKEN_FORMAT("구분자가 아닌 문자는 사용할 수 없습니다."),
    INVALID_INPUT_FORMAT("입력 형식이 올바르지 않습니다."),
    CUSTOM_DELIMITER_CANNOT_BE_NUMBER("숫자는 커스텀 구분자가 될 수 없습니다.");

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
