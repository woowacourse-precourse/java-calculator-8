package calculator.service.strategy;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.Application;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class OperationTypeTest extends NsTest {
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    @DisplayName("OperationType.PLUS가 리스트의 합을 정확히 계산하는지 테스트")
    public void testOperationTypePlus() {
        PlusStrategy strategy = OperationType.PLUS;
        List<Integer> numbers = Arrays.asList(5, 5, 5);
        int result = strategy.apply(numbers);

        assertThat(result).isEqualTo(15);
    }
}
