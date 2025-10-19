package calculator.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    @Test
    void 숫자_리스트의_합을_계산한다() {
        // given
        List<Integer> numbers = List.of(1, 2, 3);

        // when
        Calculator calculator = new Calculator(numbers);

        // then
        assertThat(calculator.getResult()).isEqualTo(6);
    }

    @Test
    void 하나의_숫자만_있을_경우_그_숫자를_반환한다() {
        // given
        List<Integer> numbers = List.of(3);

        // when
        Calculator calculator = new Calculator(numbers);

        // then
        assertThat(calculator.getResult()).isEqualTo(3);
    }

}
