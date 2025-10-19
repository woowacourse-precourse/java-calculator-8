package calculator.domain;

import java.util.List;

public final class Numbers {

    private final List<PositiveNumber> values;

    private Numbers(List<PositiveNumber> values) {
        this.values = List.copyOf(values);
    }

    public static Numbers fromTokens(List<String> tokens) {
        return new Numbers(tokens.stream()
            .map(PositiveNumber::from)
            .toList());
    }

    public int sum() {
        return values.stream()
            .mapToInt(PositiveNumber::value)
            .sum();
    }
}
