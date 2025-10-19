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

    // 1. 기본 숫자 입력 처리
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


}
