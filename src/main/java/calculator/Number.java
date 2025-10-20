package calculator;

import java.math.BigInteger;
import java.util.Objects;
import java.util.Optional;

public class Number {
    private final BigInteger value;

    public Number(BigInteger number) {
        this.value = number;
    }

    public static Number valueOf(String value) {
        return Optional.ofNullable(value)
                .map(BigInteger::new)
                .map(Number::new)
                .orElseThrow(() -> new IllegalArgumentException("잘못된 입력 값입니다."));
    }

    @Override
    public boolean equals(final Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Number other = (Number) o;
        return Objects.equals(value, other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
