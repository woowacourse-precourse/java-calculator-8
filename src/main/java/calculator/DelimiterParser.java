package calculator;

public class DelimiterParser {

    private static final String CUSTOM_PREFIX = "//";
    private static final String DEFAULT_DELIMITERS = ",|:";

    public String parseDelimiter(String input) {
        if (input.startsWith(CUSTOM_PREFIX)) {
            int newlineIndex = input.indexOf("\n");
            if (newlineIndex == -1) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }
            return input.substring(2, newlineIndex);
        }
        return DEFAULT_DELIMITERS;
    }

    public String extractNumbersPart(String input) {
        if (input.startsWith(CUSTOM_PREFIX)) {
            int newlineIndex = input.indexOf("\n");
            if (newlineIndex == -1) {
                throw new IllegalArgumentException("잘못된 입력 형식입니다.");
            }
            return input.substring(newlineIndex + 1);
        }
        return input;
    }
}
