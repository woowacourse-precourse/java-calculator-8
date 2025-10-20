package calculator.model.value;

import java.util.Collections;
import java.util.List;

public record Operands(List<Integer> values) {

    public Operands(List<Integer> values) {
        validate(values);
        this.values = Collections.unmodifiableList(values);
    }

    private void validate(List<Integer> values) {
        for (int value : values) {
            if (value <= 0) {
                throw new IllegalArgumentException("양수만 허용됩니다: " + value);
            }
        }
    }

    public int sum() {
        return values.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
}
