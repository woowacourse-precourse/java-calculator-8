package calculator.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class NumberSeparatorTest {

    private final NumberSeparator separator = new NumberSeparator();

    @Test
    @DisplayName("기본 구분자(, :)로 숫자를 정상 분리한다")
    void separateByDefaultDelimiters() {
        String input = "1,2:3";
        List<Integer> result = separator.separateNumbers(input, null);

        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    @DisplayName("커스텀 구분자(;)로 숫자를 정상 분리한다")
    void separateByCustomDelimiter() {
        String input = "1;2;3";
        String customDelimiter = ";";

        List<Integer> result = separator.separateNumbers(input, customDelimiter);

        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    @DisplayName("커스텀 구분자와 기본 구분자를 함께 사용할 수 있다")
    void separateByMultipleDelimiters() {
        String input = "1,2;3:4";
        String customDelimiter = ";";

        List<Integer> result = separator.separateNumbers(input, customDelimiter);

        assertThat(result).containsExactly(1, 2, 3, 4);
    }

    @Test
    @DisplayName("숫자가 아닌 값이 포함되면 예외 발생")
    void invalidCharacterThrowsException() {
        String input = "1,2:a";
        assertThatThrownBy(() -> separator.separateNumbers(input, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 아닌 값이 포함되어 있습니다");
    }

    @Test
    @DisplayName("구분자가 연속되어 비어 있는 구간이 존재하면 예외 발생")
    void consecutiveDelimitersThrowsException() {
        String input = "1,,2";
        assertThatThrownBy(() -> separator.separateNumbers(input, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("구분자 사이에 값이 없습니다");
    }

    @Test
    @DisplayName("음수가 포함된 경우 예외 발생")
    void negativeNumberThrowsException() {
        String input = "-1,2";
        assertThatThrownBy(() -> separator.separateNumbers(input, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 허용되지 않습니다");
    }
}
