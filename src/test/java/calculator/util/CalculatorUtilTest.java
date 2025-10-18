package calculator.util;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class CalculatorUtilTest {
    @Test
    void splitStringNum() {
        assertThat(CalculatorUtil.splitStringNum("1,2:3", ",:")).containsExactly("1", "2", "3");
        assertThat(CalculatorUtil.splitStringNum("1  2 3", " ")).containsExactly("1", "", "2", "3");
    }

    @Test
    void getBigDecimalNum() {
        assertThat(CalculatorUtil.toBigDecimal("1.0")).isEqualByComparingTo(new BigDecimal("1.0"));
        assertThat(CalculatorUtil.toBigDecimal(" 3 ")).isEqualByComparingTo(new BigDecimal("3"));
    }
}