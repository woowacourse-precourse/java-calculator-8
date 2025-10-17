package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringAddCalculatorTest {

    @Test
    @DisplayName("빈 입력이면 0을 반환한다")
    void emptyInputReturnsZero() {
        assertThat(StringAddCalculator.add("")).isEqualTo(0);
        assertThat(StringAddCalculator.add("   ")).isEqualTo(0);
    }

    @Test
    @DisplayName("쉼표 또는 콜론으로 구분된 숫자들을 더한다")
    void sumWithDefaultDelimiters() {
        assertThat(StringAddCalculator.add("1,2")).isEqualTo(3);
        assertThat(StringAddCalculator.add("1,2,3")).isEqualTo(6);
        assertThat(StringAddCalculator.add("1,2:3")).isEqualTo(6);
    }

    @Test
    @DisplayName("커스텀 구분자: 실제 개행과 리터럴 \\n 모두 허용")
    void customDelimiterBothNewlineStyles() {
        assertThat(StringAddCalculator.add("//;\n1;2;3")).isEqualTo(6);   // 실제 개행
        assertThat(StringAddCalculator.add("//|\n4|5|6")).isEqualTo(15);  // 실제 개행
        assertThat(StringAddCalculator.add("//*\\n7*8*9")).isEqualTo(24); // 리터럴 \n
    }

    @Test
    @DisplayName("숫자가 아닌 토큰, 빈 토큰, 음수는 예외")
    void invalidTokensOrNegative() {
        assertThatThrownBy(() -> StringAddCalculator.add("1,,2"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StringAddCalculator.add("1,a:2"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StringAddCalculator.add("//;\n1;-2;3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("커스텀 구분자 선언 형식 오류는 예외")
    void invalidCustomHeader() {
        assertThatThrownBy(() -> StringAddCalculator.add("//\n1,2"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StringAddCalculator.add("//ab\n1ab2"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
