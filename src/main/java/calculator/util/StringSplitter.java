package calculator.util;

import calculator.domain.vo.Delimiter;
import calculator.domain.vo.Expression;

import static calculator.domain.DelimiterConstants.CUSTOM_DELIMITER_SUFFIX;

public class StringSplitter {

    private StringSplitter() {
    }

    public static String[] split(final Expression expression, final Delimiter delimiter) {
        if (expression.isEmpty()) {
            return new String[0];
        }

        String targetString = extractTargetString(expression);
        delimiter.validateTextFormat(targetString);

        String[] tokens = targetString.split(delimiter.getPattern());

        validateTokens(tokens);
        return tokens;
    }

    private static String extractTargetString(final Expression expression) {
        if (expression.hasCustomDelimiter()) {
            String normalizedValue = expression.getNormalizedValue();
            int numberStartIndex = normalizedValue.indexOf(CUSTOM_DELIMITER_SUFFIX) + 1;
            return normalizedValue.substring(numberStartIndex);
        }
        return expression.getValue();
    }

    private static void validateTokens(final String[] tokens) {
        for (String token : tokens) {
            if (token.isEmpty()) {
                throw new IllegalArgumentException("빈 토큰이 존재합니다. 잘못된 구분자 사용입니다.");
            }
        }
    }
}