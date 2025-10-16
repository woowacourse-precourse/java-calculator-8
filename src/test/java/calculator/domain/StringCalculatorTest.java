package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class StringCalculatorTest {

    @Test
    void 공백_입력_시_0을_반환한다() {
        StringCalculator stringCalculator = new StringCalculator();
        assertThat(stringCalculator.sum("")).isEqualTo(0);
    }

    @Test
    void 구분자로_구분_시_문자_포함할_경우_예외() {
        StringCalculator stringCalculator = new StringCalculator();
        assertThatThrownBy(() -> stringCalculator.sum("1,2,A"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
