package calculator.operator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class SumOperatorTest {

    private final SumOperator operator = new SumOperator();

    @Test
    @DisplayName("[SUCCESS] List<Integer>의 모든 정수들을 합하여 합한 값을 반환한다")
    void sum_all_numbers() {
        // given
        List<Integer> numbers = List.of(213, 354, 132, 86, 231, 43, 7, 8, 2);

        // when
        int sum = operator.sum(numbers);

        // then
        assertThat(sum).isEqualTo(1076);
    }
}