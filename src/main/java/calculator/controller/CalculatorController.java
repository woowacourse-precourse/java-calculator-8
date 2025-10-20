package calculator.controller;

import calculator.model.Calculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;
    private final Calculator calculator;

    public CalculatorController() {
        inputView = new InputView();
        outputView = new OutputView();
        calculator = new Calculator();
    }

    public void run() {
        String input = inputView.read();
        try {
            int result = calculator.add(input);
            outputView.display(result);
        } catch (IllegalArgumentException e) {
            outputView.displayError(e.getMessage());
            throw e;
        }
    }
}