package calculator.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorNumberTest {

    @Test
    @DisplayName("빈 문자열 주어질때 0을 반환한다.")
    void shouldReturnZeroWhenValueIsEmpty() {
        // given
        String value = "";

        // when
        CalculatorNumber calculatorNumber = new CalculatorNumber(value);

        // then
        assertThat(calculatorNumber).isEqualTo(new CalculatorNumber("0"));
    }

    @Test
    @DisplayName("음수가 주어질때 예외를 던진다.")
    void shouldThrowExceptionWhenValueIsMinus() {
        // given
        String value = "-1";

        // when
        // then
        assertThatThrownBy(() -> new CalculatorNumber(value))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자가 아닌 값일 객체를 생성할때 예외를 던진다.")
    void shouldThrowExceptionWhenValueIsNotNumber() {
        // given
        String value = "a";

        // when
        // then
        assertThatThrownBy(() -> new CalculatorNumber(value))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("두 숫자를 더할때 새로운 두 수의 합 객체가 반환한다.")
    void shouldReturnSumWhenAddTwoNumbers() {
        // given
        CalculatorNumber calculatorNumber = new CalculatorNumber("1");
        CalculatorNumber calculatorNumber2 = new CalculatorNumber("2");

        // when
        CalculatorNumber result = calculatorNumber.add(calculatorNumber2);

        // then
        assertThat(result).isEqualTo(new CalculatorNumber(3));
    }


}
