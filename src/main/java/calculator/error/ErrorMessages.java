package calculator.error;

public class ErrorMessages {
    private static final String ERROR_PREFIX = "[ERROR] ";

    public static final String INPUT_NULL = ERROR_PREFIX + "입력이 null입니다.";
    public static final String INVALID_CUSTOM_DELIMITER = ERROR_PREFIX + "커스텀 구분자 형식이 잘못되었습니다.";
    public static final String INVALID_SEPARATOR_FORMAT = ERROR_PREFIX + "구분자 형식이 잘못되었습니다.";
    public static final String EMPTY_TOKEN = ERROR_PREFIX + "구분자 연속 사용 등으로 빈 값이 포함되었습니다.";
    public static final String NON_POSITIVE_NUMBER = ERROR_PREFIX + "음수는 허용되지 않습니다";
    public static final String INVALID_NUMBER = ERROR_PREFIX + "숫자가 아닌 값이 포함되었습니다";




    private ErrorMessages() {

    }
}
