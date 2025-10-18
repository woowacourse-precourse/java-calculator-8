package calculator.service;

import org.junit.jupiter.api.Test;
import org.assertj.core.api.Assertions;

class StringCalculatorTest {
    @Test
    void 쉼표_콜론_구분자_합() {
        var calc = new StringCalculator();
        Assertions.assertThat(calc.sum("")).isEqualTo(0);
        Assertions.assertThat(calc.sum("1,2")).isEqualTo(3);
        Assertions.assertThat(calc.sum("1,2:3")).isEqualTo(6);
    }
}