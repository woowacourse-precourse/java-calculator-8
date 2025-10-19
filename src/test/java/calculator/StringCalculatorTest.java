package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


class StringCalculatorTest {

    @Test
    @DisplayName("빈 문자열 처리: 입력이 길이 0이면 합계 0을 반환.")
    void emptyStringReturnsZero() {
        // given
        String input = "";

        // when
        int result = StringCalculator.sum(input);

        // then
        assertThat(result).isEqualTo(0);
    }
    @Test
    @DisplayName("공백-only 예외: 입력이 공백 문자만으로 이루어져 있으면 예외를 던짐.")
    void whitespaceStringReturnsThrow() {
        // given
        String[] inputs = new String[]{" ", "\t", "\n"};

        for (String in : inputs) {
            // when & then
            assertThatThrownBy(() -> StringCalculator.sum(in))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
