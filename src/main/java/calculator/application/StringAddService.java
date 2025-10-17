package calculator.application;

import calculator.domain.Calculator;
import java.util.Arrays;
import java.util.List;

public class StringAddService {

    private final Calculator calculator;

    public StringAddService(Calculator calculator) {
        this.calculator = calculator;
    }

    public int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        List<Integer> numbers = parseInput(input);
        return calculator.add(numbers);
    }

    private List<Integer> parseInput(String input) {
        String trimmedInput = input.trim();
        String[] tokens = trimmedInput.split("[,:]");
        return Arrays.stream(tokens)
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }
}
