package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringCalculatorTest {

    @Test
    @DisplayName("빈 문자열 또는 null 값을 입력할 경우 0을 반환해야 한다.")
    void add_null_or_empty() {
        StringCalculator cal = new StringCalculator();
        assertEquals(0, cal.add(null)); // null을 넣었을 때 0이 나오는지 확인
        assertEquals(0, cal.add(""));   // 빈 문자열("")을 넣었을 때 0이 나오는지 확인
    }
}