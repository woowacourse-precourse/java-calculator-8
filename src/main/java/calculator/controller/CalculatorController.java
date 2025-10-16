package calculator.controller;

import calculator.service.CalculatorService;
import calculator.service.InputService;
import calculator.view.CalculatorView;

public class CalculatorController {

    private final CalculatorView calculatorView;
    private final InputService inputService;
    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorView calculatorView, InputService inputService, CalculatorService calculatorService) {
        this.calculatorView = calculatorView;
        this.inputService = inputService;
        this.calculatorService = calculatorService;
    }

    public void run() {
        String input = calculatorView.getInput();
        calculatorView.printResult(calculatorService.sumOfNumbers(inputService.getNumbers(input)));
    }
}
