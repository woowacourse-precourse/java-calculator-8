package calculator.model;

import java.math.BigDecimal;
import java.util.List;

public class Numbers {
    private final List<BigDecimal> numbers;

    Numbers(List<BigDecimal> numbers) {
        this.numbers = numbers;
    }

    public List<BigDecimal> getNumbers() {
        return numbers;
    }
}
