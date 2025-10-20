package calculator.parsing;

import java.util.regex.Pattern;

public class RegexFactory {
    private static final String defaultRegex = ",|:";

    public static RegexRecord getDefaultRegex() {
        return new RegexRecord(defaultRegex);
    }

    public static RegexRecord getCustomRegex(String delimiter) {
        validate(delimiter);
        return new RegexRecord(Pattern.quote(delimiter));
    }

    private static void validate(String delimiter) {
        if (delimiter == null || delimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
        }
        if (delimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 글자여야 합니다.");
        }
        if (Character.isDigit(delimiter.charAt(0))) {
            throw new IllegalArgumentException("숫자는 커스텀 구분자로 사용할 수 없습니다.");
        }
    }
}
