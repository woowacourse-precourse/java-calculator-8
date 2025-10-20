package calculator.controller;

import calculator.model.service.ExpressionCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorApplication {

    private final InputView inputView;
    private final OutputView outputView;
    private final ExpressionCalculator calculator;

    public CalculatorApplication(InputView inputView, OutputView outputView, ExpressionCalculator calculator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.calculator = calculator;
    }

    public void run() {
        outputView.printPrompt();
        String input = inputView.readExpression();
        int result = calculator.calculate(input);
        outputView.printResult(result);
    }
}
