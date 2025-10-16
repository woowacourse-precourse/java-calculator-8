package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StringCalculatorTest {

    @Test
    void 공백_입력_시_0을_반환한다() {
        StringCalculator stringCalculator = new StringCalculator();
        assertThat(stringCalculator.sum("")).isEqualTo(0);
    }

}
