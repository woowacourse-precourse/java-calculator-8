package calculator;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.assertj.core.api.Assertions.assertThat;

public class CalculatorTest {

    @NullAndEmptySource
    @ParameterizedTest
    @DisplayName("입력한 문자열이 null이거나 공백일 경우 계산기는 0을 반환")
    void calculate_null_or_blank(String input) {
        int result = Calculator.calculate(input);
        assertThat(result).isEqualTo(0);
    }

    @Test
    @DisplayName("입력한 문자열이 숫자만 있을 경우 계산기는 그 숫자에 해당하는 값을 반환")
    void calculate() {
        int result = Calculator.calculate("999");
        assertThat(result).isEqualTo(999);
    }
}
