package calculator.controller;

import calculator.service.CalculatorService;
import calculator.service.InputService;
import calculator.view.CalculatorView;
import java.util.List;

public class CalculatorController {

    private final CalculatorView calculatorView;
    private final CalculatorService calculatorService;
    private final InputService inputService;

    public CalculatorController(CalculatorView calculatorView, CalculatorService calculatorService,
                                InputService inputService) {
        this.calculatorView = calculatorView;
        this.calculatorService = calculatorService;
        this.inputService = inputService;
    }

    public void run() {
        String input = calculatorView.getInput();
        List<Integer> numbers = inputService.getNumbers(input);
        int result = calculatorService.sumOfNumbers(numbers);
        calculatorView.printResult(result);
    }
}
