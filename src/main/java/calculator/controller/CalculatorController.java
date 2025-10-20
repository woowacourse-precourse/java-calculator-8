package calculator.controller;

import calculator.model.Adder;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;
    private final Adder adder;

    public CalculatorController(InputView inputView, OutputView outputView, Adder adder) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.adder = adder;
    }

    public void runBasicAddition() {
        String input = inputView.readExpression();
        int result = adder.sumByWhitespace(input);
        outputView.printResult(result);
    }
}