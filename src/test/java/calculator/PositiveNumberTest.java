package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PositiveNumberTest {

    @DisplayName("음수가 들어오면 예외 처리")
    @Test
    void throwExceptionForNegativeNumber() {
        assertThatThrownBy(() -> new PositiveNumber("-5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("null, 빈 문자열이면 예외 처리")
    @Test
    void throwExceptionForNullOrEmpty() {
        assertThatThrownBy(() -> new PositiveNumber(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 문자열");
        assertThatThrownBy(() -> new PositiveNumber(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("null");
    }

    @DisplayName("숫자가 아닌 문자열 입력 예외 처리")
    @Test
    void throwExceptionForNonNumeric() {
        assertThatThrownBy(() -> new PositiveNumber("@"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 아닌 문자열");
    }

    @DisplayName("문자열 양수로 변환")
    @Test
    void createPositiveNumber() throws IllegalArgumentException {
        PositiveNumber number = new PositiveNumber("10");
        assertThat(number.getNumber()).isEqualTo(10);
    }
}
