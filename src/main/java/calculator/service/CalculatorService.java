package calculator.service;

import calculator.model.StringCalculator;
import calculator.validator.InputValidator;
import parser.InputParser;

import java.util.List;

public class CalculatorService {
    private final InputValidator validator;
    private final InputParser parser;
    private final StringCalculator calculator;

    public CalculatorService(InputValidator validator, InputParser parser, StringCalculator calculator) {
        this.validator = validator;
        this.parser = parser;
        this.calculator = calculator;
    }

    public int calculateSum(String input) {
        validator.validate(input);
        List<String> tokens = parser.parse(input);
        if (tokens.isEmpty()) return 0;
        return calculator.add(tokens);
    }
}