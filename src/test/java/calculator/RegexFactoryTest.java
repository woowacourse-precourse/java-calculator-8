package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegexFactoryTest {

    @Test
    void 주어진_Delimiters를_기반으로_정규식_문자열을_반환할_수_있다() {
        Delimiters delimiters = new Delimiters();

        assertEquals("[:,]", RegexFactory.createRegex(delimiters));
    }
}