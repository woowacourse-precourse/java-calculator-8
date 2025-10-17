package calculator.presentation;

import calculator.application.StringAddService;
import calculator.domain.Calculator;
import calculator.presentation.view.InputView;
import calculator.presentation.view.OutputView;

public class CalculatorController {

    private final StringAddService service;

    public CalculatorController() {
        this.service = new StringAddService(new Calculator());
    }

    public void run() {
        String input = InputView.readInput();
        int result = service.add(input);
        OutputView.printResult(result);
    }
}