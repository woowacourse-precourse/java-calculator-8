package calculator;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringCalculatorTest {

    @Test
    void 빈_문자열을_입력하면_0을_반환한다() {
        // given
        StringCalculator calculator = new StringCalculator();
        String input = "";

        // when
        int result = calculator.calculate(input);

        // then
        assertThat(result).isEqualTo(0);
    }

    @Test
    void 입력이_하나라면_그_숫자를_반환한다() {
        // given
        StringCalculator calculator = new StringCalculator();
        String input = "1";

        // when
        int result = calculator.calculate(input);

        // then
        assertThat(result).isEqualTo(1);
    }

    @Test
    void 쉽표_구분자로_구분하여_합을_반환한다() {
        // given
        StringCalculator calculator = new StringCalculator();
        String input = "1,2";

        // when
        int result = calculator.calculate(input);

        // then
        assertThat(result).isEqualTo(3);
    }

    @Test
    void 쉼표_또는_콜론_구분자로_구분하여_합을_반환한다() {
        // given
        StringCalculator calculator = new StringCalculator();
        String input = "1,2:3";

        // when
        int result = calculator.calculate(input);

        // then
        assertThat(result).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자로_구분하여_합을_반환한다() {
        // given
        StringCalculator calculator = new StringCalculator();
        String input = "//;\n1;2;3";

        // when
        int result = calculator.calculate(input);

        // then
        assertThat(result).isEqualTo(6);
    }

    @Test
    void 음수를_입력하면_예외가_발생한다() {
        //given
        StringCalculator calculator = new StringCalculator();
        String input = "-1,2,3";

        // when & then
        assertThatThrownBy(() -> calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 숫자_0을_입력하면_예외가_발생한다() {
        // given
        StringCalculator calculator = new StringCalculator();
        String input = "0,1,2";

        // when & then
        assertThatThrownBy(() -> calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void null을_입력하면_예외가_발생한다() {
        // given
        StringCalculator calculator = new StringCalculator();
        String input = null;

        // when & then
        assertThatThrownBy(() -> calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}