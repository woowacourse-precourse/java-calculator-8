package calculator.exception;

public class ErrorMessage {

    public static final String EMPTY_INPUT = "입력 값이 없습니다.";
    public static final String NEGATIVE_NUMBER = "음수는 입력할 수 없습니다: ";
    public static final String NOT_A_NUMBER = "숫자가 아닌 값이 포함되어 있습니다: ";
    public static final String INVALID_CUSTOM_FORMAT = "커스텀 구분자 형식이 올바르지 않습니다.";
    public static final String EMPTY_DELIMITER = "커스텀 구분자가 비어있습니다.";

    private ErrorMessage() {
    }
}
