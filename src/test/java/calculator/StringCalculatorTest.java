package calculator;

import static org.assertj.core.api.Assertions.assertThat;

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
}
