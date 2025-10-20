package calculator.model.service;

import calculator.model.splitter.StringSplitter;
import calculator.model.value.Operands;

import java.util.List;


public class StringAddCalculator implements ExpressionCalculator {

    private static final int DEFAULT_VALUE = 0;

    private final StringSplitter stringSplitter;

    public StringAddCalculator(StringSplitter stringSplitter) {
        this.stringSplitter = stringSplitter;
    }

    @Override
    public int calculate(String input) {
        if (input == null || input.isBlank()) {
            return DEFAULT_VALUE;
        }
        List<Integer> numbers = stringSplitter.split(input);
        Operands operands = new Operands(numbers);
        return operands.sum();
    }
}
