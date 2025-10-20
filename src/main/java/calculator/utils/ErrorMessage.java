package calculator.utils;

public final class ErrorMessage {
    public static final String CONTAINS_WHITESPACE = "공백이 포함되면 안됩니다.";
    public static final String NOT_INTEGER = "정수가 아닌 값이 포함되어 있습니다.";
    public static final String NEGATIVE_NUMBER = "음수는 허용되지 않습니다.";

    public static final String EMPTY_CUSTOM_DELIMITER = "커스텀 구분자는 빈 문자열일 수 없습니다.";
    public static final String INVALID_CUSTOM_DELIMITER_SYNTAX = "커스텀 구분자 형식이 잘못되었습니다.";


    private ErrorMessage() {
    }
}
