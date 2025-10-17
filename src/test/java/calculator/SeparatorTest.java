package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SeparatorTest {

    private final Validator validator = new Validator();
    private final Separator separator = new Separator(validator);

    @DisplayName("양수가 아닌 수가 있을 경우 IllegalArgumentException")
    @Test
    void negativeNumberThrowsException() {
        // given
        String input = "-1,2:3";

        // When & Th가en
        assertThrows(IllegalArgumentException.class, () ->
                separator.getNumbers(input, null)
        );
    }

    @DisplayName("구분자가 아닌 문자가 있을 경우 IllegalArgumentException")
    @Test
    void invalidCharacterThrowsException() {
        // given
        String input = "3/-1,2:3";

        // When & Th가en
        assertThrows(IllegalArgumentException.class, () ->
                separator.getNumbers(input, null)
        );
    }

}