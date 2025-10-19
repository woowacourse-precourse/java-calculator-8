package calculator;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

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

    @ParameterizedTest
    @ValueSource(strings = {"구", "1", "s", "A"})
    void 구분자는_숫자나_영문이나_한글이_될_수_없다(String delimiter) throws Exception {
        assertThrows(IllegalArgumentException.class, () -> new Delimiter(delimiter));
    }
}