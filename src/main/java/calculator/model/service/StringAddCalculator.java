package calculator.model.service;

import static calculator.common.constant.CalculatorConstant.DEFAULT_VALUE;

import calculator.common.delimiter.StringSplitter;
import calculator.model.domain.Operands;

import java.util.List;


public class StringAddCalculator implements ExpressionCalculator {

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
