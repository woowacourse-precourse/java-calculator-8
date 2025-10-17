package calculator.common.exception;

public abstract class ExceptionMessage {

    public static final String CANNOT_INPUT_NEGATIVE_INTEGER = "음수는 입력할 수 없습니다: ";
    public static final String CANNOT_INPUT_NULL = "null은 입력할 수 없습니다.";
    public static final String OVERFLOW_OCCURRED = "오버플로우 발생: %d + %d (int 범위 초과)";

    public static final String ONLY_DELIMITER_INPUT = "구분자만 입력되었습니다. 숫자를 입력해주세요.";
    public static final String INVALID_TOKEN = "숫자가 아닌 토큰: ";

    public static final String EMPTY_NUMBER_LIST = "숫자 목록이 비어 있습니다.";
}
