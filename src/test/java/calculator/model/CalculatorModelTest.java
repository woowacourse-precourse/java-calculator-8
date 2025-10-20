package calculator.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorModelTest {
    CalculatorModel calculator = new CalculatorModel();


    @Test
    void addInteger() {
        BigDecimal result =
                calculator.add(java.util.Arrays.stream(new String[] {"1", "2", "3"}).map(BigDecimal::new).toList());

        assertThat(result).isEqualByComparingTo("6");
    }

    @Test
    void addDecimal() {
        BigDecimal result = calculator.add(
                java.util.Arrays.stream(new String[] {"1.2", "2.3", "3.5"}).map(BigDecimal::new).toList());

        assertThat(result).isEqualByComparingTo("7.0");
    }

    @Test
    @DisplayName("20자리 넘는 수")
    void addOverLimit() {
        List<BigDecimal> numbers = List.of(new BigDecimal("999999999999999999999"), new BigDecimal("23"));
        assertThatThrownBy(() -> calculator.add(numbers)).isInstanceOf(IllegalArgumentException.class);
    }
}
