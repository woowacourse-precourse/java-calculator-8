package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("null 입력 시 0 반환")
    void calculate_null_input() {
        assertEquals(0, calculator.calculate(null));
    }

    @Test
    @DisplayName("빈 문자열 입력 시 0 반환")
    void calculate_empty_input() {
        assertEquals(0, calculator.calculate(""));
    }
}