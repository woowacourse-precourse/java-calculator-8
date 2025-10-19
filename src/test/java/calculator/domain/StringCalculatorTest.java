package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class StringCalculatorTest {
    private final StringCalculator stringCalculator = new StringCalculator();

    @Test
    void 공백_입력_시_0을_반환한다() {
        assertThat(stringCalculator.sum("")).isEqualTo(0);
    }

    @Test
    void 구분자로_구분_시_문자_포함할_경우_예외() {
        assertThatThrownBy(() -> stringCalculator.sum("1,2,A"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 입력_받은_값을_구분자로_구분하여_덧셈한다() {
        assertThat(stringCalculator.sum("1,2:3")).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_추출() {
        assertThat(stringCalculator.sum("//@\\n2@3@5")).isEqualTo(10);
    }
}
