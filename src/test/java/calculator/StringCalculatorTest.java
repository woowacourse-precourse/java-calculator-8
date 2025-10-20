package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StringCalculatorTest {

    StringCalculator calculator;

    @BeforeEach
    public void beforeEach() {
        calculator = new StringCalculator();
    }

    @Test
    void 빈_문자열_또는_null_입력() {
        int result_empty = calculator.add("");
        int result_null = calculator.add(null);

        assertThat(result_empty).isEqualTo(0);
        assertThat(result_null).isEqualTo(0);
    }

    @Test
    void 숫자_하나_입력() {
        int result_single = calculator.add("1");

        assertThat(result_single).isEqualTo(1);
    }

    @Test
    void 기본_구분자_입력() {
        int result_default_sep = calculator.add("1,2:3");

        assertThat(result_default_sep).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_입력() {
        int result_custom_sep = calculator.add("//;\\n1;2;3");

        assertThat(result_custom_sep).isEqualTo(6);
    }

    @Test
    void 음수_문자_입력() {
        assertThatThrownBy(() -> calculator.add("-1,2,3"))
                // IllegalArgumentException.class 타입의 예외
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 숫자가_아닌_문자_입력() {
        assertThatThrownBy(() -> calculator.add("a,2,3"))
                // IllegalArgumentException.class 타입의 예외
                .isInstanceOf(IllegalArgumentException.class);
    }
}
