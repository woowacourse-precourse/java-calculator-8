package calculator.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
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
            "'1000000,2000000,3000000', 6000000",
            "'1.5,2.5,3', 7.0",
            "'1.1:2.2:3.3', 6.6"
    })
    @DisplayName("기본 구분자로 구성된 문자열을 제공하면 합을 게산한다")
    void calculateWithDefaultDelimiters(String expression, String expected) {
        BigDecimal result = calculator.calculate(expression, null);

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
            "'.', '7,8,9', 24",
            "';', '1.5;2.5;3.0', 7.0",
            "'#', '1.1#2.2#3.3', 6.6"
    })
    @DisplayName("커스텀 구분자로 구성된 문자열을 제공하면 합을 게산한다")
    void calculateWithCustomDelimiter(String delimiter, String expression, String expected) {
        BigDecimal result = calculator.calculate(expression, delimiter);

        assertThat(result).isEqualTo(new BigDecimal(expected));
    }

    @Test
    @DisplayName("기본,커스텀 구분자로 구성된 문자열을 제공하면 합을 게산한다")
    void calculateWithCustomAndDefaultDelimiters() {
        BigDecimal result = calculator.calculate("1;2,3:4", ";");

        assertThat(result).isEqualTo(new BigDecimal("10"));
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
    @DisplayName("공백이 포함된 숫자를 계산한다")
    void calculateWithWhitespace() {
        BigDecimal result = calculator.calculate(" 1 , 2 , 3 ", null);

        assertThat(result).isEqualTo("6");
    }

    @Test
    @DisplayName("빈 문자열을 무시하고 계산한다")
    void calculateWithEmptyStrings() {
        BigDecimal result = calculator.calculate("1,,2,,3", null);

        assertThat(result).isEqualTo("6");
    }

    @Test
    @DisplayName("연속된 구분자와 공백을 처리하여 계산한다")
    void calculateWithConsecutiveDelimitersAndWhitespace() {
        BigDecimal result = calculator.calculate(" 1 ,, 2 : : 3 ", null);

        assertThat(result).isEqualTo("6");
    }

    @Test
    @DisplayName("표현식이 null인 경우 예외를 던진다")
    void throwExceptionWhenExpressionIsNull() {
        assertThatThrownBy(() -> calculator.calculate(null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("표현식은 필수입니다");
    }

    @Test
    @DisplayName("표현식이 빈 문자열인 경우 예외를 던진다")
    void throwExceptionWhenExpressionIsEmpty() {
        assertThatThrownBy(() -> calculator.calculate("", null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("표현식은 필수입니다");
    }
}
