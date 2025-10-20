package calculator.model;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class StringAddCalculatorTest {

    @Test
    void integers_list_returns_sum() {
        var calc = new StringAddCalculator();
        int sum = calc.sum(List.of(1, 2, 3));
        assertThat(sum).isEqualTo(6);
    }
}