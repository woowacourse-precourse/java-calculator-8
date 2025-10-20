package calculator.util;

import static calculator.util.Constants.CUSTOM_DELIMITER_PREFIX;
import static calculator.util.Constants.CUSTOM_DELIMITER_SUFFIX;
import static calculator.util.Constants.DEFAULT_CUSTOM_DELIMITER_END_IDX;
import static calculator.util.Constants.MINUS;
import static calculator.util.Constants.NUMBER_REGEX;
import static calculator.util.Exceptions.CUSTOM_DELIMITER_NOT_ENDS;
import static calculator.util.Exceptions.EMPTY_CUSTOM_DELIMITER;
import static calculator.util.Exceptions.INVALID_EXPRESSION;
import static calculator.util.Exceptions.WRONG_CUSTOM_DELIMITER;

public class Validations {
    private static final String[] RESERVED_WORDS = {CUSTOM_DELIMITER_PREFIX, CUSTOM_DELIMITER_SUFFIX, MINUS, ",", ":"};

    public static void validateCustomDelimiter(String delimiter) {
        if (delimiter.isEmpty()) {
            throw new IllegalArgumentException(EMPTY_CUSTOM_DELIMITER.getMsg());
        }

        for (String reserved : RESERVED_WORDS) {
            if (delimiter.contains(reserved) || delimiter.matches(NUMBER_REGEX)) {
                throw new IllegalArgumentException(WRONG_CUSTOM_DELIMITER.getMsg());
            }
        }
    }

    public static void validateExpressionContent(String expression, String[] delimiters) {
        if (expression.isEmpty()) {
            return;
        }

        StringBuilder regexBuilder = new StringBuilder("[0-9");
        for (String d : delimiters) {
            regexBuilder.append("\\").append(d);
        }
        regexBuilder.append("]*");

        if (!expression.matches(regexBuilder.toString())) {
            throw new IllegalArgumentException(INVALID_EXPRESSION.getMsg());
        }
    }

    public static void validateCustomDelimiterEnd(int endIdx) {
        if (endIdx == DEFAULT_CUSTOM_DELIMITER_END_IDX) {
            throw new IllegalArgumentException(CUSTOM_DELIMITER_NOT_ENDS.getMsg());
        }
    }
}
