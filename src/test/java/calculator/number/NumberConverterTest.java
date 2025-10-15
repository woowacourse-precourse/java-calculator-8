package calculator.number;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NumberConverterTest {
    @Test
    void 공백이거나_빈문자열은_0으로_저장() {
        List<Integer> nums = NumberConverter.toIntList(List.of("1", " 2 ", "", "  ", "3"));
        assertEquals(List.of(1, 2, 0, 0, 3), nums);
    }

    @Test
    void 숫자가_아닌_문자열은_예외반환() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> NumberConverter.toIntList(List.of("1", "a", "3")));
        assertTrue(e.getMessage().contains("숫자가 아닌 토큰"));
    }
}