package calculator.model;

import java.util.regex.Pattern;

public class ExpressionTokenizer {

    private static final String SPLIT_REGEX_PREFIX = "[";
    private static final String SPLIT_REGEX_SUFFIX = "]";

    public String[] getOperands(String expression, String operators) {
        String escapedOperators = Pattern.quote(operators);
        return expression.split(SPLIT_REGEX_PREFIX + escapedOperators + SPLIT_REGEX_SUFFIX);
    }
}
