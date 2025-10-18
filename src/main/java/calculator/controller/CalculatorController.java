package calculator.controller;

import calculator.model.core.StringAddCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;
    private final StringAddCalculator calculator;

    public CalculatorController(InputView inputView, OutputView outputView, StringAddCalculator calculator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.calculator = calculator;
    }

    public void run() {
        String input = inputView.inputString();
        int result = calculator.calculate(input);
        outputView.printResultMessage(result);
    }
}
