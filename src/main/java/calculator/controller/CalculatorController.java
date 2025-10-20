package calculator.controller;

import calculator.domain.ExpressionParser;
import calculator.view.AdditionInput;
import calculator.view.Output;

import java.math.BigInteger;
import java.util.List;

public class CalculatorController {

    private final AdditionInput additionInput = new AdditionInput();
    private final Output output = new Output();
    private final ExpressionParser parser = new ExpressionParser();

    public void run() {
        try {
            String expression = additionInput.readExpression();
            List<BigInteger> numbers = parser.parse(expression);

            ///  TODO: Calculator에서 합산 결과를 반환하도록 기능 추가
            output.printResult(BigInteger.valueOf(0));
        } catch (IllegalArgumentException e) {
            output.printError(e.getMessage());
        }
    }
}
