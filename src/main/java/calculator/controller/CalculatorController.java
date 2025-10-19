package calculator.controller;

import calculator.service.StringCalculatorService;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {
    private final StringCalculatorService service;

    public CalculatorController() {
        this.service = new StringCalculatorService();
    }

    public void run() {
        String input = InputView.readExpression();
        int result = service.calculate(input);
        OutputView.printResult(result);
    }
}
