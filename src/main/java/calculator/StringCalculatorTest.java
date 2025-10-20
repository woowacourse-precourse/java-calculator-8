package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringCalculatorTest {

    @Test
    @DisplayName("빈 문자열 또는 null 값을 입력할 경우 0을 반환해야 한다.")
    void add_null_or_empty() {
        StringCalculator cal = new StringCalculator();
        assertEquals(0, cal.add(null)); // null을 넣었을 때 0이 나오는지 확인
        assertEquals(0, cal.add(""));   // 빈 문자열("")을 넣었을 때 0이 나오는지 확인
    }

    @Test
    @DisplayName("쉼표(,) 또는 콜론(:) 구분자로 분리한 각 숫자의 합을 반환한다.")
    void add_with_comma_or_colon_delimiters() {
        StringCalculator cal = new StringCalculator();

        // "1,2"를 입력하면 3을 반환
        assertEquals(3, cal.add("1,2"));

        // "1,2:3"를 입력하면 6을 반환
        assertEquals(6, cal.add("1,2:3"));
    }

    @Test
    @DisplayName("커스텀 구분자를 지정하여 덧셈을 수행한다.")
    void add_with_custom_delimiter() {
        StringCalculator cal = new StringCalculator();

        // "//;\n1;2;3"를 입력하면 6을 반환해야 함
        assertEquals(6, cal.add("//;\n1;2;3"));
    }

    @Test
    @DisplayName("음수를 전달하는 경우 IllegalArgumentException 예외를 던진다.")
    void add_with_negative_number_then_throw_exception() {
        StringCalculator cal = new StringCalculator();

        assertThatThrownBy(() -> {
            cal.add("-1,2:3");
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자가 아닌 문자를 전달하는 경우 IllegalArgumentException 예외를 던진다.")
    void add_with_non_numeric_then_throw_exception() {
        StringCalculator cal = new StringCalculator();

        assertThatThrownBy(() -> {
            cal.add("1,a,3");
        }).isInstanceOf(IllegalArgumentException.class);
    }


}