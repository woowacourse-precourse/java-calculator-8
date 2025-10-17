package calculator;

import static org.assertj.core.api.Assertions.assertThat;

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
    @DisplayName("숫자 하나만 문자열에 들어왔을 경우 그대로 반환한다.")
    void calculate_oneNumber() {
        Calculator calculator = new Calculator();

        assertThat(calculator.calculate("3")).isEqualTo(3);
        assertThat(calculator.calculate("8")).isEqualTo(8);
    }
}
