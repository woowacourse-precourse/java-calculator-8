package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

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
    void 쉼표_클론_혼합_구분자로_숫자_합산() {
        // when
        int output = calculator.calculate("1,2:3");

        // then
        assertThat(output).isEqualTo(6);
    }

    @Test
    void 구분자로_시작하는_문자열_처리() {
        // when & then
        assertThat(calculator.calculate(",3")).isEqualTo(3);
    }

    @Test
    void 연속된_구분자_처리() {
        // when & then
        assertThat(calculator.calculate("1,,,3")).isEqualTo(4);
    }

    @Test
    void 공백이_포함된_빈_토큰_처리() {
        // when & then
        assertThat(calculator.calculate("1,     ,3")).isEqualTo(4);
    }

}
