package calculator.controller;

import calculator.model.Calculator;
import calculator.model.Expression;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;

    public CalculatorController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        String input = inputAddition();
        Expression expression = new Expression(input);
        Calculator calculator = new Calculator(expression);
        int result = calculator.calculate();
        outputView.printResult(result);
    }

    private String inputAddition() {
        return inputView.inputValue();
    }
}
