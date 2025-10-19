package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringCalculatorTest {

    private StringCalculator calculator;

    @BeforeEach
    void setUp() {
        NumberValidator validator = new NumberValidator();
        InputParser parser = new InputParser(validator);
        calculator = new StringCalculator(parser);
    }

    @Test
    @DisplayName("빈 문자열은 0을 반환한다")
    void 빈_문자열은_0을_반환한다() {
        int result = calculator.calculate("");

        assertThat(result).isEqualTo(0);
    }

    @Test
    @DisplayName("단일 숫자는 그대로 반환한다")
    void 단일_숫자는_그대로_반환한다() {
        int result = calculator.calculate("5");

        assertThat(result).isEqualTo(5);
    }

    @Test
    @DisplayName("쉼표 구분자로 여러 숫자의 합을 계산한다")
    void 쉼표_구분자로_여러_숫자의_합을_계산한다() {
        int result = calculator.calculate("1,2,3");

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("쉼표와 콜론을 함께 사용하여 합을 계산한다")
    void 쉼표와_콜론을_함께_사용하여_합을_계산한다() {
        int result = calculator.calculate("1,2:3");

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("커스텀 구분자로 합을 계산한다")
    void 커스텀_구분자로_합을_계산한다() {
        int result = calculator.calculate("//;\\n1;2;3");

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("음수가 포함되면 예외를 발생시킨다")
    void 음수가_포함되면_예외를_발생시킨다() {
        assertThatThrownBy(() -> calculator.calculate("1,-2,3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 입력할 수 없습니다");
    }
}
