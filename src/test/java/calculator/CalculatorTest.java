package calculator;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class CalculatorTest {

    @Test
    void 빈_문자열은_0을_반환한다() {
        assertThat(Calculator.calculate("")).isEqualTo(0);
    }

    @Test
    void 쉼표와_콜론으로_구분된_숫자를_합산한다() {
        assertThat(Calculator.calculate("1,2:3")).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자를_사용해_숫자를_합산한다() {
        assertThat(Calculator.calculate("//;\\n1;2;3")).isEqualTo(6);
    }

    @Test
    void 비숫자_입력이_있으면_예외를_던진다() {
        assertThatThrownBy(() -> Calculator.calculate("1,a:3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("잘못된 숫자 형식");
    }

    @Test
    void 음수_입력이_있으면_예외를_던진다() {
        assertThatThrownBy(() -> Calculator.calculate("-1,2"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 허용되지 않습니다");
    }

    @Test
    void 커스텀_구분자와_기본_구분자를_함께_사용할_수_있다() {
        assertThat(Calculator.calculate("//;\\n1;2:3,4")).isEqualTo(10);
    }
}
