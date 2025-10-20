package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.domain.DelimiterParser;
import calculator.domain.NumberValidator;
import calculator.domain.SplitNumbers;
import calculator.service.DigitSum;
import calculator.service.StringCalculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringCalculatorTest {

    private StringCalculator stringCalculator() {
        return new StringCalculator(
                new DelimiterParser(),
                new NumberValidator(),
                new SplitNumbers()
        );
    }

    @Test
    @DisplayName("문자열을 쉼표 또는 콜론으로 구분하여 합을 구할 수 있다.")
    void sum() throws Exception {
        //given
        DigitSum digitSum = stringCalculator();

        //when
        int result = digitSum.sum("1,2:3");

        //then
        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("커스텀 구분자를 사용해서 합을 구할 수 있다.")
    void customDelimiterSum() throws Exception {
        //given
        DigitSum digitSum = stringCalculator();

        //when
        int result = digitSum.sum("//;\n1,2;3");

        //then
        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("음수 입력 시 예외가 발생한다.")
    void negativeNumberIncorrect() throws Exception {
        //given
        DigitSum digitSum = stringCalculator();

        // expect
        assertThatThrownBy(() -> digitSum.sum("-1,2:3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수는 입력할 수 없습니다.");
    }

    @Test
    @DisplayName("쉼표, 콜론, 커스텀외의 문자가 구분자로 들어올 시 예외가 발생한다.")
    void formateNotValid() throws Exception {
        //given
        DigitSum digitSum = stringCalculator();

        // expect
        assertThatThrownBy(() -> digitSum.sum("1/2/3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("유효하지 않은 형식입니다.");
    }

    @Test
    @DisplayName("커스텀 구분자를 잘못 입력하거나 비어있으면 예외가 발생한다.")
    void customNotValid() throws Exception {
        //given
        DigitSum digitSum = stringCalculator();

        // expect
        assertThatThrownBy(() -> digitSum.sum("//1/2/3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("잘못된 커스텀 구분자 형식입니다.");
    }
}