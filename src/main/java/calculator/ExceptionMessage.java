package calculator;

public class ExceptionMessage {
    public static final String INCORRECT_INPUT_FORMAT = "올바르지 않은 형식 입력입니다.";
    public static final String INCORRECT_NUMBER_FORMAT = "0 또는 선행 0이 포함된 숫자는 사용할 수 없습니다.";
    public static final String BASIC_DELIMITER_NOT_ALLOWED = "기본 구분자는 커스텀 구분자로 사용할 수 없습니다.";

    public static final String INPUT_OVERFLOW = "입력은 int 범위를 초과할 수 없습니다.";
    public static final String SUM_OVERFLOW = "합계가 int 범위를 초과하였습니다.";

    private ExceptionMessage() {
    }
}
