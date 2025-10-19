package calculator;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StringCalculatorTest {

    @Test
    void 빈_문자열이면_0을_반환한다() {
        int result = StringCalculator.calculate("");

        assertThat(result).isZero();
    }

    @Test
    void null이면_0을_반환한다() {
        int result = StringCalculator.calculate(null);

        assertThat(result).isZero();
    }
}
