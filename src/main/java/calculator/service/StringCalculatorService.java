package calculator.service;

import calculator.domain.vo.Delimiter;
import calculator.domain.vo.Expression;
import calculator.domain.Numbers;
import calculator.util.StringSplitter;

public class StringCalculatorService {

    public int calculate(final String input) {
        Expression expression = new Expression(input);

        if (expression.isEmpty()) {
            return 0;
        }

        Delimiter delimiter = Delimiter.of(expression);
        String[] tokens = StringSplitter.split(expression, delimiter);
        Numbers numbers = new Numbers(tokens);

        return numbers.sum();
    }
}
