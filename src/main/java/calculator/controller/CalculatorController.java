package calculator.controller;

import calculator.domain.Calculator;
import calculator.domain.ExpressionParser;
import calculator.view.AdditionInput;
import calculator.view.Output;

import java.math.BigInteger;
import java.util.List;

public class CalculatorController {

    private final AdditionInput additionInput = new AdditionInput();
    private final Output output = new Output();
    private final ExpressionParser parser = new ExpressionParser();
    private final Calculator calculator = new Calculator();

    public void run() {
        try {
            String expression = additionInput.readExpression();
            List<BigInteger> numbers = parser.parse(expression);
            output.printResult(calculator.sum(numbers));
        } catch (IllegalArgumentException e) {
            output.printError(e.getMessage());
        }
    }
}
