package calculator.model;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Delimiter {

    private final String CUSTOM_START_DELIMITER = "//";
    private final String CUSTOM_END_DELIMITER = "\\n";
    private final String BASIC_SEPARATORS_REGEX = ",|:";

    public String extractCalculatePart(String expression) {
        if (hasCustomDelimiter(expression)) {
            return expression.substring(expression.indexOf(CUSTOM_END_DELIMITER) + CUSTOM_END_DELIMITER.length());
        }
        return expression;
    }

    public Optional<String> extractCustomDelimiter(String expression) {
        if (isIncorrectCustomDelimiter(expression)) {
            throw new IllegalArgumentException(String.format("[%s] 커스텀 연산자 표현식이 올바르지 않습니다.", expression));
        }
        if (!hasCustomDelimiter(expression)) {
            return Optional.empty();
        }

        String customOperator = expression.substring(CUSTOM_START_DELIMITER.length(),
                expression.indexOf(CUSTOM_END_DELIMITER));
        return Optional.of(customOperator);
    }

    public List<String> split(String calculatePart,String customDelimiter) {
        String regex = getSeparatorRegex(customDelimiter);
        String[] stringNumber = calculatePart.split(regex);

        return Arrays.stream(stringNumber)
                .toList();
    }

    private boolean isIncorrectCustomDelimiter(String expression) {
        boolean hasStart = expression.contains(CUSTOM_START_DELIMITER);
        boolean hasEnd = expression.contains(CUSTOM_END_DELIMITER);

        boolean isBasicCase = !hasStart && !hasEnd;
        boolean isCorrectCustomCase = hasStart && hasEnd &&
                (expression.indexOf(CUSTOM_START_DELIMITER) < expression.indexOf(CUSTOM_END_DELIMITER));

        if (isBasicCase || isCorrectCustomCase) {
            return false;
        }

        return true;
    }

    private boolean hasCustomDelimiter(String expression) {
        return expression.contains(CUSTOM_START_DELIMITER) &&
                expression.contains(CUSTOM_END_DELIMITER);
    }

    private String getSeparatorRegex(String customDelimiter) {
        if(customDelimiter.isEmpty()) {
            return BASIC_SEPARATORS_REGEX;
        }
        return  BASIC_SEPARATORS_REGEX + "|" + customDelimiter;
    }

}
