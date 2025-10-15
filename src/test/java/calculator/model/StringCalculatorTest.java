package calculator.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class StringCalculatorTest {

    private StringCalculator calculator;

    @BeforeEach
    void setUp() {
        ExpressionTokenizer tokenizer = new ExpressionTokenizer();
        calculator = new StringCalculator(tokenizer);
    }

    @ParameterizedTest
    @CsvSource({
            "'1,2,3', 6",
            "'1:2:3', 6",
            "'1,2:3', 6",
            "'5', 5",
            "'1000000,2000000,3000000', 6000000"
    })
    @DisplayName("기본 구분자로 구성된 문자열을 제공하면 합을 게산한다")
    void calculateWithDefaultDelimiters(String expression, long expected) {
        long result = calculator.calculate(expression, null);

        assertThat(result).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "';', '1;2;3', 6",
            "'#', '10#20#30', 60",
            "'a', '5a10a15', 30",
            "'1', '22132142', 96",
            "' ', '7 8 9', 24",
            "'.', '7.8.9', 24",
            "'\\', '7\\8\\9', 24",
            "'.', '7,8,9', 24"
    })
    @DisplayName("커스텀 구분자로 구성된 문자열을 제공하면 합을 게산한다")
    void calculateWithCustomDelimiter(String delimiter, String expression, long expected) {
        long result = calculator.calculate(expression, delimiter);

        assertThat(result).isEqualTo(expected);
    }

    @Test
    @DisplayName("기본,커스텀 구분자로 구성된 문자열을 제공하면 합을 게산한다")
    void calculateWithCustomAndDefaultDelimiters() {
        long result = calculator.calculate("1;2,3:4", ";");

        assertThat(result).isEqualTo(10);
    }

    @Test
    @DisplayName("피연산자가 숫자가 아닐 때, 계산한 경우 예외를 던진다")
    void throwExceptionWhenInvalidNumberFormat() {
        assertThatThrownBy(() -> calculator.calculate("1,abc,3", null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("피연산자에 음수가 포함됐을 때, 계산하면 예외를 던진다")
    void throwExceptionWhenNegativeNumber() {
        assertThatThrownBy(() -> calculator.calculate("1,-2,3", null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("피연산자에 0이 포함된 경우, 계산하면 예외를 던진다")
    void throwExceptionWhenZero() {
        assertThatThrownBy(() -> calculator.calculate("1,0,3", null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("커스텀 구분자가 두 글자 이상인 경우, 예외를 던진다")
    void throwExceptionWhenCustomDelimiterIsTooLong() {
        assertThatThrownBy(() -> calculator.calculate("1;;2", ";;"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("커스텀 구분자는 단일 문자만 가능합니다");
    }

    @Test
    @DisplayName("계산 결과가 long의 범위를 벗어나는 경우 예외를 던진다")
    void throwExceptionWhenOverflow() {
        assertThatThrownBy(() -> calculator.calculate("9223372036854775807,1", null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 너무 큽니다");
    }

}
