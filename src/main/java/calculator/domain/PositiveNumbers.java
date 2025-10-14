package calculator.domain;

import java.util.List;

public class PositiveNumbers {

    private final List<PositiveNumber> value;

    public PositiveNumbers(final List<String> input) {
        this.value = createNumbers(input);
    }

    public double sum() {
        return value.stream()
                .mapToDouble(PositiveNumber::getValue)
                .sum();
    }

    private List<PositiveNumber> createNumbers(final List<String> input) {
        return input.stream()
                .map(PositiveNumber::new)
                .toList();
    }

    public List<PositiveNumber> getValue() {
        return value;
    }
}
