package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StringCalculatorTest {

    @Test
    void 두개의_String으로_이루어진_양수_문자열을_더할_수_있다() {
        StringCalculator stringCalculator = new StringCalculator();

        String x = "123456789";
        String y = "987654321";
        assertEquals("1111111110", stringCalculator.add(x, y));

        x = "123";
        y = "9";
        assertEquals("132", stringCalculator.add(x, y));

        x = "99999999999999999999999999999999";
        y = "1";
        assertEquals("100000000000000000000000000000000", stringCalculator.add(x, y));
    }

}