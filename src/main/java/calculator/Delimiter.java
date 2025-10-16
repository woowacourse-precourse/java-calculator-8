package calculator;

/**
 * 구분자를 추출하고 관리하는 클래스.
 */
public class Delimiter {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\n";
    private static final String DEFAULT_DELIMITER = ",|:";

    /**
     * 입력 문자열에서 구분자를 추출한다.
     * 커스텀 구분자가 있으면 기본 구분자와 함께 반환하고,없으면 기본 구분자만 반환한다.
     *
     * @param input 구분자 정보를 포함한 입력 문자열
     * @return 정규식 형태의 구분자 문자열
     */
    public static String extract(String input) {
        if (hasCustomDelimiter(input)) {
            String customDelimiter = extractCustomDelimiter(input);
            return DEFAULT_DELIMITER + "|" + customDelimiter;
        }
        return DEFAULT_DELIMITER;
    }

    private static boolean hasCustomDelimiter(String input) {
        return input.startsWith(CUSTOM_DELIMITER_PREFIX);
    }

    private static String extractCustomDelimiter(String input) {
        int delimiterEndIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        return input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterEndIndex);
    }
}