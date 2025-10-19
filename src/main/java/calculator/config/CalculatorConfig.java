package calculator.config;

/**
 * 계산기 관련 설정값들을 관리한다.
 */
public class CalculatorConfig {
    // 구분자 관련 상수
    public static final String CUSTOM_DELIMITER_PREFIX = "//";
    public static final String CUSTOM_DELIMITER_SUFFIX = "\\n";
    public static final String[] BASE_SEPARATORS = {",", ":"};
    
    // 입력 관련 상수
    public static final String ADDITION_INPUT_PROMPT = "덧셈할 문자열을 입력해 주세요.";
    public static final String RESULT_OUTPUT_FORMAT = "결과 : ";
}
