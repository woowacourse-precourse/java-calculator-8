package calculator.exception;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import calculator.Application;
import calculator.domain.PlusCalculator;
import calculator.service.CalculatorService;
import calculator.service.strategy.PlusStrategy;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PositiveNumberExceptionTest extends NsTest {
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    @DisplayName("PlusCalculator에서 양수를 테스트한다.")
    public void testPositiveNumberExceptionOfPlusCalculator() {
        PlusCalculator plusCalculator = new PlusCalculator("-1,-2,-3", "-4;-5;-6", "-3,-9;-7:-2");

        assertSimpleTest(() ->
                assertThatExceptionOfType(PositiveNumberException.class)
                        .isThrownBy(() -> plusCalculator.validatePositiveNumberException(-6))
                        .withMessageContaining("음수는 허용되지 않습니다.")
        );
    }

    @Test
    @DisplayName("CalculatorService에서 양수를 테스트한다.")
    public void testPositiveNumberExceptionOfCalculatorService() {
        Map<String, PlusStrategy> operations = new HashMap<>();
        CalculatorService calculatorService = new CalculatorService(operations);

        List<Integer> numbers = Arrays.asList(-4, -3, -1, -2, -3, -5, -4, -3, 1, 3);
        assertSimpleTest(() ->
        assertThatExceptionOfType(PositiveNumberException.class)
                .isThrownBy(() -> calculatorService.validatePositiveNumberList(numbers))
        );

    }
}
