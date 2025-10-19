package calculator.model;

import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ExpressionTokenizer {

    private static final String DELIMITER_SEPARATOR = "|";

    public String[] getOperands(String expression, String operators) {
        String regex = buildRegex(operators);
        String[] tokens = expression.split(regex);
        return Arrays.stream(tokens)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);
    }

    private String buildRegex(String operators) {
        return operators.chars()
                .mapToObj(c -> Pattern.quote(String.valueOf((char) c)))
                .collect(Collectors.joining(DELIMITER_SEPARATOR));
    }
}
