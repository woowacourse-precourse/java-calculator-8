package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class StringCalculatorTest {

    @Test
    void 빈_문자열_또는_null_입력() {
        StringCalculator calculator = new StringCalculator();

        int result_empty = calculator.add("");
        int result_null = calculator.add(null);

        assertThat(result_empty).isEqualTo(0);
        assertThat(result_null).isEqualTo(0);
    }
}
