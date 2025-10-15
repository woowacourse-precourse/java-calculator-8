package calculator.number;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SumCalculatorTest {
    @Test
    void 정수_리스트_합계() {
        assertEquals(6, SumCalculator.sum(List.of(1, 2, 3)));
    }

    @Test
    void 빈_리스트_합계() {
        assertEquals(0, SumCalculator.sum(List.of()));
    }
}