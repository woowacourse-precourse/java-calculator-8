package calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringCalculatorTest {

    @Test
    void 빈문자열_0을_반환() {
        // given
        String input = "";

        // when
        int sum = StringCalculator.add(input);

        // then
        assertEquals(0, sum);
    }
}