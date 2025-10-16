package calculator.controller;

import calculator.service.CalculatorService;
import calculator.service.InputService;
import calculator.view.CalculatorView;

public class CalculatorController {

    private final CalculatorView calculatorView;

    public CalculatorController(CalculatorView calculatorView) {
        this.calculatorView = calculatorView;
    }

    public void run() {
        String input = calculatorView.getInput();
        calculatorView.printResult(CalculatorService.sumOfNumbers(InputService.getNumbers(input)));
    }
}
