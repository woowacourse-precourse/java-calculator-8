package calculator.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class PositiveNumberTest {

    @Test
    void 음수면_예외() {
        assertThatThrownBy(() -> new PositiveNumber(-1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[입력오류] 음수 금지: 0 이상 입력");
    }

    @Test
    void 값이_0_이상이면_정상_생성() {
        assertThat(new PositiveNumber(0).value()).isZero();
        assertThat(new PositiveNumber(123).value()).isEqualTo(123);
    }
}