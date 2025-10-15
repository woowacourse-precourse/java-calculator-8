package calculator.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class StringCalculatorDelimiterTest {
    @Test
    void comma() {
        assertEquals(3, new StringCalculator().add("1,2"));
    }

    @Test
    void colon() {
        assertEquals(6, new StringCalculator().add("1:2:3"));
    }

    @Test
    void commaAndColon() {
        assertEquals(6, new StringCalculator().add("1,2:3"));
    }
}
