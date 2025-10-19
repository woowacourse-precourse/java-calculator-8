package calculator;

import java.math.BigInteger;

public class CalculatorController {
    private final Calculator calculator;
    private final InputView inputView;
    private final OutputView outputView;

    public CalculatorController(Calculator calculator, InputView inputView, OutputView outputView) {
        this.calculator = calculator;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String userInput = readExpression();

        Numbers numbers = ExpressionManager.parseUserInputToNumbers(userInput);
        BigInteger result = calculator.operate(numbers);
        outputView.printResult(result);
    }

    private String readExpression() {
        outputView.requestExpression();
        return inputView.readLine();
    }
}
