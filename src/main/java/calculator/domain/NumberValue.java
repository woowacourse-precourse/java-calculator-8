package calculator.domain;

import static calculator.constants.ExceptionMessage.INVALID_INPUT_FORMAT;

import java.math.BigInteger;
import java.util.Objects;

public class NumberValue {
    private final BigInteger number;

    public NumberValue() {
        this.number = BigInteger.ZERO;
    }

    private NumberValue(BigInteger number) {
        this.number = number;
    }

    public NumberValue(String stringValue) {
        String trimmed = stringValue.trim();
        validateNumeric(trimmed);
        this.number = parseOrZero(trimmed);
    }

    public NumberValue add(NumberValue target) {
        return new NumberValue(number.add(target.number));
    }


    private BigInteger parseOrZero(String string) {
        if (isBlank(string)) {
            return BigInteger.ZERO;
        }
        return new BigInteger(string);
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private void validateNumeric(String value) {
        if (!value.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException(INVALID_INPUT_FORMAT.getMessage());
        }
    }

    @Override
    public String toString() {
        return number.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        NumberValue numberValue = (NumberValue) o;
        return Objects.equals(number, numberValue.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }
}
