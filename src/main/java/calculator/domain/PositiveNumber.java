package calculator.domain;

public class PositiveNumber {

    private static final int MINIMUM_VALUE = 0;

    private final double value;

    public PositiveNumber(final String input) {
        this.value = parseAndValidate(input);
    }

    private double parseAndValidate(final String input) {
        try {
            final double number = Double.parseDouble(input);

            if (number <= MINIMUM_VALUE) {
                throw new IllegalArgumentException("숫자는 양수만 가능합니다: " + input);
            }
            return number;
        } catch (final NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형식이 아닙니다: " + input);
        }
    }

    public double getValue() {
        return value;
    }

    @Override
    public final boolean equals(final Object o) {
        if (!(o instanceof final PositiveNumber number)) {
            return false;
        }

        return Double.compare(value, number.value) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }
}
