package calculator.number;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NumberConverterTest {
    @Test
    void tokens_to_ints_blankToken_becomes_zero() {
        List<Integer> nums = NumberConverter.toIntList(List.of("1", " 2 ", "", "  ", "3"));
        assertEquals(List.of(1, 2, 0, 0, 3), nums);
    }

    @Test
    void tokens_to_ints_nonNumeric_throws() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> NumberConverter.toIntList(List.of("1", "a", "3")));
        assertTrue(e.getMessage().contains("숫자가 아닌 토큰"));
    }
}