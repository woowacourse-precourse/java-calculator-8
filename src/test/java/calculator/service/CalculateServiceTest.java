package calculator.service;

import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.junit.jupiter.api.Assertions.*;

class CalculateServiceTest {
    @Test
    void 합계_초과_값_처리_테스트() {
        assertSimpleTest(() -> {
            String input = "//;\n" + Integer.MAX_VALUE + ";1";

            CalculateService calculateService = new CalculateService();
            long result = calculateService.calculate(input);

            assertEquals((long) Integer.MAX_VALUE + 1, result);
        });
    }
}
