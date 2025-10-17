package calculator;

import calculator.ui.InputView;
import calculator.ui.OutputView;

public class CalculatorApp {
    private final InputView inputView;
    private final OutputView outputView;
    private final Calculator calculator;

    public CalculatorApp(InputView inputView,
                         OutputView outputView,
                         Parser parser) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.calculator = new Calculator(parser);
    }

    public void run() {
        String input = requestInput();
        NumberValue result = calculate(input);
        displayResult(result);
    }

    private String requestInput() {
        outputView.printAddInfoGuidance();
        return inputView.readExpression();
    }

    private NumberValue calculate(String input) {
        return calculator.addAll(input);
    }

    private void displayResult(NumberValue result) {
        outputView.printResultInfoGuidance(result);
    }
}
