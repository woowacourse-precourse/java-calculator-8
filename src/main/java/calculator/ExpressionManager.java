package calculator;

import java.util.ArrayList;
import java.util.List;

public class ExpressionManager {
    private static final String DELIMITER_REGEX = "[,:]";
    private static final String CUSTOM_DELIMITER_COMMAND_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_COMMAND_POSTFIX = "\\n";
    private static final String CUSTOM_DELIMITER_COMMAND_REGEX = "";

    public static List<Integer> parseStringToNumbers(String rawExpression) {
        List<Integer> numbers = new ArrayList<>();

        if (hasCustomDelimiter(rawExpression)) {
        }

        return numbers;
    }

    private static boolean hasCustomDelimiter(String rawExpression) {
        return rawExpression.startsWith(CUSTOM_DELIMITER_COMMAND_PREFIX)
                && rawExpression.contains("\\n");
    }

    private static List<String> tokenize(String rawExpression) {
        return List.of(rawExpression.split(DELIMITER_REGEX));
    }
}
