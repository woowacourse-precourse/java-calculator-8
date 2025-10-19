package calculator.controller;

import calculator.service.CalculatorService;

import java.util.List;

public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    public long getCalculateResult(List<Long> numbers) {

        return calculatorService.calculate(numbers);

    }
}
