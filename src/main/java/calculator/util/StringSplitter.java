package calculator.util;

import calculator.domain.Delimiter;
import calculator.domain.Expression;

import java.util.Arrays;

public class StringSplitter {
    private static final String CUSTOM_DELIMITER_SUFFIX = "\n";

    private StringSplitter() {
    }

    public static String[] split(final Expression expression, final Delimiter delimiter) {
        if (expression.isEmpty()) {
            return new String[0];
        }

        String targetString = extractTargetString(expression);
        validateDelimiterPosition(targetString);

        String[] tokens = targetString.split(delimiter.getPattern());

        validateTokens(tokens);
        return tokens;
    }

    private static void validateDelimiterPosition(final String targetString) {
        if (targetString.endsWith(",") || targetString.endsWith(":")) {
            throw new IllegalArgumentException("구분자로 끝날 수 없습니다.");
        }
        if (targetString.contains(",,") || targetString.contains("::") || targetString.contains(",:")
                || targetString.contains(":,")) {
            throw new IllegalArgumentException("연속된 구분자는 사용할 수 없습니다.");
        }
    }

    private static String extractTargetString(final Expression expression) {
        if (expression.hasCustomDelimiter()) {
            String value = normalizeNewline(expression.getValue());
            int numberStartIndex = value.indexOf(CUSTOM_DELIMITER_SUFFIX) + 1;
            return value.substring(numberStartIndex);
        }
        return expression.getValue();
    }

    private static String normalizeNewline(final String value) {
        return value.replace("\\n", "\n");
    }

    private static void validateTokens(final String[] tokens) {
        for (String token : tokens) {
            if (token.isEmpty()) {
                throw new IllegalArgumentException("빈 토큰이 존재합니다. 잘못된 구분자 사용입니다.");
            }
        }
    }
}