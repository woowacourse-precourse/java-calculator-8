package calculator.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.vo.CalculatorNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        Delimiter delimiter = new Delimiter();
        calculator = new Calculator(delimiter);
    }

    @Test
    @DisplayName("커스텀 구분자가 들어간 표현식일때 3개의 숫자의 합을 반환한다.")
    void shouldCalculateNumbersWhenIncludeCustomSeparator() {
        // given
        String expression = "//%\\n1%2:3";

        // when
        CalculatorNumber result = calculator.sum(expression);

        // then
        assertThat(result).isEqualTo(new CalculatorNumber(6));
    }

    @Test
    @DisplayName("기본 구분자가 들어간 표현식일때 3개 숫자의 합을  반환한다.")
    void shouldCalculateNumbersWhenIncludeBasicSeparator() {
        // given
        String expression = "100,200:,:100";

        // when
        CalculatorNumber result = calculator.sum(expression);

        // then
        assertThat(result).isEqualTo(new CalculatorNumber(400));
    }

    @Test
    @DisplayName("빈 문자열의 경우 0을 반환한다.")
    void shouldReturnZeroWhenInputValueIsEmpty() {
        // given
        String expression = "";

        // when
        CalculatorNumber result = calculator.sum(expression);

        // then
        assertThat(result).isEqualTo(new CalculatorNumber(0));
    }

    @Test
    @DisplayName("잘못된 값이 들어올 경우 예외가 발생한다.")
    void shouldThrowExceptionWhenInputIsInvalid() {
        // given
        String expression = "1,a,4";

        // when
        // then
        assertThatThrownBy(() -> calculator.sum(expression))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
