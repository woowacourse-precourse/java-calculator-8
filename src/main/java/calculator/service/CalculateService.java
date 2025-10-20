package calculator.service;

import calculator.domain.Expression;
import calculator.domain.Operand;
import calculator.util.OperandParser;

public class CalculateService {

    public CalculateService() {
    }

    public int calculate(String input) {
        Expression expression = Expression.from(input);
        if (expression.value().isEmpty()) {
            return 0;
        }

        return OperandParser.parseOperands(expression.value()).stream()
                .mapToInt(Operand::value)
                .sum();
    }
}
