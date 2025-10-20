package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest extends NsTest {

    @DisplayName("계산기 프로그램 흐름 테스트 (기본 구분자)")
    @Test
    void runWithDefaultDelimiter() {
        run("1,2:3");
        assertThat(output()).contains(
                "덧셈할 문자열을 입력해 주세요.",
                "결과 : 6"
        );
    }

    @DisplayName("계산기 프로그램 흐름 테스트 (커스텀 구분자)")
    @Test
    void runWithCustomDelimiter() {
        run("//;\\n1;2;3");
        assertThat(output()).contains(
                "덧셈할 문자열을 입력해 주세요.",
                "결과 : 6"
        );
    }

    @Override
    protected void runMain() {
        Calculator calculator = new Calculator();
        calculator.run();
    }

}
