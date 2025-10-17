package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CalculatorTest {
    private Calculator calculatorTest = new Calculator();

    @Test
    void null_입력에_대해서_오류를_발생한다() {
        assertThatThrownBy(() -> {
            calculatorTest.calculate(null);
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 빈_문자열_입력에_대해서_0을_리턴한다() {
        int result = calculatorTest.calculate("");
        int expected = 0;

        assertThat(result).isEqualTo(expected);
    }
}
