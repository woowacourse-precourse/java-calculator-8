package calculator.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class DelimiterExtractor {

    private static final Pattern CUSTOM_HEADER = Pattern.compile("^//(.)\\n(.*)$", Pattern.DOTALL);

    public DelimiterExtraction extract(String input) {
        String trimmed = input.trim();
        String normalized = trimmed.replace("\\n", "\n");

        if (!normalized.startsWith("//")) {
            return new DelimiterExtraction(normalized, DelimiterRule.defaults());
        }

        Matcher matcher = CUSTOM_HEADER.matcher(normalized);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("커스텀 구분자 문법 오류");
        }

        char customDelimiter = matcher.group(1).charAt(0);
        if (Character.isDigit(customDelimiter)) {
            throw new IllegalArgumentException("커스텀 구분자는 숫자일 수 없습니다.");
        }

        String expression = matcher.group(2);
        return new DelimiterExtraction(expression, DelimiterRule.withCustom(customDelimiter));
    }
}
