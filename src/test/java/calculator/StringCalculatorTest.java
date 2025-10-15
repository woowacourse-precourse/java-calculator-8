package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringCalculatorTest {

    private StringCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new StringCalculator();
    }

    @Test
    void 빈_문자열_입력() {
        assertThat(calculator.add("")).isEqualTo(0);
    }

    @Test
    void null_입력() {
        assertThat(calculator.add(null)).isEqualTo(0);
    }

    @Test
    void 쉼표_구분자() {
        assertThat(calculator.add("1,2")).isEqualTo(3);
    }

    @Test
    void 쉼표_구분자_여러개() {
        assertThat(calculator.add("1,2,3")).isEqualTo(6);
    }

    @Test
    void 콜론_구분자() {
        assertThat(calculator.add("1:2")).isEqualTo(3);
    }

    @Test
    void 쉼표_콜론_혼합_구분자() {
        assertThat(calculator.add("1,2:3")).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자() {
        assertThat(calculator.add("//;\n1;2;3")).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_단일_숫자() {
        assertThat(calculator.add("//;\n1")).isEqualTo(1);
    }

    @Test
    void 음수_입력_예외() {
        assertThatThrownBy(() -> calculator.add("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수");
    }

    @Test
    void 영_입력_예외() {
        assertThatThrownBy(() -> calculator.add("0,2,3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0");
    }

    @Test
    void 숫자_아닌_값_예외() {
        assertThatThrownBy(() -> calculator.add("1,a,3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 아닌");
    }
}
