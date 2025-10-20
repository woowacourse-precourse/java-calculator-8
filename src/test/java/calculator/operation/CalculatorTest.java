package calculator.operation;

import calculator.exception.IllegalArgumentExceptionEnum;
import calculator.parser.util.TokensToIntConverter;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CalculatorTest {

    @Test
    @DisplayName("양수 리스트의 합계 게산 성공")
    void sumValidInteger() throws Exception {
        int result = Calculator.sum(new ArrayList<>(List.of(1, 2, 3)));
        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("음수가 있을 경우 INVALID_CHARACTER 예외")
    void throwException_whenContainsNegativeNumber() throws Exception {
        TokensToIntConverter converter = new TokensToIntConverter();

        assertThatThrownBy(() -> converter.covertToInt(List.of("1", "-2", "3")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IllegalArgumentExceptionEnum.INVALID_CHARACTER.getMessage());
    }

    @Test
    @DisplayName("오버플로우 발생 시 예외 처리")
    void sumOverflowException() throws Exception {
        List<Integer> numbers = new ArrayList<>(List.of(Integer.MAX_VALUE, 1));

        assertThatThrownBy(() -> Calculator.sum(numbers)).isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IllegalArgumentExceptionEnum.NUMBER_OVERFLOW.getMessage());
    }
}