package calculator;

import calculator.model.Separator;
import calculator.model.Validator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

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

    @DisplayName("커스텀 구분자가 숫자인 경우 IllegalArgumentException")
    @Test
    void numericDelimiterThrowsException() {
        // given
        String input = "//22\n22542";

        // When & Then
        assertThrows(IllegalArgumentException.class, () ->
                separator.getCustomDelimiter(input)
        );
    }

    @DisplayName("커스텀 구분자 형식이 올바르지 않은 경우 IllegalArgumentException")
    @Test
    void invalidCustomDelimiterFormatThrowsException() {
        // given
        String input = "//b9b3b2";

        // When & Then
        assertThrows(IllegalArgumentException.class, () ->
                separator.getCustomDelimiter(input)
        );
    }

    @DisplayName("구분자에 특수 문자 있는 경우")
    @Test
    void specialChar(){
        // given
        String input = "//.\\n5.4.3";

        // when
        String delimiter = separator.getCustomDelimiter(input);
        List<Integer> numbers = separator.getNumbers(input, delimiter);

        //then
        assertEquals(List.of(5, 4, 3), numbers);
    }

}