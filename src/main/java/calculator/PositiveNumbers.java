package calculator;

import java.util.List;

public class PositiveNumbers {

    private final List<String> values;

    public PositiveNumbers(List<String> values) {
        this.values = values;
    }

    public static PositiveNumbers createDefault() {
        return new PositiveNumbers(List.of("0"));
    }

    public static PositiveNumbers create(String[] values) {
        return new PositiveNumbers(List.of(values));
    }

    public List<String> getValues() {
        return values;
    }
}
