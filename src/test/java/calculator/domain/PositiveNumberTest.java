package calculator.domain;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class PositiveNumberTest {

    @Test
    void 문자열_숫자를_정수로_변환한다() {
        PositiveNumber number = new PositiveNumber("3");
        assertThat(number.getValue()).isEqualTo(3);
    }

    @Test
    void 비숫자_입력은_예외를_던진다() {
        assertThatThrownBy(() -> new PositiveNumber("a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("잘못된 숫자 형식");
    }

    @Test
    void 음수_입력은_예외를_던진다() {
        assertThatThrownBy(() -> new PositiveNumber("-1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 허용되지 않습니다");
    }

    @Test
    void 숫자_문자열만_허용한다() {
        assertThatCode(() -> new PositiveNumber("123"))
                .doesNotThrowAnyException();
    }
}
