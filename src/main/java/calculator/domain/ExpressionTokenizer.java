package calculator.domain;

import java.util.Arrays;

public final class ExpressionTokenizer {

    public ExpressionTokens tokenize(String expression, DelimiterRule rule) {
        String[] split = expression.split(rule.splitRegex(), -1);
        return new ExpressionTokens(Arrays.stream(split)
            .map(String::trim)
            .toList());
    }
}
