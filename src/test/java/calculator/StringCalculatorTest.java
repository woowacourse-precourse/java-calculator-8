package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class StringCalculatorTest {

    @Test
    void 빈_문자열이면_0을_반환한다() {
        int result = StringCalculator.calculate("");

        assertThat(result).isZero();
    }

    @Test
    void 쉼표로_구분된_숫자를_합산한다() {
        int result = StringCalculator.calculate("1,2,3");

        assertThat(result).isEqualTo(6);
    }

    @Test
    void 콜론으로_구분된_숫자를_합산한다() {
        int result = StringCalculator.calculate("1:2:3");

        assertThat(result).isEqualTo(6);
    }

    @Test
    void 쉼표와_콜론을_혼합해_숫자를_합산한다() {
        int result = StringCalculator.calculate("1,2:3");

        assertThat(result).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자를_사용해_숫자를_합산한다() {
        int result = StringCalculator.calculate("//;\n1;2;3");

        assertThat(result).isEqualTo(6);
    }

    @Test
    void 숫자가_아닌_값이_포함되면_예외가_발생한다() {
        assertThatThrownBy(() -> StringCalculator.calculate("1,2,a"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 음수가_포함되면_예외가_발생한다() {
        assertThatThrownBy(() -> StringCalculator.calculate("1,-2,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 플러스_부호가_붙은_값이_포함되면_예외가_발생한다() {
        assertThatThrownBy(() -> StringCalculator.calculate("1,+2,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
