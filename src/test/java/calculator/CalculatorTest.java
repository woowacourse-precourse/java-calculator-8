package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import org.junit.jupiter.api.Test;

public class CalculatorTest extends NsTest {

    @Test
    void 계산기_덧셈_테스트() {
        // given
        List<Integer> convertedNums = List.of(1, 2, 3);
        Calculator calculator = new Calculator();

        // when
        int result = calculator.calculate(convertedNums);

        // then
        int expected = 6;
        assertThat(result).isEqualTo(expected);
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
