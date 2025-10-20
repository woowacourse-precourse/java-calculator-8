package calculator.model;

import java.util.ArrayList;
import java.util.List;

public class Extractor {
    private static final String[] STANDARD_DELIMITERS = {",", ":"};
    private static final String CUSTOM_DELIMITER_START_POINT = "//";
    private static final String CUSTOM_DELIMITER_END_POINT = "\\n";
    private static final int DELIMITER_POSITION_INDEX = 0;
    private static final int EXPRESSION_POSITION_INDEX = 1;

    private String customDelimiter;

    public List<Integer> extractNumbers(String expression){
        if (hasCustomDelimiter(expression)) {
            expression = extractCustomDelimiter(expression);
        }

        String[] expressionTokens = tokenizeExpression(expression);
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < expressionTokens.length; i++) {
            numbers.add(Integer.parseInt(expressionTokens[i]));
        }
        return numbers;
    }

    private boolean hasCustomDelimiter(String expression) {
        return expression.contains(CUSTOM_DELIMITER_START_POINT)
                && expression.contains(CUSTOM_DELIMITER_END_POINT);
    }

    private String extractCustomDelimiter(String expression) {
        expression = expression.replace(CUSTOM_DELIMITER_START_POINT, "");
        String[] splitParts = expression.split(CUSTOM_DELIMITER_END_POINT);
        customDelimiter = splitParts[DELIMITER_POSITION_INDEX];
        return splitParts[EXPRESSION_POSITION_INDEX];
    }

    public String[] tokenizeExpression(String expression) {;
        String delimiter = decideDelimiter();
        return expression.split(delimiter);
    }

    private String decideDelimiter(){
        if (customDelimiter.isEmpty()){
            return String.join("|", STANDARD_DELIMITERS);
        }
        return customDelimiter;
    }
}
