package calculator.service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringCalculatorTest {
    @Test
    void 쉼표_콜론_구분자() {
        var calc = new StringCalculator();
        assertThat(calc.sum("")).isEqualTo(0);
        assertThat(calc.sum("1,2")).isEqualTo(3);
        assertThat(calc.sum("1,2:3")).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자() {
        var calc = new StringCalculator();
        assertThat(calc.sum("//;\n1;2;3")).isEqualTo(6);
        assertThat(calc.sum("//;\\n1")).isEqualTo(1);
    }

    @Test
    void 에러_처리() {
        var calc = new StringCalculator();
        assertThatThrownBy(() -> calc.sum("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}