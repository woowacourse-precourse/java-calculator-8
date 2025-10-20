package calculator.controller;

import calculator.model.service.ExpressionCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;
    private final ExpressionCalculator calculator;

    public CalculatorController(InputView inputView, OutputView outputView, ExpressionCalculator calculator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.calculator = calculator;
    }

    public void run() {
        try {
            outputView.printPrompt();
            String input = inputView.readExpression();
            int result = calculator.calculate(input);
            outputView.printResult(result);
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
            throw e;
        }
    }
}
