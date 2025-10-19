package calculator;

import java.math.BigInteger;

public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;

    public CalculatorController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String userInput = readExpression();

        Numbers numbers = ExpressionManager.parseUserInputToNumbers(userInput);
        BigInteger result = numbers.sum();
        outputView.printResult(result);
    }

    private String readExpression() {
        outputView.requestExpression();
        String rawInput = inputView.readLine();
        return rawInput.strip();
    }
}
