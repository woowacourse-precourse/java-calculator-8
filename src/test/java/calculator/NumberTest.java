package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class NumberTest {
    @Test
    void 숫자를_생성합니다() {
        // expected
        assertThat(Number.valueOf("1"))
                .isEqualTo(Number.valueOf("1"));
    }

    @Test
    void 숫자는_null로_만들_수_없습니다() {
        // expected
        assertThatThrownBy(() -> Number.valueOf(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("잘못된 입력 값입니다.");
    }
}
