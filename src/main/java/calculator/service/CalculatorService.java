package calculator.service;

import calculator.domain.StringCalculator;

public class CalculatorService {

    private final StringCalculator stringCalculator = new StringCalculator();

    public int calculate(String input) {
        return stringCalculator.add(input);
    }
}