package calculator;

import calculator.domain.StringCalculator;
import calculator.exception.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("문자열 계산기 테스트")
public class StringCalculatorTest {

    private StringCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new StringCalculator();
    }

    @Test
    void 쉼표_구분자로_숫자의_합을_계산한다(){
        // given
        String input = "1,2,3";

        // when
        int result = calculator.calculate(input);

        // then
        assertThat(result).isEqualTo(6);
    }

    @Test
    void 콜론_구분자로_숫자의_합을_계산한다(){
        // given
        String input = "1:2:3";

        // when
        int result = calculator.calculate(input);

        // then
        assertThat(result).isEqualTo(6);
    }

    @Test
    void 혼합_구분자로_숫자의_합을_계산한다(){
        // given
        String input = "1,2:3";

        // when
        int result = calculator.calculate(input);

        // then
        assertThat(result).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자로_숫자의_합을_계산한다(){
        // given
        String input = "//;\n1;2;3";

        // when
        int result = calculator.calculate(input);

        // then
        assertThat(result).isEqualTo(6);
    }

    @Test
    void 입력이_없는경우_예외를_발생시킨다(){
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.EMPTY_INPUT);
    }

    @Test
    void 음수가_입력된_경우_예외를_발생시킨다(){
        // given
        String input = "1,-2,3";

        // when & then
        assertThatThrownBy(() -> calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NEGATIVE_NUMBER);
    }

    @Test
    void 숫자가_아닌_값이_입력된_경우_예외를_발생시킨다(){
        // given
        String input = "1,a,3";

        // when & then
        assertThatThrownBy(() -> calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NOT_A_NUMBER);
    }
}
