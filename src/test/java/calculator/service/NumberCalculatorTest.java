package calculator.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class NumberCalculatorTest {

    private final NumberCalculator calculator = new NumberCalculator();

    @Test
    @DisplayName("숫자 배열의 합을 정상적으로 계산한다")
    void sumNumbersNormally() {
        List<Integer> numbers = List.of(1, 2, 3);
        int result = calculator.sum(numbers);
        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("빈 리스트인 경우 0을 반환한다")
    void sumEmptyListReturnsZero() {
        List<Integer> numbers = List.of();
        int result = calculator.sum(numbers);
        assertThat(result).isEqualTo(0);
    }

    @Test
    @DisplayName("null 입력 시 0을 반환한다")
    void sumNullReturnsZero() {
        int result = calculator.sum(null);
        assertThat(result).isEqualTo(0);
    }

    @Test
    @DisplayName("큰 수들의 합도 정상적으로 계산된다")
    void sumLargeNumbers() {
        List<Integer> numbers = List.of(1000, 2000, 3000);
        int result = calculator.sum(numbers);
        assertThat(result).isEqualTo(6000);
    }
}
