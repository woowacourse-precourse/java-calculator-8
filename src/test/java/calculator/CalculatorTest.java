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
    
}
