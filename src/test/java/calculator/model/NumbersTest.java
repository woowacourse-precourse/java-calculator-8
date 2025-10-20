package calculator.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NumbersTest {
    @Test
    @DisplayName("분리된 문자들중 음수가 있는 경우 IllegalArgumentException 던진다")
    void splitNegativeNumberExceptionTest() {
        // given
        List<String> splitValue = List.of("1", "2", "3", "-1");
        // when
        // then
        assertThatThrownBy(() -> Numbers.from(splitValue))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("분리된 문자들중 숫자가 아닌 경우 IllegalArgumentException 던진다")
    void splitInvalidNumberExceptionTest() {
        // given
        List<String> splitValue = List.of("1", "2", "3", "a");
        // when
        // then
        assertThatThrownBy(() -> Numbers.from(splitValue))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void numbersSumTest() {
        // given
        Numbers numbers = new Numbers(List.of(1, 2, 3, 4));
        // when
        Integer sum = numbers.getSum();
        // then
        assertThat(sum).isEqualTo(10);
    }
}