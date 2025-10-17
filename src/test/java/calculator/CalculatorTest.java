package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.assertj.core.api.Assertions.assertThat;

public class CalculatorTest {

    @NullAndEmptySource
    @ParameterizedTest
    @DisplayName("입력한 문자열이 null이거나 공백일 경우 계산기는 0을 반환한다.")
    void calculate_null_or_blank(String input) {
        int result = Calculator.calculate(input);
        assertThat(result).isEqualTo(0);
    }
}
