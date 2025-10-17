package calculator.application;

import calculator.domain.Calculator;
import java.util.Arrays;
import java.util.List;

public class StringAddService {

    private static final String DEFAULT_DELIMITERS_REGEX = "[,:]";

    private final Calculator calculator;

    public StringAddService(Calculator calculator) {
        this.calculator = calculator;
    }

    public int add(String input) {
        if (isBlank(input)) {
            return 0;
        }
        String normalized = normalize(input);
        String[] tokens = splitTokens(normalized);
        List<Integer> numbers = toIntegers(tokens);
        return calculator.add(numbers);
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private String normalize(String input) {
        return input.trim();
    }

    private String[] splitTokens(String input) {
        return input.split(DEFAULT_DELIMITERS_REGEX);
    }

    private List<Integer> toIntegers(String[] tokens) {
        return Arrays.stream(tokens)
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }
}