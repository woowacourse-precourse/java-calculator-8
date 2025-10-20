package calculator;

import java.util.List;

public class Calculator {

    private final Validator validator;
    private final StringParser stringParser;

    public Calculator(Validator validator, StringParser stringParser) {
        this.validator = validator;
        this.stringParser = stringParser;
    }

    public double calculate(String input) {
        validator.validateNotNull(input);

        if (validator.isEmpty(input)) {
            return 0;
        }

        validator.validateCustomDelimiterFormat(input);

        if (stringParser.hasCustomDelimiter(input)) {
            String customDelimiter = stringParser.extractCustomDelimiter(input);
            validator.validateDelimiterCharacter(customDelimiter);
        }

        List<Double> numbers = stringParser.split(input);

        for (double number : numbers) {
            validator.validatePositive(number);
        }

        return sum(numbers);
    }

    private double sum(List<Double> numbers) {
        double result = 0;
        for (double number : numbers) {
            result += number;
        }
        return result;
    }
}