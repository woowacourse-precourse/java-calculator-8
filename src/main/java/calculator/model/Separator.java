package calculator.model;

import java.util.Objects;

public class Separator {
    private final char value;

    public Separator(char value) {
        validate(value);
        this.value = value;
    }

    public static Separator of(char value) {
        return new Separator(value);
    }

    private void validate(char value) {
        if (Character.isDigit(value)) {
            throw new IllegalArgumentException("숫자는 구분자가 될 수 없습니다.");
        }
    }

    public String getStringValue() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Separator separator = (Separator) o;
        return value == separator.value;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
