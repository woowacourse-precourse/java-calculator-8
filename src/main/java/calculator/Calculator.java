package calculator;

import java.util.List;

public class Calculator {

    private final Validator validator;
    private final StringParser stringParser;

    public Calculator(Validator validator, StringParser stringParser) {
        this.validator = validator;
        this.stringParser = stringParser;
    }

    public int calculate(String input) {
        validator.validateNotNull(input);

        if (validator.isEmpty(input)) {
            return 0;
        }

        validator.validateCustomDelimiterFormat(input);

        List<Integer> numbers = stringParser.split(input);

        for (int number : numbers) {
            validator.validatePositive(number);
        }

        return sum(numbers);
    }

    private int sum(List<Integer> numbers) {
        int result = 0;
        for (int number : numbers) {
            result += number;
        }
        return result;
    }
}