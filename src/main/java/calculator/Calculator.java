package calculator;

import java.util.List;

public class Calculator {

    private final ExpressionParser parser = new ExpressionParser();

    public int calculate(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        ParsedExpression exp = parser.parse(input);
        String[] tokens = tokenize(exp.payload(), exp.delimiters());
    }

    String[] tokenize(String payload, List<String> delimiters) {
        String regex = String.join("|", delimiters);
        return payload.split(regex, -1);
    }
}
