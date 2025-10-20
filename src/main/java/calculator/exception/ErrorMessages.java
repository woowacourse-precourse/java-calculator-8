package calculator.exception;

/**
 * 예외 발생 시 사용하는 에러 메시지를 상수로 정의한 클래스입니다.
 */
public final class ErrorMessages {
    public static final String POSITIVE_NUMBER_ONLY = "양수만 입력할 수 있습니다.";
    public static final String OUT_OF_INTEGER_RANGE = "계산 결과가 정수 범위를 벗어났습니다.";
    public static final String INVALID_CUSTOM_DELIMITER_FORMAT = "커스텀 구분자가 올바르게 설정되지 않았습니다.";
    public static final String INVALID_CUSTOM_DELIMITER = "구분자는 숫자이거나 두 글자 이상일 수 없습니다.";

    private ErrorMessages() {
    }
}
