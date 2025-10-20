package calculator.model;

public class Calculator {
    private final Expression expression;

    public Calculator(Expression expression) {
        this.expression = expression;
    }

    public int calculate() {
        String actual = expression.getActualExpression();

        if (actual.isEmpty()) {
            return 0;
        }

        String regex = String.join("|", expression.getDelimiters());
        String[] numbers = actual.split(regex);

        int sum = 0;
        for (String numStr : numbers) {
            if (numStr.isEmpty()) {
                continue;
            }
            try {
                sum += Integer.parseInt(numStr);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
            }
        }
        return sum;
    }
}
