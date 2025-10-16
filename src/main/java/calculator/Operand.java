package calculator;

import static calculator.constants.ExceptionMessage.INVALID_INPUT_FORMAT;

import java.math.BigInteger;
import java.util.Objects;

public class Operand {
    private final BigInteger number;

    public Operand() {
        this.number = BigInteger.ZERO;
    }

    private Operand(BigInteger number) {
        this.number = number;
    }

    public Operand(String stringValue) {
        String trimmed = stringValue.trim();
        validateNumeric(trimmed);
        this.number = parseOrZero(stringValue);
    }

    public Operand add(Operand target) {
        return new Operand(number.add(target.number));
    }

    @Override
    public String toString() {
        return number.toString();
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
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Operand operand = (Operand) o;
        return Objects.equals(number, operand.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }
}
