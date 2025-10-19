package calculator.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class DelimiterTest {
    @Test
    void 콤마() {
        assertEquals(3, new StringCalculator().add("1,2"));
    }

    @Test
    void 콜론() {
        assertEquals(6, new StringCalculator().add("1:2:3"));
    }

    @Test
    void 콤마_콜론_둘다_있는_경우() {
        assertEquals(6, new StringCalculator().add("1,2:3"));
    }

    @Test
    void 빈_문자열() {
        assertEquals(0, new StringCalculator().add(""));
    }

    @Test
    void 빈_문자열이_콤마로_이어진_경우() {
        assertEquals(0, new StringCalculator().add(","));
    }

    @Test
    void 콤마_숫자_공백() {
        assertEquals(6, new StringCalculator().add(" 1 ,  2 : 3 "));
    }

    @Test
    void 공백_숫자_공백_콤마_콜론() {
        assertEquals(6, new StringCalculator().add(" 1 , , 2 : 3 "));
    }


    @Test
    void 마지막_구분자_뒤에_공백() {
        assertEquals(3, new StringCalculator().add("1,2:"));
    }
}
