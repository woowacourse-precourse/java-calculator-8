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

    @Test
    void 쉼표_구분자_합산_세개() {
        // given
        String input = "1,2,3";

        // when
        int sum = StringCalculator.add(input);

        // then
        assertEquals(6, sum);
    }

    @Test
    void 콜론_구분자_합산() {
        // given
        String input = "1:2:3";

        // when
        int sum = StringCalculator.add(input);

        // then
        assertEquals(6, sum);
    }

    @Test
    void 혼합_구분자_합산() {

        // given
        String input = "1,2:3";

        // when
        int sum = StringCalculator.add(input);

        // then
        assertEquals(6, sum);
    }


}