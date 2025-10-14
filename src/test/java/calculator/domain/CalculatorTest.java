package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CalculatorTest {

    @ValueSource(strings = {"1,2,3", "1:2:3", "1,2:3", "//;\n1;2;3", "//;\n1,2;3", "//;\n1:2;3", "//;\n1,2:3"})
    @ParameterizedTest(name = "입력: {0}")
    void 계산기_덧셈_확인(final String input) {
        // given
        final Calculator calculator = new Calculator();

        // when
        final int result = calculator.calculate(input);

        // then
        assertThat(result).isEqualTo(6);
    }

    @ValueSource(strings = {"", "//;\n"})
    @ParameterizedTest(name = "입력: {0}")
    void 빈_문자열을_입력할_경우_0_반환(final String input) {
        // given
        final Calculator calculator = new Calculator();

        // when
        final int result = calculator.calculate(input);

        // then
        assertThat(result).isEqualTo(0);
    }

    @ValueSource(strings = {"1,2,a", "//;\n1;2;*"})
    @ParameterizedTest(name = "입력: {0}")
    void 예외_계산_대상이_숫자가_아닐_경우(final String input) {
        // given
        final Calculator calculator = new Calculator();

        // when & then
        assertThatThrownBy(() -> calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 형식이 아닙니다");
    }
}