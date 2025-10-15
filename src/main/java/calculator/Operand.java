package calculator;

import java.util.Objects;

public class Operand {
    private final Long value;

    public Operand() {
        this.value = 0L;
    }

    private Operand(Long value) {
        this.value = value;
    }

    public Operand(String stringValue) {
        String trimmed = stringValue.trim();
        validateNumbers(trimmed);
        this.value = parseOrDefault(trimmed);
    }

    private Long parseOrDefault(String value) {
        if (checkIsBlank(value)) {
            return 0L;
        }
        return parseToLong(value);
    }

    private boolean checkIsBlank(String value) {
        return value == null || value.isBlank();
    }

    private Long parseToLong(String value) {
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 범위는 0 ~ 9,223,372,036,854,775,807 이내여야 합니다.");
        }
    }

    private void validateNumbers(String value) {
        if (!value.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("구분자가 아닌 문자는 사용할 수 없습니다.");
        }
    }

    public Operand add(Operand value) {
        try {
            long l = Math.addExact(this.value, value.getValue());
            return new Operand(l);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("계산 결과는 9,223,372,036,854,775,807 이내여야 합니다.");
        }
    }


    @Override
    public String toString() {
        return "Operand{" +
                "value=" + value +
                '}';
    }

    private Long getValue() {
        return value;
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
        return Objects.equals(value, operand.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
