package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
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

    @DisplayName("커스텀 구분자를 지정했을 때")
    @Test
    void 커스텀_구분자_기준으로_문자열_구별하기() {
        int result = calculatorTest.calculate("//;\\n1,2:3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }

    @DisplayName("커스텀 구분자가 없는 기본 형태")
    @Test
    void 커스텀_지정자가_없을때_문자열_구별() {
        int result = calculatorTest.calculate("1,2:3");
        int expected = 6;

        assertThat(result).isEqualTo(expected);
    }
}
