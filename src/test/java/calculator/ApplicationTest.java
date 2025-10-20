package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringCalculatorTest {

    private StringCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new StringCalculator();
    }

    @Test
    @DisplayName("빈 문자열 또는 null 입력 시 0을 반환한다")
    void emptyOrNullString() {
        assertThat(calculator.add("")).isEqualTo(0);
        assertThat(calculator.add(null)).isEqualTo(0);
    }

    @Test
    @DisplayName("숫자 하나를 입력하면 해당 숫자를 반환한다")
    void singleNumber() {
        assertThat(calculator.add("1")).isEqualTo(1);
    }

    @Test
    @DisplayName("쉼표 구분자로 두 숫자를 입력하면 합을 반환한다")
    void twoNumbersWithComma() {
        assertThat(calculator.add("1,2")).isEqualTo(3);
    }

    @Test
    @DisplayName("쉼표 구분자로 여러 숫자를 입력하면 합을 반환한다")
    void multipleNumbersWithComma() {
        assertThat(calculator.add("1,2,3")).isEqualTo(6);
    }

    @Test
    @DisplayName("콜론 구분자로 숫자를 입력하면 합을 반환한다")
    void numbersWithColon() {
        assertThat(calculator.add("1:2:3")).isEqualTo(6);
    }

    @Test
    @DisplayName("쉼표와 콜론을 혼합하여 사용할 수 있다")
    void mixedDelimiters() {
        assertThat(calculator.add("1,2:3")).isEqualTo(6);
    }

    @Test
    @DisplayName("커스텀 구분자를 사용할 수 있다")
    void customDelimiter() {
        assertThat(calculator.add("//;\n1;2;3")).isEqualTo(6);
    }

    @Test
    @DisplayName("커스텀 구분자로 다른 문자를 사용할 수 있다")
    void customDelimiterWithDifferentChar() {
        assertThat(calculator.add("//|\n1|2|3|4")).isEqualTo(10);
    }

    @Test
    @DisplayName("음수를 입력하면 예외가 발생한다")
    void negativeNumber() {
        assertThatThrownBy(() -> calculator.add("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("유효하지 않은 문자를 입력하면 예외가 발생한다")
    void invalidCharacter() {
        assertThatThrownBy(() -> calculator.add("1,a,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}