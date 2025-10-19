package calculator.controller;

import calculator.service.CalculatorService;

import java.util.List;

public class CalculatorControllerV1 implements CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorControllerV1(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @Override
    public Number getCalculateResult(List<Number> numbers) {

        return calculatorService.calculate(numbers);
    }
}
