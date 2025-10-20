package calculator;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DelimitersTest {

    @Test
    void Delimiter의_기본구분자가_올바르게_초기화된다() {
        Delimiters delimiters = new Delimiters();
        assertTrue(delimiters.contains(','));
        assertTrue(delimiters.contains(':'));
    }
}