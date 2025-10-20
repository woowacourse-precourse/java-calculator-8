package calculator;

public class Calculator {

    private final ExpressionParser parser = new ExpressionParser();

    public int calculate(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        ParsedExpression exp = parser.parse(input);
    }
}
