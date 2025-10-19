package calculator.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorServiceTest {

    private final CalculatorService calculatorService = new CalculatorService();

    @Test
    @DisplayName("커스텀 연산자 있는 문자열인 경우 결과가 정상적으로 반환 된다.")
    void get_sum_custom_delimiter() {
        // given
        String input1 = "//;[]^\\n1;2[3]5^4";

        // when - then
        assertThat(calculatorService.getSum(input1)).isEqualTo(15L);
    }

    @Test
    @DisplayName("커스텀 연산자 없는 연산의 결과가 정상적으로 반환 된다.")
    void get_sum_default_delimiter() {
        // given
        String input1 = "1,5,2,,";
        String input2 = "1,,,,,";
        String input3 = ",,3,,,";

        // when - then
        assertThat(calculatorService.getSum(input1)).isEqualTo(8L);
        assertThat(calculatorService.getSum(input2)).isEqualTo(1L);
        assertThat(calculatorService.getSum(input3)).isEqualTo(3L);
    }

    @Test
    @DisplayName("커스텀 연산자에 이스케이프 문자가 필요한 구분자가 있는 경우 결과가 정상적으로 반환 된다.")
    void get_sum_escape_delimiter() {
        // given
        String input = "//\\\\n1\\2\\5\\6";

        // when - then
        assertThat(calculatorService.getSum(input)).isEqualTo(14L);
    }

    @DisplayName("Long의 범위가 넘어오는 문자열이 들어오는 경우 예외 발생 한다")
    @Test
    void over_size_number() {
        // given
        String input1 = "99999999999999999999";

        // when - then
        assertThatThrownBy(() -> calculatorService.getSum(input1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력한 숫자의 범위가 너무 큽니다.");
    }


    @DisplayName("총 합이 Long의 범위를 넘는 경우 예외 발생 한다.")
    @Test
    void over_size_sum_number() {
        // given

        String input1 = Long.MAX_VALUE + "," + "1";

        // when - then
        assertThatThrownBy(() -> calculatorService.getSum(input1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("합한 숫자의 범위가 너무 큽니다");
    }


}