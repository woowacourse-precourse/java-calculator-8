package calculator;

public class DelimiterParser {

    private static final String CUSTOM_PREFIX = "//";
    private static final String DEFAULT_DELIMITERS = ",|:";

    public String parseDelimiter(String input) {
        if (input.startsWith(CUSTOM_PREFIX)) {
            int newlineIndex = findNewlineIndex(input);
            if (newlineIndex == -1) {
                // 개행이 없으면 커스텀 구분자 형식이 아니므로 기본 구분자
                return DEFAULT_DELIMITERS;
            }
            return input.substring(2, newlineIndex);
        }
        return DEFAULT_DELIMITERS;
    }

    public String extractNumbersPart(String input) {
        if (input.startsWith(CUSTOM_PREFIX)) {
            int newlineIndex = findNewlineIndex(input);
            if (newlineIndex == -1) {
                // 커스텀 구분자 구문이 올바르지 않으면 그대로 반환
                return input;
            }
            int offset = isLiteralNewline(input) ? 2 : 1; // "\\n"이면 2글자
            return input.substring(newlineIndex + offset);
        }
        return input;
    }

    // ------------------------------------------------------------------------

    /** 실제 개행(\n) 또는 리터럴 \\n 중 하나를 찾음 */
    private int findNewlineIndex(String input) {
        int idx = input.indexOf("\n");
        if (idx == -1) {
            idx = input.indexOf("\\n");
        }
        return idx;
    }

    /** "\\n" 리터럴을 포함하는지 확인 */
    private boolean isLiteralNewline(String input) {
        return input.contains("\\n") && !input.contains("\n");
    }
}