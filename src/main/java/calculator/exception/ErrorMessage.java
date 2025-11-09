package calculator.exception;

public final class ErrorMessage {

    public static final String INVALID_DELIMITER_FORMAT = "커스텀 구분자 형식이 올바르지 않습니다.";
    public static final String INVALID_DELIMITER_LENGTH = "구분자는 1글자여야 합니다.";

    public static final String INVALID_NUMBER_FORMAT = "올바른 숫자 형식이 아닙니다.";
    public static final String ONLY_POSITIVE_NUMBER_ALLOWED = "양의 정수만 입력할 수 있습니다.";

    private ErrorMessage() {}
}
