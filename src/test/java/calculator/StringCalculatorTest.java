package calculator;

import calculator.domain.StringCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringCalculatorTest {

    StringCalculator calc = new StringCalculator();

    @Test
    void emptyString_returnsZero() {
        assertEquals(0, calc.add(""));
    }

    @Test
    void singleNumber_returnsItself() {
        assertEquals(7, calc.add("7"));
        assertEquals(12, calc.add("  12  ")); // 공백 허용
    }

    @Test
    void commaSeparated_returnsSum() {
        assertEquals(3, calc.add("1,2"));
        assertEquals(6, calc.add("1,2,3"));
    }

    @Test
    void colonSeparated_returnsSum() {
        assertEquals(3, calc.add("1:2"));
        assertEquals(6, calc.add("1:2:3"));
    }

    @Test
    void mixCommaAndColonSeparated_returnsSum() {
        assertEquals(6, calc.add("1,2:3"));
    }
}

