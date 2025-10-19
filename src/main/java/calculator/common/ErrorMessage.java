package calculator.common;

public enum ErrorMessage {
    NULL_INPUT("입력이 null일 수 없습니다."),
    MALFORMED_HEADER("입력 형식이 잘못되었습니다. 형식: //{delim}\\n{body}"),
    HEADER_MISSING_TERMINATOR("커스텀 구분자 헤더가 실제 개행(\\n)으로 종료되지 않았습니다."),
    DANGLING_BACKSLASH("구분자 헤더에 닫히지 않은 백슬래시(\\)가 있습니다."),
    DIGIT_NOT_ALLOWED_AS_DELIMITER("구분자로 숫자는 사용할 수 없습니다: '%s'"),
    NON_POSITIVE_NUMBER("양수만 입력할 수 있습니다."),
    NON_BLANK_SPACE("빈 문자열은 숫자가 될 수 없습니다."),
    INVALID_NUMBER_TOKEN("숫자가 아닌 값이 포함되어 있습니다: %s");

    private String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String format(Object... args) {
        return String.format(message, args);
    }
}
