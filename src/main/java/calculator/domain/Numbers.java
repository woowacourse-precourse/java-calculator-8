package calculator.domain;

import java.util.List;

public class Numbers {
    private final List<Double> numbers;

    public Numbers(List<Double> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Double> numbers) throws IllegalArgumentException {
        if (numbers.stream().anyMatch(number -> number < 0.0)) {
            throw new IllegalArgumentException("음수 금지");
        }
    }

    public double sum() {
        return numbers.stream()
                .mapToDouble(Double::doubleValue)
                .sum();
    }
}