package calculator.util;

import calculator.controller.CalculateController;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorRunner {
    private final CalculateController calculateController;

    public CalculatorRunner() {
        this.calculateController = new CalculateController();
    }

    public void run() {
        String input = InputView.readExpression();
        OutputView.printResult(calculateController.getSum(input));
    }
}
