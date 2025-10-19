package calculator.controller;

import calculator.model.service.CalculatorService;
import calculator.view.*;

public class CalculatorController {
    private final CalculatorService calculatorService = new CalculatorService();

    public void run() {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        String input = inputView.ReadInput();

        int result = calculatorService.calculate(input);

        outputView.printResult(result);
    }
}
