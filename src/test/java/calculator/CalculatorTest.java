package calculator;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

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

    @ParameterizedTest
    @ValueSource(strings = {"1,2", "1:2"})
    @DisplayName("입력한 문자열이 쉼표나 콜론을 구분자로 가질 경우 구분자를 기준으로 분리한 각 숫자의 합을 반환")
    void calculate_comma_or_colon(String input) {
        int result = Calculator.calculate(input);
        assertThat(result).isEqualTo(3);
    }

    @ParameterizedTest
    @ValueSource(strings = {"//;\\n1;2;3", "//;\\n1;2,3", "//;\\n1;2:3"})
    @DisplayName("입력한 문자열이 커스텀 구분자를 가질 경우 커스텀 구분자를 기준으로 분리한 각 숫자의 합을 반환")
    void calculate_custom_delimiter(String input) {
        int result = Calculator.calculate(input);
        assertThat(result).isEqualTo(6);
    }

    @ParameterizedTest
    @ValueSource(strings = {"-3,2,1", "가나다", "???"})
    @DisplayName("잘못된 값을 입력한 경우 예외가 발생")
    void calculate_exception(String input) {
        Assertions.assertThatThrownBy(() -> Calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
