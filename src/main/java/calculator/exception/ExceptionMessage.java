package calculator.exception;

public enum ExceptionMessage {
    DELIMITER_CONTAINS_NUMBER("구분자로 숫자가 입력될 수 없습니다."),
    DUPLICATED_CUSTOM_DELIMITER("중복 커스텀 구분자가 입력될 수 없습니다."),
    DEFAULT_DELIMITER_NOT_ALLOWED("기본 구분자가 커스텀 구분자로 입력될 수 없습니다."),
    WRONG_CUSTOM_DELIMITER_FORMAT("잘못된 커스텀 구분자 입니다."),
    EMPTY_CUSTOM_DELIMITER("커스텀 구분자가 입력되지 않았습니다."),
    WRONG_NUMBER_INPUT("숫자가 입력되어야 합니다."),
    NEGATIVE_NUMBER_NOT_ALLOWED("음수가 입력될 수 없습니다."),
    ;

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
