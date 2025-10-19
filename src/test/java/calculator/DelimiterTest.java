package calculator;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class DelimiterTest {

    @Test
    void 길이는_1이어야_한다() throws Exception {
        String delimiter = "*";
        assertDoesNotThrow(() -> new Delimiter(delimiter));
    }

    @Test
    void 길이는_1이어야_한다2() throws Exception {
        String delimiter = "**";
        assertThrows(IllegalArgumentException.class, () -> new Delimiter(delimiter));
    }
}