package calculator.service;

import calculator.domain.StringCalculator;

public class CalculatorService {

    public static int calculate(String input) {
        return StringCalculator.add(input);
    }
}