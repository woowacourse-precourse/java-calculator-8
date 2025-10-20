package calculator.model;

import java.util.ArrayList;
import java.util.List;

public class Extractor {
    private static final String[] STANDARD_DELIMITERS = {",", ":"};
    private static final String CUSTOM_DELIMITER_START_POINT = "//";
    private static final String CUSTOM_DELIMITER_END_POINT = "\\n";
    private static final String SPLIT_POINT = "\\\\n";
    private static final int DELIMITER_POSITION_INDEX = 0;
    private static final int EXPRESSION_POSITION_INDEX = 1;

    private String customDelimiter;

    public List<Integer> extractNumbers(String expression) {
        expression = preprocessExpression(expression);
        String[] expressionTokens = tokenizeExpression(expression);

        List<Integer> numbers = new ArrayList<>();
        for (String token : expressionTokens) {
            int number = convertToNumber(token.trim());
            numbers.add(number);
        }

        return numbers;
    }

    private String preprocessExpression(String expression) {
        if (expression.contains(CUSTOM_DELIMITER_START_POINT)
                && expression.contains(CUSTOM_DELIMITER_END_POINT)) {
            return extractCustomDelimiter(expression);
        }
        return expression;
    }

    private String extractCustomDelimiter(String expression) {
        expression = expression.replace(CUSTOM_DELIMITER_START_POINT, "");
        String[] splitParts = expression.split(SPLIT_POINT);
        customDelimiter = splitParts[DELIMITER_POSITION_INDEX];
        return splitParts[EXPRESSION_POSITION_INDEX];
    }

    private String[] tokenizeExpression(String expression) {
        String delimiter;
        if (customDelimiter == null) {
            delimiter = String.join("|", STANDARD_DELIMITERS);
        } else {
            delimiter = customDelimiter;
        }
        return expression.split(delimiter);
    }

    private int convertToNumber(String token) {
        if (token.isEmpty()) return 0;

        int number = isNumber(token);
        isPositiveNumber(number);
        return number;
    }

    private Integer isNumber(String token) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] : 숫자가 아닌 문자가 포함되어 있습니다. " + token);
        }
    }

    private void isPositiveNumber(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("[ERROR] 음수는 입력할 수 없습니다: " + number);
        }
    }
}
