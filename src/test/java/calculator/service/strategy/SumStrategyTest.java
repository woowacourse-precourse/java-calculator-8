package calculator.service.strategy;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.Application;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class SumStrategyTest extends NsTest {
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    @DisplayName("SumStrategy가 리스트의 합을 정확히 계산하는지 테스트한다.")
    public void testSumStrategy() {
        PlusStrategy strategy = new SumStrategy();
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
        int result = strategy.apply(numbers);

        assertThat(result).isEqualTo(10);
    }

}
