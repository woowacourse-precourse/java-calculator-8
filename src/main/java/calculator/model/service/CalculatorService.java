package calculator.model.service;

import calculator.model.domain.Calculator;
import calculator.model.domain.Delimiters;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CalculatorService {
    private final Calculator calculator = new Calculator();

    public int calculate(String input) {
        if (isNullOrEmpty(input)) {
            return 0;
        }

        Delimiters delimiters = new Delimiters();
        String numberString = delimiters.extractCustomDelimiter(input);
        
        List<String> numbers = parseNumbers(numberString, delimiters.getDelimiterPattern());
        
        return calculator.sum(numbers);
    }

    private boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }

    private List<String> parseNumbers(String input, String delimiterPattern) {
        List<String> numbers = new ArrayList<>();
        String[] tokens = input.split(delimiterPattern);

        numbers.addAll(Arrays.asList(tokens));
        
        return numbers;
    }
}
