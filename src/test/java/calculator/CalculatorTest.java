package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import org.junit.jupiter.api.Test;

public class CalculatorTest extends NsTest {

    @Test
    void 계산기_덧셈_테스트() {
        // given
        List<Integer> numbers = List.of(1, 2, 3);
        Calculator calculator = new Calculator();

        // when
        int result = calculator.calculate(numbers);

        // then
        int expected = 6;
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void 덧셈_오버플로우_예외_테스트() {
        // given
        Calculator calculator = new Calculator();
        List<Integer> numbers = List.of(Integer.MAX_VALUE, 1);

        // when
        // then
        assertThatThrownBy(() -> calculator.calculate(numbers))
                .isInstanceOf(ArithmeticException.class);
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
