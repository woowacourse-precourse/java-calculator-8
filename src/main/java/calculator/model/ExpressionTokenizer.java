package calculator.model;

public class ExpressionTokenizer {

    private static final String SPLIT_REGEX_PREFIX = "[";
    private static final String SPLIT_REGEX_SUFFIX = "]";

    public String[] getOperands(String expression, String operators) {
        return expression.split(SPLIT_REGEX_PREFIX + operators + SPLIT_REGEX_SUFFIX);
    }
}
