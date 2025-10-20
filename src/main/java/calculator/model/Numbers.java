package calculator.model;

import java.util.List;

public class Numbers {

    private final List<Number> numbers;

    private Numbers(List<Number> numbers) {
        this.numbers = numbers;
    }

    public static Numbers from(List<String> values) {
        List<Number> numbers = values.stream()
                .map(Number::valueOf)
                .toList();
        return new Numbers(numbers);
    }

    public String sum() {
        return numbers.stream()
                .reduce(Number::add)
                .orElse(Number.ZERO)
                .getStringValue();
    }
}
