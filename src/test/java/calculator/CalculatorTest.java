package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    @Test
    @DisplayName("빈 문자열이나 null 값을 입력할 경우 0을 반환한다.")
    void calculate_emptyOrNull() {
        // Given
        Calculator calculator = new Calculator();

        // When & Then
        assertThat(calculator.calculate("")).isEqualTo(0);
        assertThat(calculator.calculate(null)).isEqualTo(0);
    }

    @Test
    @DisplayName("한자리의 숫자만 문자열에 들어왔을 경우 그대로 반환한다.")
    void calculate_oneNumber() {
        Calculator calculator = new Calculator();

        assertThat(calculator.calculate("3")).isEqualTo(3);
        assertThat(calculator.calculate("8")).isEqualTo(8);
    }

    @Test
    @DisplayName("두자리 이상의 숫자만 문자열에 들어왔을 경우 그대로 반환한다.")
    void calculate_multiDigitNumber() {
        Calculator calculator = new Calculator();

        assertThat(calculator.calculate("20")).isEqualTo(20);
        assertThat(calculator.calculate("365")).isEqualTo(365);
    }

    @Test
    @DisplayName("구분자가 들어가 있는 문자열은 구분자를 기준으로 분리해서 각 숫자의 합을 반환한다.")
    void calculate_numberWithDelimiter() {
        Calculator calculator = new Calculator();

        assertThat(calculator.calculate("1,2")).isEqualTo(3);
        assertThat(calculator.calculate("3:5")).isEqualTo(8);
    }

    @Test
    @DisplayName("여러개의 구분자가 있는 문자열을 구분자로 각각 분리해서 각 숫자의 합을 반환한다.")
    void calculate_numberWithMultipleDelimiter() {
        Calculator calculator = new Calculator();

        assertThat(calculator.calculate("1,2,3")).isEqualTo(6);
        assertThat(calculator.calculate("3:5:7")).isEqualTo(15);
        assertThat(calculator.calculate("2,3:5")).isEqualTo(10);
        assertThat(calculator.calculate("40,35:12,100")).isEqualTo(187);
    }

    @Test
    @DisplayName("문자열에 커스텀 구분자가 들어가 있을 경우 커스텀 구분자로 문자열을 분리해서 각 숫자의 합을 반환한다.")
    void calculate_numberWithCustomDelimiter() {
        Calculator calculator = new Calculator();

        assertThat(calculator.calculate("//;\\n1;2;3")).isEqualTo(6);
        assertThat(calculator.calculate("//$\\n36$64")).isEqualTo(100);
    }

    @Test
    @DisplayName("문자열에 기본 구분자와 커스텀 구분자가 있을 경우 함께 구분자로 사용하여 문자열을 분리한 뒤 각 숫자의 합을 반환한다.")
    void calculate_numberWithDelimiterAndCustomDelimiter() {
        Calculator calculator = new Calculator();

        assertThat(calculator.calculate("//;\\n1,2:3")).isEqualTo(6);
        assertThat(calculator.calculate("//?\\n25:50?25")).isEqualTo(100);
    }

    @Test
    @DisplayName("구분자에 없는 구분자를 입력할 경우 예외가 발생한다.")
    void calculate_withInvalidFormat_throwException() {
        Calculator calculator = new Calculator();

        assertThatThrownBy(() -> calculator.calculate("1?2:3"))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> calculator.calculate("//;\\n1;2*3"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
