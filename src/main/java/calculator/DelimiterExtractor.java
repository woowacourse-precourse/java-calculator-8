package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterExtractor {
    private static final String DELIMITER_REGEX = "^//(.+?)\\\\n"; // 커스텀 구분자 감지
    private static final String DEFAULT_DELIMITERS = ",:";

    private final Matcher delimiterMatcher;
    private final boolean customDelimiterFound;
    private final String input;

    public DelimiterExtractor(String input) {
        this.input = input;
        Pattern pattern = Pattern.compile(DELIMITER_REGEX);
        this.delimiterMatcher = pattern.matcher(input);
        this.customDelimiterFound = this.delimiterMatcher.find();
    }

    // 커스텀 구분자 + 기본 구분자 반환
    public String initDelimiters() {
        if (!customDelimiterFound) {
            return DEFAULT_DELIMITERS;
        }

        String customDelimiter = delimiterMatcher.group(1);

        if (customDelimiter == null || customDelimiter.trim().isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어있습니다.");
        }

        if (customDelimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 글자여야 합니다.");
        }

        return DEFAULT_DELIMITERS + customDelimiter;
    }

    // 순수 숫자만 반환
    public String initNumbersString() {
        if (!customDelimiterFound) {
            return input;
        }
        return input.substring(delimiterMatcher.end());
    }
}
