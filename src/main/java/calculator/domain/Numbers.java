package calculator.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Numbers {

    private List<BigDecimal> value;

    public Numbers() {
        this.value = new ArrayList<>();
    }

    public void addAll(List<BigDecimal> numbers) {
        value.addAll(numbers);
    }

    public BigDecimal getSum() {
        BigDecimal result = BigDecimal.ZERO;
        for (BigDecimal number : value) {
            result = result.add(number);
        }
        return result;
    }
}
