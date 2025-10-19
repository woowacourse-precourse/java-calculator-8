package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class StringCalculatorTest {

    @Test @DisplayName("빈 문자열/공백은 0 반환")
    void blankReturnsZero() {
        assertThat(StringCalculator.add("")).isEqualTo(0);
        assertThat(StringCalculator.add("   ")).isEqualTo(0);
    }

    @Test @DisplayName("기본 구분자(, :) 합산")
    void defaultDelimiters() {
        assertThat(StringCalculator.add("1,2")).isEqualTo(3);
        assertThat(StringCalculator.add("1,2:3")).isEqualTo(6);
    }

    @Test @DisplayName("커스텀 구분자: 리터럴 \\n 종료 표기")
    void customDelimiterWithLiteralBackslashN() {
        assertThat(StringCalculator.add("//;\\n1;2;3")).isEqualTo(6);
        assertThat(StringCalculator.add("//|\\n1|2|3")).isEqualTo(6);
        assertThat(StringCalculator.add("//~\\n1~2~3")).isEqualTo(6);
    }

    @Test @DisplayName("커스텀 사용 시 기본 구분자 혼용 금지")
    void noMixWhenCustom() {
        assertThatThrownBy(() -> StringCalculator.add("//;\\n1;2,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test @DisplayName("연속 구분자/끝이 구분자인 경우 예외")
    void emptyTokenError() {
        assertThatThrownBy(() -> StringCalculator.add("1,,2"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StringCalculator.add("1,"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StringCalculator.add("//;\\n1;2;"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test @DisplayName("0/음수/실수/비숫자 포함 시 예외")
    void invalidNumbers() {
        assertThatThrownBy(() -> StringCalculator.add("0,1"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StringCalculator.add("-1,2"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StringCalculator.add("1.5,2"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StringCalculator.add("1,a"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
