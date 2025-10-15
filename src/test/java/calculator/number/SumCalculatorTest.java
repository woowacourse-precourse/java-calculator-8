package calculator.number;

import java.util.List;
import org.junit.jupiter.api.Test;

class SumCalculatorTest {
    @Test
    void sum_of_integers() {
        assertEquals(6, SumCalculator.sum(List.of(1, 2, 3)));
    }

    @Test
    void sum_empty_is_zero() {
        assertEquals(0, SumCalculator.sum(List.of()));
    }
}