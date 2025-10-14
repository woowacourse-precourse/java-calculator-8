package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class StringCalculatorTest {

    @Test
    void sum() throws Exception {
        //given
        DigitSum digitSum = new StringCalculator();

        //when
        int result = digitSum.sum("1,2:3");

        //then
        assertThat(result).isEqualTo(6);
    }

    @Test
    void negativeNumberIncorrect() throws Exception {
        //given
        DigitSum digitSum = new StringCalculator();

        // expect
        assertThatThrownBy(() -> digitSum.sum("-1,2:3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수는 입력할 수 없습니다.");
    }

    @Test
    void formateIncorrect() throws Exception {
        //given
        DigitSum digitSum = new StringCalculator();

        // expect
        assertThatThrownBy(() -> digitSum.sum("1/2/3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("유효하지 않은 형식입니다.");
    }
}