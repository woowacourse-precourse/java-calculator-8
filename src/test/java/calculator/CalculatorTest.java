package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        // given
        this.calculator = new Calculator();
    }

    // -- 1. 기본 숫자 입력 처리
    @Test
    void 빈_문자열_입력_시_O을_반환() {
        // when
        int output = calculator.calculate("");

        // then
        assertThat(output).isEqualTo(0);
    }

    @Test
    void 숫자_하나만_입력_시_해당_숫자_반환() {
        // when
        int output = calculator.calculate("5");

        // then
        assertThat(output).isEqualTo(5);
    }

    // -- 2. 기본 구분자(쉼표, 콜론) 덧셈
    @Test
    void 쉼표_구분자로_숫자_합산() {
        // when
        int output = calculator.calculate("1,2,3");

        // then
        assertThat(output).isEqualTo(6);
    }

    @Test
    void 콜론_구분자로_숫자_합산() {
        // when
        int output = calculator.calculate("1:2:3");

        // then
        assertThat(output).isEqualTo(6);
    }

    @Test
    void 쉼표_콜론_혼합_구분자로_숫자_합산() {
        // when
        int output = calculator.calculate("1,2:3");

        // then
        assertThat(output).isEqualTo(6);
    }

    @Test
    void 구분자로_시작하는_문자열_처리() {
        // when
        int output = calculator.calculate(",3");

        // then
        assertThat(output).isEqualTo(3);
    }

    @Test
    void 연속된_구분자_처리() {
        // when
        int output = calculator.calculate("1,,,3");

        // then
        assertThat(output).isEqualTo(4);
    }

    @Test
    void 기본_구분자_사용하여_공백이_포함된_빈_토큰_처리() {
        // when
        int output = calculator.calculate("1,     ,3");

        // then
        assertThat(output).isEqualTo(4);
    }

    // -- 3. 커스텀 구분자 덧셈
    @Test
    void 커스텀_구분자를_인식하여_토큰_처리() {
        // when
        int output = calculator.calculate("//;\\n1;2;3");

        // then
        assertThat(output).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자로_시작하는_문자열_처리() {
        // when
        int output = calculator.calculate("//;\\n;3");

        // then
        assertThat(output).isEqualTo(3);
    }

    @Test
    void 연속된_커스텀_구분자_처리() {
        // when
        int output = calculator.calculate("//;\\n1;;;3");

        // then
        assertThat(output).isEqualTo(4);
    }

    @Test
    void 커스텀_구분자_사용하여_공백이_포함된_빈_토큰_처리() {
        // when
        int output = calculator.calculate("//;\\n1;     ;3");

        // then
        assertThat(output).isEqualTo(4);
    }

    // -- 4. 잘못된 입력 예외 처리
    @Test
    void 음수_입력() {
        // when & then
        assertThatThrownBy(() -> calculator.calculate("1,2,-3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구분자로_파싱된_토큰이_숫자가_아님() {
        // when & then
        assertThatThrownBy(() -> calculator.calculate("1,b,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 정수_범위_초과() {
        // when & then
        assertThatThrownBy(() -> calculator.calculate("1,123456789012345,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 잘못된_커스텀_구분자_형식() {
        // when & then
        assertThatThrownBy(() -> calculator.calculate("//;1;2;3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
