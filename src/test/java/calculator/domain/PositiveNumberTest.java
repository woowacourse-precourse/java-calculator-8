package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PositiveNumberTest {

    @Test
    void 양수_객체_생성() {
        // given
        final String input = "1";

        // when
        final PositiveNumber number = new PositiveNumber(input);

        // then
        assertThat(number.getValue()).isEqualTo(1);
    }

    @ValueSource(strings = {"-1", "0"})
    @ParameterizedTest(name = "입력: {0}")
    void 예외_양수가_아닐_경우(final String input) {
        // when & then
        assertThatThrownBy(() -> new PositiveNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자는 양수만 가능합니다");
    }

    @ValueSource(strings = {"1.1", "a", ""})
    @ParameterizedTest(name = "입력: {0}")
    void 예외_숫자_형식이_아닐_경우(final String input) {
        // when & then
        assertThatThrownBy(() -> new PositiveNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 형식이 아닙니다");
    }
}