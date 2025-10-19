package model.domain;

import java.math.BigDecimal;

public class Number {
    private final BigDecimal value;

    public Number(BigDecimal value) {
        validate(value);
        this.value = value;
    }

    public Number(String value) {
        this(new BigDecimal(value));
    }

    public BigDecimal addTo(BigDecimal total) {
        return total.add(value);
    }

    private void validate(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("값을 넣어 주세요");
        }
        if (value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("0 이하의 숫자는 허용되지 않습니다.");
        }
    }

    @Override
    public String toString() {
        return value.stripTrailingZeros().toPlainString();
    }

}
