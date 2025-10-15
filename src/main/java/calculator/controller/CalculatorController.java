package calculator.controller;

import calculator.service.CalculatorService;
import calculator.service.StringService;
import calculator.view.CalculatorView;

public class CalculatorController {

    private final CalculatorView calculatorView;
    private final StringService stringService;
    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorView calculatorView, StringService stringService, CalculatorService calculatorService) {
        this.calculatorView = calculatorView;
        this.stringService = stringService;
        this.calculatorService = calculatorService;
    }

    public void run() {
        String input = calculatorView.getInput();
        calculatorView.printResult(calculatorService.sumOfNumbers(stringService.getNumbersFromString(input)));
    }
}
