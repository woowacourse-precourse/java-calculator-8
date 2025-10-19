package calculator.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringCalculatorTest {
    private Parser parser;
    private StringCalculator calculator;

    @BeforeEach
    void setUp(){
        parser = new DefaultParser();
        calculator = new StringCalculator(parser);
    }

    @Test
    @DisplayName("계산 테스트")
    void 계산_테스트(){
        String input = "1,2:3";

        int result = calculator.calculate(input);

        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("음수일 경우 예외처리 테스트")
    void 음수일_경우_테스트(){
        String input = "-1,2:3";

        assertThatThrownBy(()->calculator.calculate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수는 계산할 수 없습니다.");
    }
}