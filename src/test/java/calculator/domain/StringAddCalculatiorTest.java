package calculator.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringAddCalculatorTest {

    @Test
    void 빈문자열_0() {
        assertThat(StringAddCalculator.add("")).isEqualTo(0);
        assertThat(StringAddCalculator.add("   ")).isEqualTo(0);
        assertThat(StringAddCalculator.add("//;\n\n")).isEqualTo(0);
    }

    @Test
    void 기본구분자_합산() {
        assertThat(StringAddCalculator.add("1,2:3")).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_한글자() {
        assertThat(StringAddCalculator.add("//;\n1;2;3")).isEqualTo(6);
    }

    @Test
    void 음수_예외() {
        assertThatThrownBy(() -> StringAddCalculator.add("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
