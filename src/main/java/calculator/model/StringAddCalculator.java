package calculator.model;

import java.util.List;

public class StringAddCalculator {

    public int calculate(String input) {
        InputValidator.validate(input);
        List<Integer> numbers = new InputParser().parse(input);
        return sum(numbers);
    }

    private int sum(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
}