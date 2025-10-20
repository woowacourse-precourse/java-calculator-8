package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    @Test
    void calculator는_양수문자열들이_주어지면_이들의_합을_반환한다() {

        Calculator calculator = new Calculator();

        PositiveNumbers positiveNumbers = PositiveNumbers.create(new String[]{"123", "456", "789"});
        CalculatorResult result = calculator.sum(positiveNumbers);

        assertEquals("1368", result.getValue());
    }
}