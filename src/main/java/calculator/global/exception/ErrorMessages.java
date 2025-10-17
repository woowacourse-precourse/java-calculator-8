package calculator.global.exception;

public final class ErrorMessages {
    private ErrorMessages() {}

    public static final String TOKEN_HAS_WHITESPACE = "토큰에 공백이 포함되어 있습니다.";
    public static final String EMPTY_TOKEN = "빈 토큰은 허용되지 않습니다.";
    public static final String NON_NUMERIC = "숫자만 입력할 수 있습니다.";
    public static final String NON_POSITIVE = "양의 정수만 입력할 수 있습니다.";
    public static final String DELIMITER_POSITION_ERROR = "구분자 배치가 잘못되었습니다.";
    public static final String CUSTOM_CONTAINS_WHITESPACE = "커스텀 구분자에 공백을 포함할 수 없습니다.";
    public static final String HEADER_ONLY = "커스텀 구분자 선언 후 숫자 본문이 없습니다.";
    public static final String CUSTOM_FORMAT_ERROR = "커스텀 구분자 형식이 잘못되었습니다.";

}