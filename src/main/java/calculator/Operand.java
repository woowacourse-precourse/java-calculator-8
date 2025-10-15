package calculator;

import java.math.BigInteger;
import java.util.Objects;

public class Operand {
    private final BigInteger number;

    public Operand() {
        this.number = BigInteger.ZERO;
    }

    public Operand(BigInteger number) {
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

    public BigInteger value() {
        return number;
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
            throw new IllegalArgumentException("구분자가 아닌 문자는 사용할 수 없습니다.");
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
