package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringAddCalculatorTest {
    @DisplayName("빈 문자열은 0을 반환한다")
    @Test
    void returnsZeroForEmptyInput() {
        StringAddCalculator calculator = new StringAddCalculator();

        int result = calculator.add("");

        assertThat(result).isZero();
    }

    @DisplayName("null은 허용하지 않는다")
    @Test
    void rejectsNullInput() {
        StringAddCalculator calculator = new StringAddCalculator();

        assertThatThrownBy(() -> calculator.add(null))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("쉼표로 구분된 숫자를 더한다")
    @Test
    void sumsNumbersSeparatedByComma() {
        StringAddCalculator calculator = new StringAddCalculator();

        int result = calculator.add("1,2,3");

        assertThat(result).isEqualTo(6);
    }

    @DisplayName("콜론으로 구분된 숫자를 더한다")
    @Test
    void sumsNumbersSeparatedByColon() {
        StringAddCalculator calculator = new StringAddCalculator();

        int result = calculator.add("1:2:3");

        assertThat(result).isEqualTo(6);
    }

    @DisplayName("쉼표와 콜론을 조합해도 숫자를 더한다")
    @Test
    void sumsNumbersSeparatedByCommaOrColon() {
        StringAddCalculator calculator = new StringAddCalculator();

        int result = calculator.add("1,2:3");

        assertThat(result).isEqualTo(6);
    }

    @DisplayName("커스텀 구분자를 지정해 숫자를 더한다")
    @Test
    void sumsNumbersSeparatedByCustomDelimiter() {
        StringAddCalculator calculator = new StringAddCalculator();

        int result = calculator.add("//;\n1;2;3");

        assertThat(result).isEqualTo(6);
    }

    @DisplayName("음수는 허용하지 않는다")
    @Test
    void rejectsNegativeNumbers() {
        StringAddCalculator calculator = new StringAddCalculator();

        assertThatThrownBy(() -> calculator.add("-1,2"))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("숫자가 아닌 값은 허용하지 않는다")
    @Test
    void rejectsNonNumericValue() {
        StringAddCalculator calculator = new StringAddCalculator();

        assertThatThrownBy(() -> calculator.add("1,a"))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("커스텀 구분자 선언에는 줄바꿈이 포함되어야 한다")
    @Test
    void rejectsCustomDelimiterWithoutNewline() {
        StringAddCalculator calculator = new StringAddCalculator();

        assertThatThrownBy(() -> calculator.add("//;1;2"))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
