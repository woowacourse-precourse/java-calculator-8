package calculator.model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public final class Numbers {

    private final List<BigDecimal> values;

    private Numbers(final List<BigDecimal> values) {
        this.values = List.copyOf(values);
    }

    public static Numbers of(final List<BigDecimal> values) {
        Objects.requireNonNull(values, "values must not be null");
        return new Numbers(values);
    }

    public List<BigDecimal> values() {
        return values;
    }

    public BigDecimal sum() {
        return values.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public String toString() {
        return "Numbers" + values;
    }
}
