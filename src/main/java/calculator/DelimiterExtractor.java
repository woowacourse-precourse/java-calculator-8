package calculator;

public class DelimiterExtractor {

    private static final String DEFAULT_DELIMITER_REGEX = "[,:]";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\n";

    // 커스텀 구분자를 추출 후 최종 정규식 반환
    public String extractDelimiterRegex(String text) {
        if (text == null || text.isEmpty()) {
            return DEFAULT_DELIMITER_REGEX;
        }

        if (isCustomDelimiterFormat(text)) {
            // 커스텀 구분자 추출
            String customDelimiter = text.substring(
                    CUSTOM_DELIMITER_PREFIX.length(),
                    text.indexOf(CUSTOM_DELIMITER_SUFFIX)
            );

            return DEFAULT_DELIMITER_REGEX + "|" + java.util.regex.Pattern.quote(customDelimiter);
        }

        return DEFAULT_DELIMITER_REGEX;
    }

    // 커스텀 구분자 형식 확인
    private boolean isCustomDelimiterFormat(String text) {
        return text.startsWith(CUSTOM_DELIMITER_PREFIX) && text.contains(CUSTOM_DELIMITER_SUFFIX);
    }

    // 커스텀 구분자 문자열 있을 때, 실제 숫자 문자열 시작하는 인덱스 반환
    public String extractNumbersText(String text) {
        if (text == null) {
            return "";
        }

        String normalizedText = text.replace("\\n", "\n");

        if (isCustomDelimiterFormat(normalizedText)) {
            return normalizedText.substring(normalizedText.indexOf(CUSTOM_DELIMITER_SUFFIX) + 1);
        }
        return normalizedText;
    }
}